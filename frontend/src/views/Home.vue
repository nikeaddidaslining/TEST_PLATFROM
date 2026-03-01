<template>
  <div class="page">
    <el-card shadow="never">
      <template #header>
        <span>欢迎使用测试造数平台</span>
      </template>
      <p>左侧菜单选择功能：</p>
      <ul>
        <li><strong>批量工艺发布</strong>：批量新增工艺并发布建模到本地</li>
        <li><strong>订单工艺查询</strong>：根据订单号查询工艺 ID，用于测试</li>
      </ul>
      <p>后端接口运行在 <code>http://localhost:8080</code>，当前为演示接口，接入真实业务后即可使用。</p>
    </el-card>
  </div>
</template>

<script setup>
</script>

<style scoped>
.page { max-width: 720px; }
ul { color: #606266; line-height: 1.8; }
code { background: #eee; padding: 2px 6px; border-radius: 4px; }
</style>
