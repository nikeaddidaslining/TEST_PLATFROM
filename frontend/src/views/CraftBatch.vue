<template>
  <div class="page">
    <el-card shadow="never">
      <template #header>
        <span>批量工艺发布</span>
      </template>
      <p class="desc">批量新增工艺并发布建模到本地。输入工艺数据，提交后返回成功即可。</p>
      <el-form :model="form" label-width="100px" style="max-width: 560px;">
        <el-form-item label="工艺列表">
          <el-button type="primary" link @click="addRow">+ 添加一行</el-button>
        </el-form-item>
        <el-form-item v-for="(item, index) in form.items" :key="index" :label="`工艺 ${index + 1}`">
          <el-input v-model="item.craftCode" placeholder="工艺编码" style="width: 140px; margin-right: 8px;" />
          <el-input v-model="item.craftName" placeholder="工艺名称" style="width: 140px; margin-right: 8px;" />
          <el-input v-model="item.remark" placeholder="备注" style="width: 140px; margin-right: 8px;" />
          <el-button type="danger" link @click="form.items.splice(index, 1)">删除</el-button>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" :loading="loading" @click="submit">提交发布</el-button>
          <el-button @click="reset">重置</el-button>
        </el-form-item>
      </el-form>
      <el-alert v-if="result" :title="result.message" :type="result.success ? 'success' : 'error'" show-icon style="max-width: 560px; margin-top: 12px;" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import { batchPublish } from '../api/craft'

const loading = ref(false)
const result = ref(null)

const form = reactive({
  items: [{ craftCode: '', craftName: '', remark: '' }]
})

function addRow() {
  form.items.push({ craftCode: '', craftName: '', remark: '' })
}

function reset() {
  form.items = [{ craftCode: '', craftName: '', remark: '' }]
  result.value = null
}

async function submit() {
  const valid = form.items.some((i) => i.craftCode?.trim() || i.craftName?.trim())
  if (!valid) {
    ElMessage.warning('请至少填写一条工艺的编码或名称')
    return
  }
  loading.value = true
  result.value = null
  try {
    const res = await batchPublish({ items: form.items })
    result.value = res
    if (res.success) ElMessage.success('提交成功')
  } catch (e) {
    result.value = { success: false, message: e.message }
    ElMessage.error(e.message)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.page { max-width: 720px; }
.desc { color: #606266; margin-bottom: 16px; }
</style>
