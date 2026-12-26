<template>
  <div class="template-dialog">
    <el-dialog :title="title" v-model="dialogModel" :before-close="closeDialog" :close-on-click-modal="false" :show-close="true" width="660px" top="22vh">
      <m-form :formData="diaFormData" :columns="formColumns" ref="mformRef"></m-form>
      <template #footer>
        <div class="footer-btn">
          <el-button @click="closeDialog" class="btn-sty">取消</el-button>
          <el-button type="primary" class="btn-sty" @click="addOrUpdateSign">确认</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, h } from 'vue'
import { ElMessage, ElRadioGroup, ElRadio } from 'element-plus'
import api from '@/api'

const props = defineProps<{
  title: string
  dialogShow: boolean
  diaFormData: object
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
        modelValue: (props.diaFormData as any)[prop],
        'onUpdate:modelValue': (v: number) => {
          ;(props.diaFormData as any)[prop] = v
        }
      },
      () => list.map((item) => h(ElRadio, { label: item.value }, () => item.label)))
})

// 模板表单列定义：模板类型 / 模板名称 / 模板内容
const formColumns = computed(() => [
  radioColumn('模板类型：', 'type', [
    { label: '验证码', value: 1 },
    { label: '通知', value: 2 },
    { label: '推广', value: 3 }
  ], '请勾选模板类型'),
  {
    label: '模板名称：',
    prop: 'name',
    width: '100%',
    span: 22,
    el: 'input',
    placeholder: '长度限制1-30个字符，建议为用户真实应用名/公司名',
    rules: {
      required: true,
      trigger: 'blur',
      validator: (rules: any, value: string, callback: Function) => {
        if (!value) {
          callback(new Error('模板名称不能为空'))
        } else {
          if (value.length > 30 || value.length < 1) {
            callback(new Error('模板名称字符长度为1-30之间'))
          } else {
            callback()
          }
        }
      }
    }
  },
  {
    label: '模板内容：',
    prop: 'content',
    span: 22,
    el: 'input',
    type: 'textarea',
    maxlength: '200',
    'show-word-limit': true,
    clearable: true,
    height: 100,
    placeholder: '示例：您的验证码为：XXXXXX，该验证码5分钟内有 效，请勿泄露于他人。',
    rules: {
      required: true,
      trigger: 'blur',
      // message: '模板内容不能为空',
      validator: (rules: any, value: string, callback: Function) => {
        if (!value) {
          callback(new Error('模板内容不能为空'))
        } else {
          if (value.length > 200) {
            callback(new Error('模板内容输入小于等于200字符'))
          } else {
            callback()
          }
        }
      }
    }
  }
])

function addOrUpdateSign () {
  mformRef.value?.validate().then((value: boolean) => {
    if (value) {
      // TODO
      const params = {
        ...props.diaFormData
      }
      props.title === '添加模板'
        ? api.addTemplate(params).then((res: any) => {
          if (res === true || res !== null) {
            ElMessage.success('新增模板成功')
            emit('closeDialog')
          }
        })
        : api.editTemplate(params).then((res: any) => {
          if (res === true || res !== null) {
            ElMessage.success('修改模板成功')
            emit('closeDialog')
          }
        })
    }
  })
}

function closeDialog () {
  resetForm()
  emit('closeDialog')
}

function resetForm () {
  mformRef.value?.resetFields()
}
</script>

<style lang="scss" scoped>
  .template-dialog {
    :deep(.el-dialog) {
      border-radius: var(--radius-sm);
    }

    :deep(.el-dialog__title) {
      font-size: var(--font-lg);
      font-family: var(--font-sans);
      font-weight: 600;
      text-align: left;
      color: var(--text-title);
      line-height: 22px;
    }

    // 文本域高度：组件内元素只能穿透改，去掉原先的 !important
    :deep(.el-textarea__inner) {
      height: 134px;
    }

    :deep(.el-radio-group) {
      width: 100%;
    }

    :deep(.el-radio) {
      margin-right: var(--space-6);
    }

    .footer-btn {
      display: flex;
      justify-content: center;
      gap: var(--space-5);

      // 朴素按钮的 hover / focus：交给 Element Plus 按钮变量
      --el-button-hover-text-color: var(--brand);
      --el-button-hover-border-color: var(--brand);
      --el-button-active-text-color: var(--brand);
      --el-button-active-border-color: var(--brand);

      .btn-sty {
        padding: var(--space-3) var(--space-5);
      }
    }
  }
</style>
