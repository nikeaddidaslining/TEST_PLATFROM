import request from './request'

/** 获取 Bearer Token（内网造数鉴权前置） */
export function getTokenApi(data) {
  return request.post('/auth/token', data || {})
}
