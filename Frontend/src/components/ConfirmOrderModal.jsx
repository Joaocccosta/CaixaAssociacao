import { useState } from 'react'
import { formatPrice } from '../utils/currency'

function ConfirmOrderModal({ total, onCancel, onConfirm }) {
  const [submitting, setSubmitting] = useState(false)
  const [error, setError] = useState(null)

  async function handleConfirm() {
    setSubmitting(true)
    setError(null)
    try {
      await onConfirm()
    } catch (err) {
      setError(err.message || 'Ocorreu um erro ao finalizar a compra.')
      setSubmitting(false)
    }
  }

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/50">
      <div className="w-full max-w-sm rounded-2xl bg-white p-6 shadow-xl">
        <h2 className="text-xl font-semibold text-gray-800">Confirmar Compra</h2>
        <p className="mt-4 text-center text-3xl font-bold text-gray-900">{formatPrice(total)}</p>
        {error && <p className="mt-4 rounded-lg bg-red-50 p-3 text-sm text-red-600">{error}</p>}
        <div className="mt-6 flex gap-3">
          <button
            type="button"
            onClick={onCancel}
            disabled={submitting}
            className="flex-1 rounded-xl bg-gray-200 py-4 text-lg font-medium text-gray-700 disabled:opacity-40"
          >
            Cancelar
          </button>
          <button
            type="button"
            onClick={handleConfirm}
            disabled={submitting}
            className="flex-1 rounded-xl bg-emerald-600 py-4 text-lg font-semibold text-white disabled:opacity-40"
          >
            {submitting ? 'A processar…' : 'Confirmar'}
          </button>
        </div>
      </div>
    </div>
  )
}

export default ConfirmOrderModal
