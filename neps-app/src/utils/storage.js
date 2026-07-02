/**
 * 浏览器 SessionStorage 工具
 */
export function setSessionStorage(key, value) {
  sessionStorage.setItem(key, JSON.stringify(value))
}

export function getSessionStorage(key) {
  const val = sessionStorage.getItem(key)
  if (val) {
    return JSON.parse(val)
  }
  return null
}

export function removeSessionStorage(key) {
  sessionStorage.removeItem(key)
}

export function clearSessionStorage() {
  sessionStorage.clear()
}
