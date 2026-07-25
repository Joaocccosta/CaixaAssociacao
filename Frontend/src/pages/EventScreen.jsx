import { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { ShoppingCart, Trash2, UtensilsCrossed } from 'lucide-react'
import { api } from '../api/client'
import CategorySidebar from '../components/CategorySidebar'
import ProductGrid from '../components/ProductGrid'
import CartPanel from '../components/CartPanel'
import ConfirmOrderModal from '../components/ConfirmOrderModal'
import ConfirmDialog from '../components/ConfirmDialog'
import OtherItemModal from '../components/OtherItemModal'
import ScreenControls from '../components/ScreenControls'
import MesasListView from '../components/MesasListView'
import TableFormModal from '../components/TableFormModal'
import { loadTables, saveTables } from '../utils/tablesStorage'

async function deleteProductSilently(productId) {
  try {
    await api.delete(`/products/${productId}`)
  } catch {
    // best-effort cleanup of a throwaway "Outro" product; safe to ignore failures
  }
}

function EventScreen() {
  const navigate = useNavigate()
  const [selectedCategoryId, setSelectedCategoryId] = useState(null)
  const [cart, setCart] = useState([])
  const [showConfirm, setShowConfirm] = useState(false)
  const [showOther, setShowOther] = useState(false)
  const [confirmAction, setConfirmAction] = useState(null)

  const [mode, setMode] = useState('caixa')
  const [tables, setTables] = useState(() => loadTables())
  const [selectedTableId, setSelectedTableId] = useState(null)
  const [showTableForm, setShowTableForm] = useState(false)

  useEffect(() => {
    saveTables(tables)
  }, [tables])

  const isTableMode = mode === 'mesas' && selectedTableId != null
  const selectedTable = isTableMode ? tables.find((t) => t.id === selectedTableId) : null
  const activeItems = isTableMode ? (selectedTable?.items ?? []) : cart

  function updateActiveItems(updater) {
    if (isTableMode) {
      setTables((prev) =>
        prev.map((t) =>
          t.id === selectedTableId
            ? { ...t, items: typeof updater === 'function' ? updater(t.items) : updater }
            : t,
        ),
      )
    } else {
      setCart(updater)
    }
  }

  function handleAddToCart(product) {
    updateActiveItems((prev) => {
      const existing = prev.find((item) => item.productId === product.id)
      if (existing) {
        return prev.map((item) =>
          item.productId === product.id ? { ...item, quantity: item.quantity + 1 } : item,
        )
      }
      return [...prev, { productId: product.id, name: product.name, unitPrice: product.price, quantity: 1 }]
    })
  }

  async function handleAddOther(value) {
    const created = await api.post('/products', {
      categoryId: selectedCategoryId,
      name: 'Outro',
      price: value,
      sortOrder: 0,
    })
    try {
      await api.patch(`/products/${created.id}/deactivate`)
    } catch {
      // best-effort hide; not critical since this product is a one-off throwaway
    }
    updateActiveItems((prev) => [
      ...prev,
      { productId: created.id, name: 'Outro', unitPrice: value, quantity: 1, isCustom: true },
    ])
    setShowOther(false)
  }

  function handleIncrement(productId) {
    updateActiveItems((prev) =>
      prev.map((item) => (item.productId === productId ? { ...item, quantity: item.quantity + 1 } : item)),
    )
  }

  function handleDecrement(productId) {
    const target = activeItems.find((item) => item.productId === productId)
    if (target?.isCustom && target.quantity <= 1) deleteProductSilently(target.productId)
    updateActiveItems((prev) =>
      prev
        .map((item) => (item.productId === productId ? { ...item, quantity: item.quantity - 1 } : item))
        .filter((item) => item.quantity > 0),
    )
  }

  function handleRemove(productId) {
    const target = activeItems.find((item) => item.productId === productId)
    if (target?.isCustom) deleteProductSilently(target.productId)
    updateActiveItems((prev) => prev.filter((item) => item.productId !== productId))
  }

  function handleClear() {
    if (activeItems.length === 0) return
    setConfirmAction({
      title: 'Limpar carrinho',
      message: 'Tem a certeza que quer limpar o carrinho?',
      danger: true,
      onConfirm: () => {
        setConfirmAction(null)
        activeItems.filter((item) => item.isCustom).forEach((item) => deleteProductSilently(item.productId))
        updateActiveItems([])
      },
    })
  }

  async function handleConfirmOrder() {
    const customItems = activeItems.filter((item) => item.isCustom)
    for (const item of customItems) {
      await api.patch(`/products/${item.productId}/activate`)
    }
    await api.post('/orders', {
      items: activeItems.map((item) => ({ productId: item.productId, quantity: item.quantity })),
    })
    customItems.forEach((item) => deleteProductSilently(item.productId))
    if (isTableMode) {
      setTables((prev) => prev.filter((t) => t.id !== selectedTableId))
      setSelectedTableId(null)
    } else {
      setCart([])
    }
    setShowConfirm(false)
  }

  function handleCreateTable(name) {
    const newTable = { id: crypto.randomUUID(), name, items: [], createdAt: new Date().toISOString() }
    setTables((prev) => [...prev, newTable])
    setShowTableForm(false)
  }

  function handleDeleteTable() {
    if (activeItems.length > 0) return
    setConfirmAction({
      title: 'Eliminar mesa',
      message: 'Tem a certeza que quer eliminar esta mesa?',
      danger: true,
      onConfirm: () => {
        setConfirmAction(null)
        setTables((prev) => prev.filter((t) => t.id !== selectedTableId))
        setSelectedTableId(null)
      },
    })
  }

  const total = activeItems.reduce((sum, item) => sum + item.unitPrice * item.quantity, 0)

  return (
    <div className="flex h-dvh w-full flex-col overflow-hidden bg-gray-100">
      <div className="flex items-center gap-4 border-b border-gray-200 bg-white px-4 py-3">
        <div className="flex gap-1 rounded-xl bg-gray-100 p-1">
          <button
            type="button"
            onClick={() => {
              setMode('caixa')
              setSelectedTableId(null)
            }}
            className={`flex items-center gap-2 rounded-lg px-5 py-2.5 font-semibold transition ${
              mode === 'caixa' ? 'bg-emerald-600 text-white shadow-sm' : 'text-gray-600 hover:text-gray-800'
            }`}
          >
            <ShoppingCart size={18} /> Caixa
          </button>
          <button
            type="button"
            onClick={() => {
              setMode('mesas')
              setSelectedTableId(null)
            }}
            className={`flex items-center gap-2 rounded-lg px-5 py-2.5 font-semibold transition ${
              mode === 'mesas' ? 'bg-emerald-600 text-white shadow-sm' : 'text-gray-600 hover:text-gray-800'
            }`}
          >
            <UtensilsCrossed size={18} /> Mesas
          </button>
        </div>
        {isTableMode && (
          <div className="flex items-center gap-3">
            <span className="text-2xl font-bold text-emerald-700">Mesa: {selectedTable?.name}</span>
            <button
              type="button"
              onClick={handleDeleteTable}
              disabled={activeItems.length > 0}
              title={
                activeItems.length > 0
                  ? 'Esvazia o carrinho da mesa antes de a eliminar'
                  : 'Eliminar esta mesa'
              }
              aria-label="Eliminar mesa"
              className="rounded-full p-2 text-gray-400 hover:bg-red-50 hover:text-red-600 disabled:pointer-events-none disabled:opacity-30"
            >
              <Trash2 size={20} />
            </button>
          </div>
        )}
      </div>

      <div className="flex flex-1 overflow-hidden">
        {mode === 'mesas' && !selectedTableId ? (
          <div className="relative flex flex-1">
            <MesasListView
              tables={tables}
              onSelectTable={setSelectedTableId}
              onCreateTable={() => setShowTableForm(true)}
            />
            <ScreenControls onBack={() => setMode('caixa')} backLabel="Voltar à venda" floating />
          </div>
        ) : (
          <>
            <CategorySidebar
              selectedCategoryId={selectedCategoryId}
              onSelectCategory={setSelectedCategoryId}
              onBack={isTableMode ? () => setSelectedTableId(null) : () => navigate('/')}
              backLabel={isTableMode ? 'Voltar às mesas' : 'Voltar ao início'}
            />
            <ProductGrid
              categoryId={selectedCategoryId}
              onAddToCart={handleAddToCart}
              onOpenOther={() => setShowOther(true)}
            />
            <CartPanel
              items={activeItems}
              onIncrement={handleIncrement}
              onDecrement={handleDecrement}
              onRemove={handleRemove}
              onClear={handleClear}
              onCheckout={() => setShowConfirm(true)}
              checkoutLabel={isTableMode ? 'Fechar Conta' : 'Finalizar Compra'}
            />
          </>
        )}
      </div>

      {showConfirm && (
        <ConfirmOrderModal total={total} onCancel={() => setShowConfirm(false)} onConfirm={handleConfirmOrder} />
      )}
      {showOther && <OtherItemModal onCancel={() => setShowOther(false)} onConfirm={handleAddOther} />}
      {showTableForm && (
        <TableFormModal
          existingNames={tables.map((t) => t.name)}
          onCancel={() => setShowTableForm(false)}
          onConfirm={handleCreateTable}
        />
      )}
      {confirmAction && (
        <ConfirmDialog
          title={confirmAction.title}
          message={confirmAction.message}
          danger={confirmAction.danger}
          onCancel={() => setConfirmAction(null)}
          onConfirm={confirmAction.onConfirm}
        />
      )}
    </div>
  )
}

export default EventScreen
