/**
 * 浏览器存储工具
 */

export function setSessionStorage(key, value) {
  sessionStorage.setItem(key, JSON.stringify(value))
}

export function getSessionStorage(key) {
  const value = sessionStorage.getItem(key)
  if (value === '' || value == null || value === 'null' || value === undefined) {
    return null
  }
  return JSON.parse(value)
}

export function removeSessionStorage(key) {
  sessionStorage.removeItem(key)
}

export function setLocalStorage(key, value) {
  localStorage.setItem(key, JSON.stringify(value))
}

export function getLocalStorage(key) {
  const value = localStorage.getItem(key)
  if (value === '' || value == null || value === 'null' || value === undefined) {
    return null
  }
  return JSON.parse(value)
}

export function removeLocalStorage(key) {
  localStorage.removeItem(key)
}
