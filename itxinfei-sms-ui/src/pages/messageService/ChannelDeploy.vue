<template>
  <div class="ChannelDeploy">
    <el-breadcrumb separator="/" class="page-breadcrumb">
      <el-breadcrumb-item :to="{ path: '/messageService/PassagewayManage' }">通道管理</el-breadcrumb-item>
      <el-breadcrumb-item>通道配置</el-breadcrumb-item>
    </el-breadcrumb>
    <Tabs :tabsParam="['关联签名', '关联模板']" @toggleTabs="getToggleTabs" type="关联" />
    <RelationSign v-show="tabsIndex === 0" />
    <RelationTemplate v-show="tabsIndex === 1" />
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import RelationSign from '@/components/messageService/RelationSign.vue'
import RelationTemplate from '@/components/messageService/RelationTemplate.vue'

// Tabs 为全局注册组件（components/common/index.ts），无需局部注册
const tabsIndex = ref(0)

function getToggleTabs (index: number) {
  tabsIndex.value = index
}
</script>

<style lang="scss" scoped>
  .ChannelDeploy {
    width: 100%;
    height: 100%;
    .page-breadcrumb {
      margin-bottom: var(--space-5);
    }
  }
</style>
