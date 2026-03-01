/**
 * 全局 Bearer Token，获取后作为后续所有接口的 Authorization 头
 */
let bearerToken = ''

export function getToken() {
  return bearerToken
}

export function setToken(token) {
  bearerToken = token ? String(token).trim() : ''
}

export function clearToken() {
  bearerToken = ''
}
