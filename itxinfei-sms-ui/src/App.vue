<template>
  <div id="app">
    <router-view />
  </div>
</template>

<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：根组件（原 Vue2 created 里拉动态菜单，改为 onMounted）
 */
import { onMounted } from 'vue'
import { useMainStore } from '@/store'

const mainStore = useMainStore()

onMounted(() => {
  mainStore.menuListForMessage()
})
</script>

<style lang="scss" src="./styles/index.scss"></style>
