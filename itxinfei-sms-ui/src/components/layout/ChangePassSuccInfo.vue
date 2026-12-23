<template>
  <div class="change">
    <el-dialog :title="title" :model-value="dialogChangeShow" :before-close="closeChangeDialog" :show-close="false" width="207px" height="172px" top="40vh" :modal-append-to-body="false" @update:model-value="onModelChange">
      <img style="width: 44px;height: 44px;display: block;text-align:center;margin-left: 60px;padding-bottom: 20px;" src="@/assets/changePass/xiugai.png" alt="" />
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
    border-radius: 10px!important;
  }
  :deep(.el-dialog__header) {
    padding: 0!important;
  }
  :deep(.el-dialog__body) {
    padding-top: 45px;
    // font-size: 18px;
    font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Regular;
    // font-weight: 500;
    text-align: center;
    color: #333333;
    // line-height: 28px;
  }

  :deep(.el-message-box) {
    width: 207px!important;
    height: 172px!important;
    height: 62px;
    background: #ffffff;
    border-radius: 10px;
  }
  .change {
  }
</style>
