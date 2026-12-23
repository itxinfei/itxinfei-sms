<template>
  <div class="dialog-item">
    <el-dialog :title="title" v-model="dialogModel" :before-close="closeDialog" :close-on-click-modal="false" :show-close="true" width="660px" top="22vh">
      <m-form :formData="diaFormData" :columns="formColumns" ref="mformRef" />
      <template #footer>
        <div style="text-align:center;">
          <el-button @click="closeDialog" style="margin-right:30px;padding: 10px 20px;font-weight: 300;">取消</el-button>
          <el-button type="primary" style="margin-bottom:20px;padding: 10px 20px;font-weight: 300;" @click="addOrUpdateSign">确认</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'
import api from '@/api'

const props = defineProps<{
  dialogShow: boolean
  title: string
  diaFormData: object
}>()

const emit = defineEmits<{
  (e: 'closeDialog'): void
}>()

// el-dialog v-model 不能直接绑 prop，computed 中转
const dialogModel = computed({
  get: () => props.dialogShow,
  set: (v: boolean) => { if (!v) emit('closeDialog') }
})

// m-form 组件实例（validate/resetFields 直接取组件实例调用）
const mformRef = ref<any>(null)

// 签名表单列定义：签名名称 / 备注
const formColumns = computed(() => [
  {
    label: '签名名称：',
    prop: 'name',
    placeholder: '长度限制2-12个字符，建议为用户真实应用名/公司名',
    el: 'input',
    span: 22,
    width: '100%',
    clearable: true,
    rules: {
      required: true,
      trigger: 'blur',
      validator: (rules: any, value: string, callback: Function) => {
        if (!value) {
          callback(new Error('签名名称不能为空'))
        } else {
          if (value.length > 12 || value.length < 2) {
            callback(new Error('签名名称字符长度为2-12之间'))
          } else {
            callback()
          }
        }
      }
    }
  },
  {
    label: '备注：',
    prop: 'remark',
    placeholder: '',
    el: 'input',
    span: 22,
    type: 'textarea',
    maxlength: '200',
    'show-word-limit': true,
    clearable: true,
    height: 100
  }
])

function closeDialog () {
  resetForm()
  emit('closeDialog')
}

function resetForm () {
  mformRef.value?.resetFields()
}

function addOrUpdateSign () {
  mformRef.value?.validate().then((value: boolean) => {
    const params = {
      ...props.diaFormData
    } as any
    if (props.title === '修改签名') {
      delete params.createTime
      delete params.updateTime
      delete params.createUser
      delete params.updateUser
      delete params.isDelete
    }
    if (value) {
      props.title === '添加签名'
        ? api.addSignature(params).then((res: any) => {
          if (res === true || res !== null) {
            ElMessage.success('新增签名成功')
            emit('closeDialog')
          }
        })
        : api.editSignature(params).then((res: any) => {
          if (res === true || res !== null) {
            ElMessage.success('修改签名成功')
            emit('closeDialog')
          }
        })
    }
  })
}
</script>

<style lang="scss" scoped>
  .dialog-item {
    :deep(.el-dialog) {
      border-radius: 10px;
    }
    :deep(.el-dialog__title) {
      font-size: 16px;
      font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Semibold;
      font-weight: 600;
      text-align: left;
      color: #333333;
      line-height: 22px;
    }
    :deep(.el-textarea__inner) {
      height: 134px!important;
    }
    :deep(.el-input__inner:focus) {
      border-color: rgba(11,178,144,1);
    }
    :deep(.el-textarea__inner:focus) {
      border-color: rgba(11,178,144,1);
    }

    // 弹框按钮样式迭代
    // 朴素按钮样式迭代
    // hover
    :deep(.el-button:first-child:hover) {
      color: rgba(11,178,144,1);
      border-color: rgba(11,178,144,1);
    }
    :deep(.el-button:first-child:focus) {
      color: rgba(11,178,144,1);
      border-color: rgba(11,178,144,1);
    }
  }
</style>
