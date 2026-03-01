<template>
  <el-container class="layout">
    <el-aside width="220px" class="aside">
      <div class="logo">
        <img :src="logoUrl" alt="logo" class="logo-img" />
        <span class="logo-text">测试造数平台</span>
      </div>
      <el-menu
        :default-active="activeMenu"
        router
        class="menu"
        background-color="#1d1e1f"
        text-color="#b0b0b0"
        active-text-color="#409eff"
      >
        <el-menu-item index="/token">
          <el-icon><Key /></el-icon>
          <span>获取 Token</span>
        </el-menu-item>
        <el-menu-item index="/craft-batch">
          <el-icon><DocumentCopy /></el-icon>
          <span>批量工艺发布</span>
        </el-menu-item>
        <el-menu-item index="/order-craft">
          <el-icon><Search /></el-icon>
          <span>订单工艺查询</span>
        </el-menu-item>
        <el-menu-item index="/">
          <el-icon><HomeFilled /></el-icon>
          <span>首页</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-main class="main">
      <router-view v-slot="{ Component }">
        <transition name="fade" mode="out-in">
          <component :is="Component" />
        </transition>
      </router-view>
    </el-main>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { Key, DocumentCopy, Search, HomeFilled } from '@element-plus/icons-vue'

const route = useRoute()
const activeMenu = computed(() => route.path || '/')
// 图片放在 frontend/public/XP.jpg，用变量避免 Vite 当模块解析
const logoUrl = '/XP.jpg'
</script>

<style>
html, body, #app { height: 100%; margin: 0; }
.layout { height: 100%; }
.aside {
  background: #1d1e1f;
  color: #b0b0b0;
}
.logo {
  height: 56px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  font-weight: 600;
  color: #fff;
  border-bottom: 1px solid #333;
  padding: 0 12px;
}
.logo-img {
  height: 36px;
  width: auto;
  object-fit: contain;
}
.logo-text { flex-shrink: 0; }
.menu { border-right: none; }
.main {
  background: #f0f2f5;
  padding: 20px;
  overflow: auto;
}
.fade-enter-active, .fade-leave-active { transition: opacity 0.15s ease; }
.fade-enter-from, .fade-leave-to { opacity: 0; }
</style>
