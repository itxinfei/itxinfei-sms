<template>
  <div class="ApplyDialog">
    <el-dialog :title="title" v-model="dialogModel" :before-close="closeDialog" :close-on-click-modal="false" :show-close="true" width="660px" top="22vh">
      <m-form :formData="dialogData" :columns="formColumns" ref="mformRef" />
      <template #footer>
        <div style="text-align:center;">
          <el-button @click="closeDialog" style="margin-right:30px;padding: 10px 20px;">取消</el-button>
          <el-button type="primary" style="margin-bottom:20px;padding: 10px 20px;" @click="addOrUpdateSign">确认</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, h } from 'vue'
import { ElMessage, ElRadioGroup, ElRadio } from 'element-plus'
import api from '@/api'

interface DataType {
  name: string;
  ipAddr: string;
  isActive: boolean;
  remark: string;
  id: string;
}

const props = defineProps<{
  title: string
  dialogData: DataType
  dialogShow: boolean
}>()

const emit = defineEmits<{
  (e: 'closeDialog'): void
}>()

// el-dialog v-model 不能直接绑 prop，computed 中转
const dialogModel = computed({
  get: () => props.dialogShow,
  set: () => emit('closeDialog')
})

// m-form 组件实例（validate/resetFields 直接取组件实例调用）
const mformRef = ref<any>(null)

// radio-group 选项统一包成 render 列（MForm 控件映射不含 radio-group，用 h 渲染）
const radioColumn = (label: string, prop: string, list: Array<{ label: string; value: number }>) => ({
  label,
  prop,
  span: 22,
  rules: {
    required: true,
    trigger: 'change',
    message: '请勾选是否开启'
  },
  render: () =>
    h(
      ElRadioGroup,
      {
        modelValue: props.dialogData[prop],
        'onUpdate:modelValue': (v: number) => {
          props.dialogData[prop] = v
        }
      },
      () => list.map((item) => h(ElRadio, { label: item.value }, () => item.label)))
})

// 应用表单列定义：应用名称 / IP 地址 / 是否开启 / 备注
const formColumns = computed(() => [
  {
    label: '应用名称：',
    prop: 'name',
    span: 22,
    el: 'input',
    placeholder: '请输入',
    // maxlength: '10',
    // 'show-word-limit': true,
    rules: {
      required: true,
      trigger: 'blur',
      // message: '应用名称不能为空'
      validator: (rules: any, value: string, callback: Function) => {
        if (!value) {
          callback(new Error('应用名称不能为空'))
        } else {
          if (value.length > 10 || value.length < 1) {
            callback(new Error('应用名称字符长度为1-10之间'))
          } else {
            callback()
          }
        }
      }
    }
  },
  {
    label: 'IP地址：',
    prop: 'ipAddr',
    span: 22,
    el: 'input',
    placeholder: '请输入',
    // maxlength: '30',
    // 'show-word-limit': true,
    rules: {
      required: true,
      trigger: 'blur',
      // message: 'IP地址不能为空'
      validator: (rules: any, value: string, callback: Function) => {
        if (!value) {
          callback(new Error('IP地址不能为空'))
        } else {
          if (value.length > 30 || value.length < 0) {
            callback(new Error('IP地址字符长度为0-30之间'))
          } else {
            callback()
          }
        }
      }
    }
  },
  radioColumn('是否开启：', 'isActive', [
    { label: '是', value: 1 },
    { label: '否', value: 0 }
  ]),
  {
    label: '备注：',
    prop: 'remark',
    span: 22,
    el: 'input',
    type: 'textarea',
    maxlength: '200',
    'show-word-limit': true,
    clearable: true,
    height: 100,
    placeholder: '示例：不可用原因'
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
    if (value) {
      // TODO
      const addParams = {
        name: props.dialogData.name,
        ipAddr: props.dialogData.ipAddr,
        isActive: props.dialogData.isActive,
        remark: !props.dialogData.remark ? '' : props.dialogData.remark
      }
      const editParams = {
        id: props.dialogData.id,
        name: props.dialogData.name,
        ipAddr: props.dialogData.ipAddr,
        isActive: props.dialogData.isActive,
        remark: !props.dialogData.remark ? '' : props.dialogData.remark
      }
      props.title === '添加应用'
        ? api.addPlatform(addParams).then((res: any) => {
          if (res === true || res !== null) {
            ElMessage.success('添加应用成功')
            emit('closeDialog')
          }
        })
        : api.editPlatform(editParams).then((res: any) => {
          if (res === true || res !== null) {
            ElMessage.success('修改应用成功')
            emit('closeDialog')
          }
        })
    }
  })
}
</script>

<style lang="scss" scoped>
  .ApplyDialog {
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

    :deep(.el-radio-group) {
      width: 100%;
    }
    // 单选框部分
    :deep(.el-radio__input.is-checked .el-radio__inner) {
      border-color: rgba(11,178,144,1);
      background: rgba(11,178,144,1);
    }
    :deep(.el-radio__input.is-checked+.el-radio__label) {
      color: rgba(11,178,144,1);
    }

    :deep(.el-radio__inner:hover) {
      border-color: rgba(11,178,144,1);
    }
    :deep(.el-radio) {
      margin-right: 50px;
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
