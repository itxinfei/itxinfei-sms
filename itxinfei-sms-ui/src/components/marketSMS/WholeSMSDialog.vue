<template>
  <div class="WholeSMSDialog">
    <el-dialog :title="title" v-model="dialogModel" :before-close="closeDialog" :close-on-click-modal="false" :show-close="true" width="660px" top="22vh">
      <m-form ref="mformRef" :formData="formData" :columns="formColumns">
        <template #template>
          <m-select v-model="formData.template" :get-list="getTemplateSelect" @change="getItemTemplate"></m-select>
        </template>
        <template #wordText>
          <div class="wordText">
            <p>{{ formData.content }}</p>
          </div>
        </template>
        <template #value>
          <el-radio-group v-model="formData.value" @change="getValue">
            <el-radio :label="0">导入收信人</el-radio>
            <el-radio :label="1">添加收信人</el-radio>
          </el-radio-group>
        </template>
        <template #fileUpdate v-if="formData.value === 0">
          <UploadBtn :disabled="fileName.length >= 1" type="primary" class="upload-btn" :fileSuffix="fileSuffixXls" maxSize="10" @success="wholeSMSSuccess" updateType="营销"><Paperclip class="btn-icon" />选择文件</UploadBtn>
          <div class="change-position">
            <el-button type="text" class="btn-style" @click="downLoadFile">下载模板</el-button>
            <span>（仅支持Excel文件，小于2M）</span>
          </div>
          <!-- 展示上传文件名部分 -->
          <div class="file-list">
            <p class="file-item" v-for="(item, index) in fileName" :key="index">
              <span>{{ item.name }}</span>（<span>{{ item.size }}</span>）
              <el-button @click="deleteUpdateFiles(item, index)" type="text" class="file-delete">删除</el-button>
              <el-button v-if="item.errormsgs.length > 0" @click="detailsUpdateFiles(index)" type="text" class="file-detail">失败详情</el-button>
            </p>
          </div>
        </template>
      </m-form>
      <template #footer>
        <div class="footer-btn">
          <el-button @click="closeDialog" class="btn-sty">取消</el-button>
          <el-button type="primary" class="btn-sty" @click="addOrUpdateSign">确认</el-button>
        </div>
      </template>
    </el-dialog>
    <el-dialog title="失败详情" v-model="centerDialogVisible" width="435px" center :show-close="true" top="32vh" class="dia-fail-black">
      <div class="over-info">
        <div class="fail-content">
          <h3 class="fail-title">导入失败，格式错误!</h3>
          <p>
            <span>{{fileName.length > 0 && fileName[failIndex]?.errormsgs?.join(',')}}</span>
          </p>
        </div>
      </div>
      <template #footer>
        <div class="footer-btn">
          <el-button type="primary" @click="centerDialogVisible = false" class="btn-sty">确 定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { Paperclip } from '@element-plus/icons-vue'
import { ref, reactive, computed, watch, h } from 'vue'
import { ElButton, ElTooltip, ElMessageBox, ElMessage } from 'element-plus'
import api from '@/api'
// 图片资源：Vite 原生支持别名 import，替代原 require('@/assets/...')
import delImg from '@/assets/marketSMS/del.png'
import addImg from '@/assets/marketSMS/add.png'

interface ListType {
  signature: string
}

const props = withDefaults(defineProps<{
  title?: string
  dialogShow?: boolean
  dialogData?: Record<string, any>
}>(), {
  title: '',
  dialogShow: false,
  dialogData: () => ({})
})

const emit = defineEmits<{
  (e: 'closeDialog'): void
}>()

// el-dialog v-model 不能直接绑 prop，computed 中转
const dialogModel = computed({
  get: () => props.dialogShow,
  set: () => emit('closeDialog')
})

const mformRef = ref<any>(null)
const centerDialogVisible = ref(false)
const failIndex = ref(0)

const fileSuffixXls = ['xlsx', 'xls']
const fileName = ref<any[]>([])

