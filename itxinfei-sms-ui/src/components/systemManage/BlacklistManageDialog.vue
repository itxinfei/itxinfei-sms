<template>
  <div class="blacklistManage-dialog">
    <el-dialog :title="title" v-model="dialogShowProxy" :before-close="closeDialog" :close-on-click-modal="false" :show-close="true" width="660px" top="32vh" class="info-dialog">
      <m-form :columns="formColumns" :formData="formData" ref="mformRef">
        <template #addressBook>
          <UploadBtn :fileSuffix="['xlsx', 'xls']" maxSize="10" @success="getBlackList" updateType="黑名单"><Paperclip class="btn-icon" />导入文件</UploadBtn>
          <div class="change-position">
            <el-button type="text" class="btn-style" @click="downLoadFile">下载模板</el-button>
            <span>（仅支持Excel文件，小于2M）</span>
          </div>
        </template>
        <!-- 展示上传文件名部分 -->
        <template #fileList>
          <div class="file-list">
            <p v-for="(item, index) in fileName" :key="index" class="file-item">
              <span class="file-name">{{ item.name }}</span>（<span>{{ item.size }}</span>）
              <el-button @click="deleteUpdateFiles(item, index)" type="text" class="file-delete">删除</el-button>
              <el-button v-if="fileName[index].isShow" @click="detailsUpdateFiles(index)" type="text" class="file-detail">失败详情</el-button>
            </p>
          </div>
        </template>
      </m-form>
      <template #footer>
        <div class="footer-btn">
          <el-button @click="closeDialog" class="btn-sty">取消</el-button>
          <el-button type="primary" class="btn-sty" @click="importExcel">确认</el-button>
        </div>
      </template>
    </el-dialog>
    <el-dialog title="失败详情" v-model="centerDialogVisible" width="435px" center :show-close="true" top="32vh" class="dia-fail-black">
      <div class="over-info">
        <div class="all-info">
          <div class="fail-content" v-if="fileName.length > 0 && (fileName[failIndex]?.matchErrorMsg?.length ?? 0) > 0">
            <h3 class="fail-title">导入失败，格式错误!</h3>
            <p>
              <span>{{fileName[failIndex]?.matchErrorMsg && fileName[failIndex]?.matchErrorMsg?.join(',')}}</span>
            </p>
          </div>
          <div class="fail-content" v-if="fileName.length > 0 && (fileName[failIndex]?.nullErrorMsg?.length ?? 0) > 0">
            <h3 class="fail-title">导入失败，数据为空!</h3>
            <p>
              <span>{{fileName[failIndex]?.nullErrorMsg && fileName[failIndex]?.nullErrorMsg?.join(',')}}</span>
            </p>
          </div>
          <div class="fail-content" v-if="fileName.length > 0 && (fileName[failIndex]?.duplicateErrorMsg?.length ?? 0) > 0">
            <h3 class="fail-title">导入失败，数据重复!</h3>
            <p>
              <span>{{fileName[failIndex]?.duplicateErrorMsg && fileName[failIndex]?.duplicateErrorMsg?.join(',')}}</span>
            </p>
          </div>
        </div>
      </div>

      <template #footer>
        <span class="dialog-footer">
          <el-button type="primary" @click="centerDialogVisible = false" class="btn-sty">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { Paperclip } from '@element-plus/icons-vue'
import { ref, computed, h } from 'vue'
import { ElMessageBox, ElMessage } from 'element-plus'

const props = withDefaults(defineProps<{
  dialogShow?: boolean
  title?: string
}>(), {
  dialogShow: false,
  title: ''
})

const emit = defineEmits<{
  (e: 'closeDialog'): void
}>()

// el-dialog v-model 不能直接绑 prop，computed 中转
const dialogShowProxy = computed({
  get: () => props.dialogShow,
  set: () => emit('closeDialog')
})

const mformRef = ref<any>(null)
const formData = ref<any>({})
const centerDialogVisible = ref(false)
const fileName = ref<any[]>([])
const failIndex = ref(0)

