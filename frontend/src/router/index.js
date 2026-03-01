import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  { path: '/', name: 'Home', component: () => import('../views/Home.vue'), meta: { title: '首页' } },
  { path: '/token', name: 'Token', component: () => import('../views/Token.vue'), meta: { title: '获取 Token' } },
  { path: '/craft-batch', name: 'CraftBatch', component: () => import('../views/CraftBatch.vue'), meta: { title: '批量工艺发布' } },
  { path: '/order-craft', name: 'OrderCraft', component: () => import('../views/OrderCraft.vue'), meta: { title: '订单工艺查询' } }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.afterEach((to) => {
  if (to.meta?.title) {
    document.title = `${to.meta.title} - 测试造数平台`
  }
})

export default router