const formData = reactive<any>({
  ...props.dialogData,
  value: 0,
  template: '',
  list: [] as any,
  paramFieldsList: [] as any,
  content: ''
})

// dialogData 整体替换时重置表单（原 @Watch('dialogData', { immediate: true })）
watch(() => props.dialogData, () => {
  Object.assign(formData, {
    ...props.dialogData,
    value: 0,
    list: [{
      inputValue: ''
    }],
    paramFieldsList: []
  })
}, { immediate: true })

// 模板字段变化时重建参数列（原 @Watch('dialogData.template', { deep: true })）
watch(() => props.dialogData?.template, () => {
  fileName.value = []
  if (props.dialogData?.template) {
    const newList = []
    const newJsonContent = JSON.parse(props.dialogData.content)
    for (const item in newJsonContent) {
      newList.push({
        objKey: item,
        objValue: newJsonContent[item]
      })
    }
    formData.paramFieldsList = [
      ...newList
    ]
    formData.content = props.dialogData.contentText
    formData.value = props.dialogData.mobileFile ? 0 : 1
    if (!props.dialogData.mobileFile) formData.list = props.dialogData.mobiles.split(',').map((obj: any) => ({ inputValue: obj }))
    if (props.dialogData.mobileFile) fileName.value.push({ name: props.dialogData.mobileFile, size: 0 })
    // this.getItemTemplate(this.formData.template)
    formData.content = formData.contentText
    // this.postTemplateBuild({ code: this.formData.template, content: JSON.stringify(this.formData.paramFieldsList.map((obj: any) => ({ [obj.objKey]: obj.objValue }))) })
  }
})

const formColumns = computed(() => {
  return [
    {
      label: '主题：',
      prop: 'title',
      placeholder: '请输入',
      span: 22,
      el: 'input',
      rules: {
        required: true,
        trigger: 'blur',
        message: '主题不能为空'
      }
    },
    {
      label: '签名名称：',
      prop: 'signature',
      placeholder: '请选择',
      span: 22,
      el: 'mSelect',
      getList: api.getSignatureSelect,
      clearable: true,
      rules: {
        required: true,
        trigger: 'blur',
        message: '签名名称不能为空'
      }
    },
    {
      label: '模板：',
      prop: 'template',
      placeholder: '请选择',
      span: 22,
      el: 'mSelect',
      clearable: true,
      rules: {
        required: true,
        trigger: 'blur',
        message: '模板不能为空'
      }
    },
    ...getFieldsColumns(),
    {
      label: '预览：',
      prop: 'wordText',
      span: 19
    },
    {
      label: '收信人：',
      prop: 'value',
      span: 22,
      rules: {
        required: true,
        trigger: 'change',
        message: ''
      }
    },
    {
      prop: 'fileUpdate',
      span: 19,
      offset: 3
    },
    ...(formData.value === 1 ? [
      ...getOtherColumns()
    ] : [])
  ]
})

function getTemplateSelect () {
  return api.getTemplateSelect()
}

// 模板改变取值
function getItemTemplate (code: string) {
  // TODO
  if (code) api.getTemplateParamFields({ code }).then((res: any) => {
    if (res && res !== null) {
      formData.paramFieldsList = res.data.map((obj: any) => {
        return {
          objKey: obj,
          objValue: ''
        }
      })
      formData.content = res.content
    }
  })
}

function closeDialog () {
  resetForm()
  fileName.value = []
  emit('closeDialog')
}

function getValue (data: number) {
  if (data === 1) formData.list = [{ inputValue: '' }]
  else {
    fileName.value = []
  }
}

