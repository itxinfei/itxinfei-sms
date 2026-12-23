<template>
  <el-dialog :title="title" v-model="modelValue" :before-close="closeDialog" :show-close="false" width="315px" top="40vh" append-to-body>
    <slot></slot>
  </el-dialog>
</template>

<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：通用确认对话框（el-dialog :visible.sync → v-model）
 */
import { computed } from 'vue'

const props = defineProps<{
  title: string
  modelValue: boolean
}>()

const emit = defineEmits<{
  (e: 'update:modelValue', v: boolean): void
  (e: 'closeDialog'): void
}>()

// v-model 桥：el-dialog 的 modelValue 变化回传父组件
const modelValue = computed({
  get: () => props.modelValue,
  set: (v: boolean) => emit('update:modelValue', v)
})

const closeDialog = () => emit('closeDialog')
</script>

<style lang="scss" scoped>
:deep(.el-dialog__header) {
  padding: 0;
}
:deep(.el-dialog) {
  border-radius: 10px;
}
:deep(.el-dialog__body) {
  height: 28px;
  font-size: 18px;
  font-family: 'Noto Sans SC', "PingFang SC", "Microsoft YaHei", system-ui, sans-serif;
  text-align: center;
  color: #333333;
  line-height: 28px;
}
</style>
