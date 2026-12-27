<template>
  <div class="change">
    <el-dialog :title="title" :model-value="dialogChangeShow" :before-close="closeChangeDialog" :show-close="false" width="207px" height="172px" top="40vh" :modal-append-to-body="false" @update:model-value="onModelChange">
      <img class="succ-img" src="@/assets/changePass/xiugai.png" alt="" />
      <slot></slot>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
defineProps<{
  title: string
  dialogChangeShow: boolean
}>()

const emit = defineEmits<{
  (e: 'closeChangeDialog'): void
  (e: 'update:dialogChangeShow', value: boolean): void
}>()

function closeChangeDialog () {
  emit('closeChangeDialog')
  emit('update:dialogChangeShow', false)
}

function onModelChange (value: boolean) {
  emit('update:dialogChangeShow', value)
}
</script>

<style lang="scss" scoped>

  :deep(.el-dialog) {
    height: 172px;
    border-radius: var(--radius-sm);
  }
  :deep(.el-dialog__header) {
    padding: 0;
  }
  :deep(.el-dialog__body) {
    padding-top: var(--space-6);
    font-family: var(--font-sans);
    text-align: center;
    color: var(--text-title);
  }

  .succ-img {
    width: 44px;
    height: 44px;
    display: block;
    margin: 0 auto;
    padding-bottom: var(--space-5);
  }
</style>