// 获取返回数据
function wholeSMSSuccess (data: any) {
  fileName.value.push({
    name: data.name,
    size: data.size,
    mobiles: data.mobiles,
    errormsgs: data.errormsgs
  })
  // ElMessageBox 渲染到 body，拿不到组件 scoped 属性，只能用内联样式（值统一走 token）
  const vnode = (
    h('div', { style: 'border-radius: var(--radius-md);' }, [
      h('h1', { style: 'text-align:center;font-size: var(--font-xl);' }, '导入完毕！'),
      h('p', { style: 'text-align:center;margin-bottom: var(--space-4);' }, [
        h('span', { style: 'color: var(--text-title);font-size: var(--font-lg);font-weight: 500;' }, '成功导入'),
        h('span', { style: 'color: var(--brand);font-weight: 700;font-size: var(--font-lg);' }, `${data.count - data.fail}`),
        h('span', ''), h('span', { style: 'color: var(--text-title);font-size: var(--font-lg);font-weight: 500;' }, '失败'),
        h('span', { style: 'color: var(--state-danger);font-weight: 700;font-size: var(--font-lg);' }, `${data.fail}`)
      ])
    ])
  )
  ElMessageBox({
    message: vnode,
    confirmButtonText: '确定'
  })
}

function resetForm () {
  mformRef.value?.resetFields()
  fileName.value = []
}

function downLoadFile () {
  window.location.href = '/static/导入收信人模板.xlsx'
}

function addOrUpdateSign () {
  mformRef.value?.validate().then((value: boolean) => {
    if (value) {
      if (formData.value === 0 && fileName.value.length === 0) {
        ElMessage.error('文件导入不能为空')
      } else {
        const selectList = formData.paramFieldsList.map((obj: any) => ({ [obj.objKey]: obj.objValue }))
        const moreMobiles = formData.value === 0 ? fileName.value.map((obj: any) => (obj.mobiles)).join().split(',').join(',') : formData.list.map((obj: any) => (obj.inputValue)).join(',')
        const params = {
          ...formData,
          content: JSON.stringify(selectList),
          mobiles: moreMobiles,
          mobileFile: formData.value === 0 ? fileName.value[0].name : null
        }
        delete params.list
        delete params.paramFieldsList
        // 文件上传类
        if (formData.value === 0 && fileName.value.length !== 0) {
          props.title === '新建短信' ? updateOrAdd(params) : editMarketing(params)
        } else if (formData.value === 1) {
          props.title === '新建短信' ? updateOrAdd(params) : editMarketing(params)
        } else {
          ElMessage.error('文件导入不能为空')
          return
        }
      }

    } else {
      // this.$message.error()
    }
  })
}

function updateOrAdd (params: any) {
  api.addMarketing(params).then((res: any) => {
    if (res === true || res !== null) {
      emit('closeDialog')
      ElMessage.success('新建短信成功')
      fileName.value = []
    }
  })
}

function editMarketing (params: any) {
  api.editMarketing(params).then((res: any) => {
    if (res === true || res !== null) {
      emit('closeDialog')
      ElMessage.success('修改短信成功')
      fileName.value = []
    }
  })
}

function addDomain () {
  if (formData.list.length >= 10) {
    ElMessage.error('收信人手机号最多添加十个')
    return
  }
  formData.list.push({
    inputValue: ''
  })
}

function postTemplateBuild (params: any) {
  api.postTemplateBuild(params).then((res: any) => {
    if (res) {
      formData.content = res
      // this.$forceUpdate()
    }
  })
}

function getFieldsColumns () {
  return formData.paramFieldsList.map((obj: any, index: number) => {
    return [
      {
        label: obj ? `${obj.objKey}：` : `变量${index + 1}：`,
        prop: `paramFieldsList[${index}].objValue`,
        el: 'input',
        span: 22,
        placeholder: `请输入${obj.objKey}`,
        listeners: {
          change: () => {
            formData.paramFieldsList.forEach((obj: any) => {
              if (obj.objValue && formData.content) {
                // formData.content = formData.content.replace('$', '').replace('{', '').replace('}', '').replace(`${obj.objKey}`, obj.objValue)
                postTemplateBuild({ code: formData.template, content: JSON.stringify(formData.paramFieldsList.map((obj: any) => ({ [obj.objKey]: obj.objValue })) )})
                // this.$forceUpdate()
              }
            })
          }
        },
        rules: {
          required: true,
          trigger: 'blur',
          message: `${obj.objKey}不能为空`
        }
      }
    ]
  }).flat()
}

