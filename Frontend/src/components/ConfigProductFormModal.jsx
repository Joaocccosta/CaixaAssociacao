import { useState } from 'react'
import { Package, X } from 'lucide-react'
import { resizeImageToBase64 } from '../utils/image'

function ConfigProductFormModal({ product, categories, defaultCategoryId, onCancel, onSubmit }) {
  const [name, setName] = useState(product?.name ?? '')
  const [price, setPrice] = useState(product?.price != null ? String(product.price) : '')
  const [categoryId, setCategoryId] = useState(String(product?.categoryId ?? defaultCategoryId ?? ''))
  const [image, setImage] = useState(product?.image ?? null)
  const [submitting, setSubmitting] = useState(false)
  const [error, setError] = useState(null)

  const parsedPrice = Number(price)
  const isValid = name.trim() && price !== '' && !Number.isNaN(parsedPrice) && parsedPrice >= 0 && categoryId

  async function handleImageChange(e) {
    const file = e.target.files?.[0]
    if (!file) return
    try {
      setImage(await resizeImageToBase64(file))
    } catch (err) {
      setError(err.message)
    }
  }

  async function handlePaste(e) {
    const items = e.clipboardData?.items
    if (!items) return
    for (const item of items) {
      if (item.type.startsWith('image/')) {
        e.preventDefault()
        const file = item.getAsFile()
        if (!file) continue
        try {
          setImage(await resizeImageToBase64(file))
        } catch (err) {
          setError(err.message)
        }
        break
      }
    }
  }

  async function handleSubmit(e) {
    e.preventDefault()
    if (!isValid) return
    setSubmitting(true)
    setError(null)
    try {
      await onSubmit({ name: name.trim(), price: parsedPrice, categoryId: Number(categoryId), image })
    } catch (err) {
      setError(err.message)
      setSubmitting(false)
    }
  }

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/50">
      <form onSubmit={handleSubmit} onPaste={handlePaste} className="w-full max-w-md rounded-2xl bg-white p-6 shadow-xl">
        <h2 className="text-xl font-semibold text-gray-800">{product ? 'Editar Produto' : 'Novo Produto'}</h2>

        <div className="mt-4 flex items-center gap-4">
          <div className="flex h-20 w-20 shrink-0 items-center justify-center overflow-hidden rounded-lg bg-gray-100">
            {image ? (
              <img src={image} alt="" className="h-full w-full object-cover" />
            ) : (
              <Package className="text-gray-400" size={32} />
            )}
          </div>
          <div className="flex flex-col gap-2">
            <label className="cursor-pointer rounded-lg bg-gray-200 px-3 py-2 text-center text-sm font-medium text-gray-700">
              Escolher imagem
              <input type="file" accept="image/*" onChange={handleImageChange} className="hidden" />
            </label>
            <p className="text-xs text-gray-400">ou cola uma imagem (Ctrl+V)</p>
            {image && (
              <button
                type="button"
                onClick={() => setImage(null)}
                className="flex items-center gap-1 text-sm text-red-600"
              >
                <X size={14} /> Remover imagem
              </button>
            )}
          </div>
        </div>

        <label htmlFor="product-name" className="mt-4 block text-sm font-medium text-gray-600">
          Nome
        </label>
        <input
          id="product-name"
          autoFocus
          value={name}
          onChange={(e) => setName(e.target.value)}
          className="mt-1 w-full rounded-lg border border-gray-300 px-4 py-3 text-lg focus:border-emerald-500 focus:outline-none"
        />

        <label htmlFor="product-price" className="mt-4 block text-sm font-medium text-gray-600">
          Preço (€)
        </label>
        <input
          id="product-price"
          type="number"
          step="0.01"
          min="0"
          value={price}
          onChange={(e) => setPrice(e.target.value)}
          className="mt-1 w-full rounded-lg border border-gray-300 px-4 py-3 text-lg focus:border-emerald-500 focus:outline-none"
        />

        <label htmlFor="product-category" className="mt-4 block text-sm font-medium text-gray-600">
          Categoria
        </label>
        <select
          id="product-category"
          value={categoryId}
          onChange={(e) => setCategoryId(e.target.value)}
          className="mt-1 w-full rounded-lg border border-gray-300 px-4 py-3 text-lg focus:border-emerald-500 focus:outline-none"
        >
          {categories.map((c) => (
            <option key={c.id} value={c.id}>
              {c.name}
            </option>
          ))}
        </select>

        {error && <p className="mt-3 rounded-lg bg-red-50 p-3 text-sm text-red-600">{error}</p>}

        <div className="mt-6 flex gap-3">
          <button
            type="button"
            onClick={onCancel}
            disabled={submitting}
            className="flex-1 rounded-xl bg-gray-200 py-3 text-lg font-medium text-gray-700 disabled:opacity-40"
          >
            Cancelar
          </button>
          <button
            type="submit"
            disabled={submitting || !isValid}
            className="flex-1 rounded-xl bg-emerald-600 py-3 text-lg font-semibold text-white disabled:opacity-40"
          >
            {submitting ? 'A guardar…' : 'Guardar'}
          </button>
        </div>
      </form>
    </div>
  )
}

export default ConfigProductFormModal
