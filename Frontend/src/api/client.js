const BASE_URL = '/api'

async function request(path, options = {}) {
  const response = await fetch(`${BASE_URL}${path}`, {
    ...options,
    headers: {
      'Content-Type': 'application/json',
      ...options.headers,
    },
  })

  if (!response.ok) {
    throw new Error(await extractErrorMessage(response, path))
  }

  if (response.status === 204) return null
  return response.json()
}

async function extractErrorMessage(response, path) {
  const text = await response.text().catch(() => '')
  try {
    const body = JSON.parse(text)
    return body.message || body.error || `Erro ${response.status} ao aceder a ${path}`
  } catch {
    return text || `Erro ${response.status} ao aceder a ${path}`
  }
}

export const api = {
  get: (path) => request(path),
  post: (path, body) => request(path, { method: 'POST', body: JSON.stringify(body) }),
  put: (path, body) => request(path, { method: 'PUT', body: JSON.stringify(body) }),
  patch: (path) => request(path, { method: 'PATCH' }),
  delete: (path) => request(path, { method: 'DELETE' }),
}