function getOtherColumns () {
  return formData.list.map((obj: any, index: number) => {
    return [
      {
        prop: `list[${index}].inputValue`,
        el: 'input',
        span: 16,
        offset: 3,
        placeholder: `请输入手机号${index + 1}`,
        rules: {
          required: true,
          trigger: 'blur',
          validator: (rule: any, value: string, callback: Function) => {
            if (!value) {
              callback(new Error('手机号不能为空'))
            } else {
              const reg = /^[1][3,4,5,7,8][0-9]{9}$/
              if (!reg.test(value)) {
                callback(new Error('手机号格式不正确'))
              } else {
                callback()
              }
            }
          }
        }
      },
      {
        prop: `del${index}`,
        span: 2,
        render:
          formData.list.length !== 1 && index !== 0 ? (
            () => h(ElButton, { type: 'text', onClick: () => { formData.list.splice(index, 1) } }, [
              h(ElTooltip, { class: 'item', effect: 'dark', content: `点击删除第${index + 1}收信人手机号`, placement: 'top' }, () => h('img', { src: delImg, alt: '' }))
            ])
          ) : null
      },
      {
        prop: `add${index}`,
        span: 2,
        render: index === 9 ? null : (
          () => h(ElButton, { type: 'text', onClick: addDomain }, [
            h(ElTooltip, { class: 'item', effect: 'dark', content: '点击新增', placement: 'top' }, () => h('img', { src: addImg, alt: '' }))
          ])
        )
      }
    ]
  }).flat()
}

// 删除上传文件操作
function deleteUpdateFiles (item: string, index: number) {
  // TODO
  fileName.value.splice(index, 1)
  ElMessage.success('文件删除成功')
}

function detailsUpdateFiles (index: number) {
  centerDialogVisible.value = true
  failIndex.value = index
}
</script>

<style lang="scss" scoped>
  .WholeSMSDialog {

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

    // 设置短信模板样式
    .wordText {
      font-size: var(--font-base);
      font-family: var(--font-sans);
      font-weight: 400;
      text-align: left;
      color: var(--text-caption);
      line-height: 20px;
      p {
        margin: 0;
        margin-top: var(--space-1);
      }
    }

    .upload-btn {
      margin-left: var(--space-4);
      vertical-align: middle;
    }

    // 已上传文件列表
    .file-list {
      margin-top: var(--space-1);
      margin-left: var(--space-4);
    }
    .file-item {
      color: var(--text-title);
    }
    .file-delete {
      margin-left: var(--space-5);
      color: var(--state-danger);
    }
    .file-detail {
      margin-left: var(--space-5);
      color: var(--brand);
    }

    // 改变下载模板位置
    .change-position {
      position: absolute;
      right: 0;
      display: inline-block;
      .btn-style {
        font-size: var(--font-base);
        font-family: var(--font-sans);
        font-weight: 400;
        text-align: left;
        color: var(--brand);
        line-height: 20px;
      }
      span {
        font-size: var(--font-base);
        font-family: var(--font-sans);
        font-weight: 400;
        text-align: left;
        color: var(--text-caption);
        line-height: 20px;
      }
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

    .fail-title {
      color: var(--state-danger);
      text-align: center;
    }

    .dia-fail-black {
      .over-info {
        width: 380px;
        height: 200px;
        overflow: auto;
        z-index: 1;
      }
      .over-info::-webkit-scrollbar {
        width: 5px;
        height: 1px;
      }
      .over-info::-webkit-scrollbar-thumb {
        border-radius: var(--radius-sm);
        background-color: var(--line-strong);
      }
      .over-info::-webkit-scrollbar-track {
        box-shadow: var(--shadow-card);
        background: var(--fill-hover);
        border-radius: var(--radius-sm);
      }
    }
  }
</style>
