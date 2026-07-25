const STORAGE_KEY = 'caixa-associacao:mesas'

export function loadTables() {
  try {
    const raw = localStorage.getItem(STORAGE_KEY)
    if (!raw) return []
    const parsed = JSON.parse(raw)
    return Array.isArray(parsed) ? parsed : []
  } catch {
    return []
  }
}

export function saveTables(tables) {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(tables))
}
