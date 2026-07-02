export function setSessionStorage(key, value) {
  sessionStorage.setItem(key, JSON.stringify(value))
}
export function getSessionStorage(key) {
  const val = sessionStorage.getItem(key)
  if (!val || val === 'null') return null
  return JSON.parse(val)
}
export function removeSessionStorage(key) {
  sessionStorage.removeItem(key)
}
