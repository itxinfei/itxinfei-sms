<template>
  <div class="SignOrTemRelateDialog">
    <el-dialog :title="title" v-model="dialogModel" :before-close="closeDialog" :close-on-click-modal="false" :show-close="true" width="660px" top="22vh" height="600px">
      <m-form ref="mformRef" :formData="diaFormData" :columns="formColumns"></m-form>
      <template #footer>
        <div style="text-align:center;">
          <el-button @click="closeDialog" style="margin-right:30px;padding: 10px 20px;">取消</el-button>
          <el-button type="primary" style="margin-bottom:20px;padding: 10px 20px;" @click="signOrTemplate">确认</el-button>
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


    // 覆盖多选框颜色样式
    :deep(.el-select .el-input.is-focus .el-input__inner) {
      border-color: rgba(11,178,144,1);
    }
  }
</style>
