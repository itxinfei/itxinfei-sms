<template>
  <el-breadcrumb separator="/" class="breadcrumb-bar">
    <transition-group name="breadcrumb">
      <el-breadcrumb-item :to="main.path" :key="main.title">
        <i class="i-icon menuicon iconfont" :class="main.icon"></i> {{main.title}}
      </el-breadcrumb-item>
      <el-breadcrumb-item :to="getRoute(obj)" v-for="obj in breadcrumbList" :key="obj.id">
        <i class='menuicon iconfont' :class="obj.icon"></i> {{obj.title}}
      </el-breadcrumb-item>
    </transition-group>
  </el-breadcrumb>
</template>

<script setup lang="ts">
import { ref } from 'vue'

// 面包屑：首页固定项 + 动态菜单链
defineProps<{
  breadcrumbList: any[]
}>()

const main = ref({
  path: '/',
  title: '首页',
  access: 1,
  icon: 'icon-zhuye-copy'
})

// isRoute 为 1 的菜单项才是真实路由
function getRoute (route: any) {
  if (Number(route.isRoute) === 1) return route
  return null
}
</script>

<style lang="scss" scoped>
  .breadcrumb-bar {
    margin-bottom: var(--space-3);
  }

  .i-icon {
    width: var(--space-4);
    height: var(--space-4);
    font-size: var(--font-base);
  }
</style>
