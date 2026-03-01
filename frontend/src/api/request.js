import axios from 'axios'
import { getToken } from './token'

const request = axios.create({
  baseURL: '/api',
  timeout: 15000
})

// 所有请求前置：若有 Bearer Token 则带上
request.interceptors.request.use((config) => {
  const token = getToken()
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
})

request.interceptors.response.use(
  (res) => res.data,
  (err) => {
    const msg = err.response?.data?.message || err.message || '请求失败'
    return Promise.reject(new Error(msg))
  }
)

export default request