const formColumns = computed(() => {
  return [
    {
      label: '通信录：',
      prop: 'addressBook',
      span: 22,
      rules: {
        required: true,
        trigger: 'blur',
        message: '通信录不能为空'
      }
    },
    {
      prop: 'fileList',
      span: 22,
      labelWidth: '50px'
    }
  ]
})

function closeDialog () {
  emit('closeDialog')
  fileName.value = []
}

function deleteUpdateFiles (item: string, index: number) {
  fileName.value.splice(index, 1)
  ElMessage.success('文件删除成功')
}

function detailsUpdateFiles (index: number) {
  failIndex.value = index
  centerDialogVisible.value = true
}

function getBlackList (data: any) {
  // TODO
  fileName.value.push({
    name: data.name,
    size: data.size,
    duplicateErrorMsg: data.duplicateErrorMsg ? data.duplicateErrorMsg : [],
    matchErrorMsg: data.matchErrorMsg ? data.matchErrorMsg : [],
    nullErrorMsg: data.nullErrorMsg ? data.nullErrorMsg : [],
    isShow: data.duplicateErrorMsg.length === 0 && data.matchErrorMsg.length === 0 && data.nullErrorMsg.length === 0 ? false : true
  })
  const vnode = (
    // ElMessageBox 渲染在 body，拿不到本组件 scoped 属性，只能用内联样式；值仍走 token
    h('div', { style: 'border-radius: var(--radius-sm); top: 18%;' }, [
      h('h1', { style: 'text-align: center; font-size: var(--font-xl);' }, '导入完毕！'),
      h('p', { style: 'text-align: center; margin-bottom: var(--space-4);' }, [
        h('span', { style: 'color: var(--text-title); font-size: var(--font-lg); font-weight: 500;' }, '成功导入'),
        h('span', { style: 'color: var(--brand); font-weight: 700; font-size: var(--font-lg);' }, `${data.total - data.fail}`),
        h('span', ''),
        h('span', { style: 'color: var(--text-title); font-size: var(--font-lg); font-weight: 500;' }, '失败'),
        h('span', { style: 'color: var(--state-danger); font-weight: 700; font-size: var(--font-lg);' }, `${data.fail}`)
      ])
    ])
  )
  ElMessageBox({
    message: vnode,
    confirmButtonText: '确定'
  })
}

function downLoadFile () {
  window.location.href = '/static/导入黑名单模板.xlsx'
}

function importExcel () {
  if (fileName.value.length === 0) {
    ElMessage.error('通讯录不能为空')
    return
  } else {
    ElMessage.success('黑名单导入完毕')
    emit('closeDialog')
    fileName.value = []
  }
}
</script>

<style lang="scss" scoped>
  .blacklistManage-dialog {
    position: relative;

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

    .file-list {
      margin-top: var(--space-2);
      margin-left: var(--space-6);
    }

    .file-delete,
    .file-detail {
      margin-left: var(--space-5);
    }

    .file-delete {
      color: var(--state-danger);
    }

    .file-detail {
      color: var(--brand);
    }

    .dia-fail-black {
      .over-info {
        width: 380px;
        height: 200px;
        overflow: auto;
        z-index: 1;

        .all-info {
          padding-left: var(--space-5);
          margin: 0 auto;
          overflow: auto;
        }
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
        background: var(--line);
        border-radius: var(--radius-sm);
      }
    }

    :deep(.el-dialog__title) {
      font-size: var(--font-lg);
      font-family: var(--font-sans);
      font-weight: 600;
      text-align: left;
      color: var(--text-title);
      line-height: 22px;
    }

    .footer-btn {
      display: flex;
      justify-content: center;
      gap: var(--space-5);
      text-align: center;

      // 朴素按钮的 hover / focus：交给 Element Plus 按钮变量，不写 :deep
      --el-button-hover-text-color: var(--brand);
      --el-button-hover-border-color: var(--brand);

      .btn-sty {
        padding: var(--space-3) var(--space-5);
      }
    }
  }
</style>
