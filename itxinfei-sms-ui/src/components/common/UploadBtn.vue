<template>
  <div class="upload-btn">
    <input type="file" ref="upload" hidden @change="change" />
    <el-button type="primary" v-bind="$attrs" @click="selectFile" :disabled="disabled">
      <slot></slot>
      <div class="progress-fixed" v-show="show">
        <el-progress :text-inside="true" :stroke-width="18" :percentage="percentage" status="success"></el-progress>
      </div>
    </el-button>
    <ToastDialog title="" v-model="dialogShow" @close-dialog="closeDialog">{{ commonTitle }}</ToastDialog>
  </div>
</template>

<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：文件上传按钮（Vue2：this.$set → reactive 数组直接赋值；this.$refs → ref() 模板引用）
 */
import { ref, computed, useAttrs } from 'vue'
import { ElMessage } from 'element-plus'
import ToastDialog from './ToastDialog.vue'
import api from '@/api'

const props = withDefaults(defineProps<{
  fileName?: string
  download?: boolean
  fileSuffix?: string[]
  maxSize?: string | number
  updateType?: string
}>(), {
  fileName: '',
  download: false,
  fileSuffix: () => [],
  maxSize: '',
  updateType: ''
})

const emit = defineEmits<{
  (e: 'success', res: any): void
}>()

const attrs = useAttrs()

const show = ref(false)
const percentage = ref(0)
const totalSize = ref(0)
// 原 this.$set(this.sizelist, index, e.loaded)：Vue3 reactive 数组可直接按下标赋值
const sizelist = ref<number[]>([])
const dialogShow = ref(false)
const commonTitle = ref('不支持此类文件！')
const upload = ref<HTMLInputElement | null>(null)

const change = (e: Event) => {
  const target = e.target as HTMLInputElement
  const fileItem = target.files?.[0]
  if (!fileItem) return
  const { name, size } = fileItem
  if (props.fileSuffix && props.fileSuffix.length) {
    const flag = props.fileSuffix.some(type =>
      name.toLocaleLowerCase().endsWith(type.toLocaleLowerCase())
    )
    if (!flag) {
      target.value = ''
      dialogShow.value = true
      commonTitle.value = '不支持此类文件！'
      return
    }
  }

  const uploadMethod = props.updateType === '营销' ? api.uploadFile1 : api.uploadFile
  if (props.maxSize && size / 1024 / 1024 > Number(props.maxSize)) {
    dialogShow.value = true
    commonTitle.value = '文件过大'
    return
  }

  show.value = true
  uploadMethod({ fileItem, fileName: null, onProgress: onUploadProgress }).then((res: any) => {
    const newRes = {
      name: fileItem.name,
      size: (fileItem.size / 1024).toFixed(2),
      ...res
    }
    emit('success', newRes)
    dialogShow.value = true
    commonTitle.value = '上传中，请稍后…'
    if (res && res.fail) {
      dialogShow.value = false
    }
  }).catch(() => {
    ElMessage.error('文件上传失败，请重新上传！')
  }).finally(() => {
    show.value = false
    dialogShow.value = false
    target.value = ''
  })
}

const onUploadProgress = (_index: number, e: ProgressEvent) => {
  const loaded = e.loaded
  if (totalSize.value) {
    const idx = Math.max(0, Math.min(sizelist.value.length - 1, _index))
    sizelist.value[idx] = loaded
    percentage.value = Number((
      (sizelist.value.reduce((x, y) => x + (y || 0), 0) /
        totalSize.value) *
      100
    ).toFixed(1))
  } else {
    percentage.value = (loaded / e.total) * 100
  }
}

const selectFile = () => {
  if (props.download) {
    // this.fileName && this.$api.downloadFile({ fileName: this.fileName })
  } else {
    upload.value?.click()
  }
}

const closeDialog = () => {
  dialogShow.value = false
}

// 原 this.$attrs.disabled：Vue3 未声明 prop 会落进 attrs，显式读取透传
const attrDisabled = computed(() => (attrs as any).disabled)
const disabled = computed(() => {
  if (attrDisabled.value !== undefined) return attrDisabled.value
  if (props.download && !props.fileName) {
    return true
  }
  return false
})
</script>

<style lang="scss" scoped>
/* 上传进度浮层：只服务 el-progress，其余为几何定位，不在 token 追踪范围 */
.progress-fixed {
  position: fixed;
  width: 600px;
  left: 50%;
  transform: translateX(-50%);
  z-index: 9999999;
  top: 40%;
}
</style>
