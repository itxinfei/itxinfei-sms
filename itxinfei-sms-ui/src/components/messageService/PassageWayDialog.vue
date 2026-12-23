<template>
  <div class="PassageWayDialog">
    <el-dialog :title="title" v-model="dialogModel" :before-close="closeDialog" :close-on-click-modal="false" :show-close="true" width="660px" top="22vh">
      <m-form :formData="diaFormData" :columns="formColumns" ref="mformRef"></m-form>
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
  isEnable: number;
}

const props = defineProps<{
  title: string
  dialogShow: boolean
  diaFormData: DataType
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

// 是否正常选项：修改通道且已正常时只保留“正常”
const isEnableList = computed(() => {
  if (props.title === '修改通道' && props.diaFormData.isEnable === 1) {
    return [{ label: '正常', value: 1 }]
  }
  return [
    { label: '正常', value: 1 },
    { label: '故障', value: 0 }
  ]
})

// radio-group 列统一包成 render 列（MForm 控件映射不含 radio-group，用 h 渲染）
const radioColumn = (
  label: string,
  prop: string,
  list: Array<{ label: string; value: number }>,
  message: string
) => ({
  label,
  prop,
  span: 22,
  rules: { required: true, trigger: 'change', message },
  render: () =>
    h(
      ElRadioGroup,
      {
        modelValue: props.diaFormData[prop],
        'onUpdate:modelValue': (v: number) => {
          props.diaFormData[prop] = v
        }
      },
      () => list.map((item) => h(ElRadio, { label: item.value }, () => item.label)))
})

// 通道表单列定义：通道类型 / 通道名称 / 平台 / 域名 / 秘钥ID / 秘钥值 / 是否正常 / 是否启用 / 备注
const formColumns = computed(() => [
  radioColumn('通道类型：', 'channelType', [
    { label: '文字', value: 1 },
    { label: '语音', value: 2 },
    { label: '推送', value: 3 }
  ], '请勾选通道类型'),
  {
    label: '通道名称：',
    prop: 'name',
    span: 22,
    placeholder: '请输入',
    maxlength: '10',
    'show-word-limit': true,
    el: 'input',
    rules: {
      required: true,
      trigger: 'blur',
      validator: (rules: any, value: string, callback: Function) => {
        if (!value) {
          callback(new Error('通道名称不能为空'))
        } else {
          if (value.length > 10 || value.length < 2) {
            callback(new Error('通道名称字符长度在2-50之间'))
          } else {
            callback()
          }
        }
      }
    }
  },
  {
    label: '平台：',
    prop: 'platform',
    span: 22,
    placeholder: '请输入',
    maxlength: '10',
    'show-word-limit': true,
    el: 'input',
    rules: {
      required: true,
      trigger: 'blur',
      validator: (rules: any, value: string, callback: Function) => {
        if (!value) {
          callback(new Error('平台不能为空'))
        } else {
          if (value.length > 10 || value.length < 2) {
            callback(new Error('平台字符长度在2-50之间'))
          } else {
            callback()
          }
        }
      }
    }
  },
  {
    label: '域名：',
    prop: 'domain',
    placeholder: '请输入',
    span: 22,
    el: 'input',
    maxlength: '50',
    'show-word-limit': true,
    rules: {
      required: true,
      trigger: 'blur',
      validator: (rlues: any, value: string, callback: Function) => {
        if (!value) {
          callback(new Error('域名不能为空'))
        } else {
          if (value.length > 50 || value.length < 2) {
            callback(new Error('域名字符长度在2-50之间'))
          } else {
            callback()
          }
        }
      }
    }
  },
  {
    label: '秘钥ID：',
    prop: 'accessKeyId',
    span: 22,
    el: 'input',
    maxlength: '50',
    'show-word-limit': true,
    placeholder: '请输入',
    rules: {
      required: true,
      trigger: 'blur',
      validator: (rules: any, value: string, callback: Function) => {
        if (!value) {
          callback(new Error('秘钥ID不能为空'))
        } else {
          if (value.length > 50 || value.length < 2) {
            callback(new Error('秘钥ID字符长度在2-50之间'))
          } else {
            callback()
          }
        }
      }
    }
  },
  {
    label: '秘钥值：',
    prop: 'accessKeySecret',
    placeholder: '请输入',
    span: 22,
    el: 'input',
    maxlength: '50',
    'show-word-limit': true,
    rules: {
      required: true,
      trigger: 'blur',
      validator: (rules: any, value: string, callback: Function) => {
        if (!value) {
          callback(new Error('秘钥值不能为空'))
        } else {
          if (value.length > 50 || value.length < 2) {
            callback(new Error('秘钥值字符长度为2-50之间'))
          } else {
            callback()
          }
        }
      }
    }
  },
  ...(props.title !== '添加通道'
    ? [
      radioColumn('是否正常：', 'isEnable', isEnableList.value, '请勾选是否正常')
    ]
    : []),
  ...(props.diaFormData.isEnable === 0
    ? []
    : [
      radioColumn('是否启用：', 'isActive', [
        { label: '是', value: 1 },
        { label: '否', value: 0 }
      ], '请勾选是否启用')
    ]),
  {
    label: '备注：',
    prop: 'remark',
    el: 'input',
    type: 'textarea',
    maxlength: '200',
    'show-word-limit': true,
    placeholder: '例如： 不知道原因',
    clearable: true,
    height: 100,
    span: 22,
    ploaceholder: '示例：不知道原因'
    // rules: {
    //   required: true,
    //   trigger: 'blur',
    //   message: '模板内容不能为空'
    // }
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
      const params = {
        ...props.diaFormData
      }
      const addParams = {
        ...props.diaFormData,
        isEnable: 1
      }
      props.title === '添加通道'
        ? api.addConfig(addParams).then((res: any) => {
          if (res === true || res !== null) {
            ElMessage.success('添加通道成功')
            emit('closeDialog')
          }
        })
        : api.editConfig(params).then((res: any) => {
          if (res === true || res !== null) {
            ElMessage.success('修改通道成功')
            emit('closeDialog')
          }
        })
    }
  })
}
</script>

<style lang="scss" scoped>
  .PassageWayDialog {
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
