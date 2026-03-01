<template>
  <div class="page">
    <el-card shadow="never">
      <template #header>
        <span>获取 Bearer Token</span>
      </template>
      <p class="desc">内网造数前请先获取 Token，获取后将自动作为后续所有接口的 Authorization 头。</p>
      <div class="actions">
        <el-button type="primary" :loading="loading" @click="fetchToken">获取 Bearer Token</el-button>
        <el-button @click="clearAndCopy(false)">清空 Token</el-button>
      </div>
      <div v-if="tokenDisplay" class="token-box">
        <div class="label">当前 Token（已写入全局，其他接口请求会自动携带）：</div>
        <el-input
          v-model="tokenDisplay"
          type="textarea"
          :rows="4"
          readonly
          placeholder="点击上方按钮获取 Token"
        />
        <el-button type="primary" link @click="copyToken">复制</el-button>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getTokenApi } from '../api/auth'
import { getToken, setToken, clearToken } from '../api/token'

const loading = ref(false)
const tokenDisplay = ref('')

onMounted(() => {
  const t = getToken()
  if (t) tokenDisplay.value = t
})

async function fetchToken() {
  loading.value = true
  tokenDisplay.value = ''
  try {
    const res = await getTokenApi()
    const token = res?.token ?? ''
    if (token) {
      setToken(token)
      tokenDisplay.value = token
      ElMessage.success('Token 已获取并已设置为后续请求的 Bearer Token')
    } else {
      ElMessage.warning('未返回有效 Token')
    }
  } catch (e) {
    ElMessage.error(e.message || '获取 Token 失败')
  } finally {
    loading.value = false
  }
}

function clearAndCopy(copy) {
  clearToken()
  tokenDisplay.value = ''
  if (copy) copyToken()
  else ElMessage.info('已清空 Token')
}

function copyToken() {
  if (!tokenDisplay.value) {
    ElMessage.warning('暂无 Token 可复制')
    return
  }
  navigator.clipboard.writeText(tokenDisplay.value).then(
    () => ElMessage.success('已复制到剪贴板'),
    () => ElMessage.error('复制失败')
  )
}
</script>

<style scoped>
.page { max-width: 720px; }
.desc { color: #606266; margin-bottom: 16px; }
.actions { margin-bottom: 16px; }
.token-box { margin-top: 12px; }
.token-box .label { margin-bottom: 8px; color: #606266; font-size: 13px; }
</style>
