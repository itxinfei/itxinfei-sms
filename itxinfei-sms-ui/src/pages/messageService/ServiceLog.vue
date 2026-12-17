<template>
  <div class="ServiceLog">
    <div class="title"></div>
    <Tabs :tabsParam="['接收日志', '发送日志']" @toggleTabs="getToggleTabs" type="日志" />
    <ReceiveLog v-show="tabsIndex === 0" />
    <SendOutLog v-show="tabsIndex === 1" />
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import ReceiveLog from '@/components/messageService/ReceiveLog.vue'
import SendOutLog from '@/components/messageService/SendOutLog.vue'

// Tabs 为全局注册组件（components/common/index.ts），无需局部注册
const tabsIndex = ref(0)

function getToggleTabs (index: number) {
  tabsIndex.value = index
}
</script>

<style lang="scss" scoped>
  .ServiceLog {
    width: 100%;
  }
</style>
