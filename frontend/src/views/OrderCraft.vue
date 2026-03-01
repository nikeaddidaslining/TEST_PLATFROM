<template>
  <div class="page">
    <el-card shadow="never">
      <template #header>
        <span>订单工艺查询</span>
      </template>
      <p class="desc">根据订单号查询该订单下某个工艺 ID，用于测试。</p>
      <el-form :model="form" label-width="100px" style="max-width: 480px;">
        <el-form-item label="订单号">
          <el-input v-model="form.orderId" placeholder="请输入订单号" clearable />
        </el-form-item>
        <el-form-item label="工艺编码">
          <el-input v-model="form.craftCode" placeholder="可选，不填则取默认" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" :loading="loading" @click="query">查询工艺 ID</el-button>
        </el-form-item>
      </el-form>
      <el-alert v-if="result" :title="`工艺 ID: ${result.craftId}`" type="success" show-icon style="max-width: 480px; margin-top: 12px;">
        <template #default>
          <div>订单号: {{ result.orderId }}</div>
          <div v-if="result.craftCode">工艺编码: {{ result.craftCode }}</div>
          <div class="tip">{{ result.message }}</div>
        </template>
      </el-alert>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import { getOrderCraftId } from '../api/craft'

const loading = ref(false)
const result = ref(null)

const form = reactive({
  orderId: '',
  craftCode: ''
})

async function query() {
  if (!form.orderId?.trim()) {
    ElMessage.warning('请输入订单号')
    return
  }
  loading.value = true
  result.value = null
  try {
    const res = await getOrderCraftId(form.orderId.trim(), form.craftCode?.trim() || undefined)
    result.value = res
  } catch (e) {
    ElMessage.error(e.message)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.page { max-width: 720px; }
.desc { color: #606266; margin-bottom: 16px; }
.tip { margin-top: 6px; font-size: 12px; color: #909399; }
</style>
