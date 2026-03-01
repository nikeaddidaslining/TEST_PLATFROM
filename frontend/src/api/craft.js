import request from './request'

/** 批量新增工艺并发布建模 */
export function batchPublish(data) {
  return request.post('/craft/batch-publish', data)
}

/** 根据订单号获取工艺 ID */
export function getOrderCraftId(orderId, craftCode) {
  const params = craftCode ? { craftCode } : {}
  return request.get(`/craft/order/${encodeURIComponent(orderId)}/craft-id`, { params })
}
