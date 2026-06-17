import { API_BASE_URL } from '../config/api'

async function parseJsonResponse(response) {
  const text = await response.text()
  if (!text) return null

  try {
    return JSON.parse(text)
  } catch {
    return text
  }
}

export async function requestJson(path, options = {}) {
  const { headers: optionHeaders, ...restOptions } = options

  const response = await fetch(`${API_BASE_URL}${path}`, {
    ...restOptions,
    headers: {
      'Content-Type': 'application/json',
      ...(optionHeaders ?? {}),
    },
  })

  const data = await parseJsonResponse(response)

  if (!response.ok) {
    const error = new Error(typeof data === 'string' ? data : 'request_failed')
    error.status = response.status
    error.data = data
    throw error
  }

  return data
}
