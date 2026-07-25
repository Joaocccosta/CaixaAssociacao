import { Link } from 'react-router-dom'
import { Receipt, Settings, ShoppingCart } from 'lucide-react'

function HomePage() {
  return (
    <div className="flex h-dvh w-full flex-col items-center justify-center gap-8 overflow-y-auto bg-gray-100 p-6">
      <h1 className="text-center text-3xl font-semibold text-gray-800 sm:text-4xl">Caixa Associação</h1>
      <div className="flex w-full max-w-4xl flex-wrap items-stretch justify-center gap-6">
        <Link
          to="/config"
          className="flex min-w-40 max-w-72 flex-1 basis-48 flex-col items-center justify-center gap-4 rounded-2xl bg-white p-6 shadow-md transition hover:shadow-xl active:scale-95 sm:p-10"
        >
          <Settings size={56} className="text-gray-700" />
          <span className="text-center text-xl font-medium text-gray-800 sm:text-2xl">Configurar Produtos</span>
        </Link>
        <Link
          to="/venda"
          className="flex min-w-40 max-w-72 flex-1 basis-48 flex-col items-center justify-center gap-4 rounded-2xl bg-emerald-600 p-6 text-white shadow-md transition hover:shadow-xl active:scale-95 sm:p-10"
        >
          <ShoppingCart size={56} />
          <span className="text-center text-xl font-medium sm:text-2xl">Iniciar Venda</span>
        </Link>
        <Link
          to="/transacoes"
          className="flex min-w-40 max-w-72 flex-1 basis-48 flex-col items-center justify-center gap-4 rounded-2xl bg-white p-6 shadow-md transition hover:shadow-xl active:scale-95 sm:p-10"
        >
          <Receipt size={56} className="text-gray-700" />
          <span className="text-center text-xl font-medium text-gray-800 sm:text-2xl">Ver Transações</span>
        </Link>
      </div>
    </div>
  )
}

export default HomePage
