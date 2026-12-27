<template>
  <div class="SignOrTemRelateDialog">
    <el-dialog :title="title" v-model="dialogModel" :before-close="closeDialog" :close-on-click-modal="false" :show-close="true" width="660px" top="22vh" height="600px">
      <m-form ref="mformRef" :formData="diaFormData" :columns="formColumns"></m-form>
      <template #footer>
        <div class="footer-btn">
          <el-button @click="closeDialog" class="btn-sty">取消</el-button>
          <el-button type="primary" class="btn-sty" @click="signOrTemplate">确认</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'
import api from '@/api'

interface DiaCom {
  dataList: Array<object>;
  signatureIds: Array<string>;
  templateIds: Array<string>;
  id: string;
  formPassWayId: string;
  configSignatureCode: string;
  configTemplateCode: string;
  title: string;
  formPassWayIdTem: string;
}

const props = defineProps<{
  title: string
  dialogShow: boolean
  diaFormData: DiaCom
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

// 关联/修改弹框表单列定义：选择签名或模板（mSelect 多选）/ 或修改其他配置内容
const formColumns = computed(() => [
  ...(props.title !== '修改其他配置'
    ? [
      {
        label: `${props.title.slice(props.title.length - 2)}名称`,
        prop: props.title === '关联更多签名' ? 'signatureIds' : 'templateIds',
        span: 22,
        el: 'mSelect',
        multiple: true,
        dataList: props.diaFormData.dataList,
        rules: {
          required: true,
          trigger: 'blur',
          message: `${props.title.slice(props.title.length - 2)}名称不能为空`
        }
      }
    ]
    : []),
  ...(props.title === '修改其他配置'
    ? [
      {
        label: '',
        labelWidth: '50px',
        prop: props.diaFormData.title === '签名' ? 'configSignatureCode' : 'configTemplateCode',
        span: 22,
        el: 'input',
        placeholder: '例如：第三方通道的签名id或内容，没有固定规则',
        type: 'textarea'
      }
    ]
    : [])
])

function closeDialog () {
  emit('closeDialog')
}

function resetForm () {
  mformRef.value?.resetFields()
}

function signOrTemplate () {
  mformRef.value?.validate().then((value: boolean) => {
    if (value) {
      // TODO
      if (props.title !== '修改其他配置') {
        const paramsSign = {
          id: props.diaFormData.formPassWayId,
          signatureIds: props.diaFormData.signatureIds
        }
        const paramsTem = {
          id: props.diaFormData.formPassWayIdTem,
          templateIds: props.diaFormData.templateIds
        }
        let params = {}
        props.title === '关联更多签名' ? (params = { ...paramsSign }) : (params = { ...paramsTem })
        api.editConfig(params).then((res: any) => {
          if (res === true || res !== null) {
            emit('closeDialog')
            ElMessage.success(`关联更多${props.title.slice(props.title.length - 2)}成功`)
          }
        })
      } else {
        const sign = {
          configId: props.diaFormData.formPassWayId,
          signatureId: props.diaFormData.id,
          configSignatureCode: props.diaFormData.configSignatureCode
        }
        const tem = {
          configId: props.diaFormData.formPassWayIdTem,
          templateId: props.diaFormData.id,
          configTemplateCode: props.diaFormData.configTemplateCode
        }
        let params = {}
        props.diaFormData.title === '签名' ? (params = { ...sign }) : (params = { ...tem })
        api.editConfigOther(params).then((res: any) => {
          if (res === true || res !== null) {
            emit('closeDialog')
            ElMessage.success(`${props.diaFormData.title}其他配置修改成功`)
          }
        })
      }
    }
  })
}
</script>

<style lang="scss" scoped>
  .SignOrTemRelateDialog {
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
