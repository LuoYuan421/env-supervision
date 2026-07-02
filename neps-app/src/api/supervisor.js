import axios from 'axios'

/**
 * 监督员登录
 */
export function login(phone, password) {
  return axios.post('/supervisor/getSupervisorByIdByPass', {
    phone: phone,
    password: password
  })
}

/**
 * 监督员注册
 */
export function register(supervisor) {
  return axios.post('/supervisor/register', supervisor)
}
