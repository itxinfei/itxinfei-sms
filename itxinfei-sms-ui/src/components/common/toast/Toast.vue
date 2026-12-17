<template>
  <transition name="fade">
    <div class="toast-container">
      <div class="toast" :class="type">
        <div class="content">
          <i class="iconfont" :class="'icon-' + type"></i>
          <span>{{ content }}</span>
        </div>
        <i v-if="hasClose" class="el-icon-circle-close" @click="visible = false"></i>
      </div>
    </div>
  </transition>
</template>

<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：轻提示条（index.js 的挂载桥已随 main.ts 移除，本组件仅保留类型检查兼容）
 */
import { ref, onMounted } from 'vue'

const content = ref('')
const time = 3000
const visible = ref(false)
const type = ref('error')
const hasClose = ref(false)

onMounted(() => {
  setTimeout(() => {
    visible.value = false
  }, time)
})
</script>

<style lang="scss" scoped>
.fade-enter-active,
.fade-leave-active {
  transition: all 0.5s ease;
}
.fade-enter,
.fade-leave-active {
  opacity: 0;
}

.toast-container {
  position: fixed;
  top: 0;
  right: 0;
  bottom: 0;
  left: 0;
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 9999;
  .toast {
    width: 340px;
    padding: 20px;
    border-radius: 6px;
    font-size: 16px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    .content {
      span {
        padding-left: 10px;
      }
    }
    &.info {
      background: #edf2fc;
      border: 1px solid #e0eafc;
      color: #909399;
    }
    &.success {
      background: #f0f9eb;
      border: 1px solid #e7f9de;
      color: #67c23a;
    }
    &.warning {
      background: #fdf6ec;
      border: 1px solid #f9ecda;
      color: #e6a23c;
    }
    &.error {
      background: #fef0f0;
      border: 1px solid #fbdfdf;
      color: #f56c6c;
    }
    .close {
      cursor: pointer;
      color: #909399;
    }
  }
}
</style>
