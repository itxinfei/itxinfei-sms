<template>
  <div class="whole-SMS">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns"></m-form>
    </div>
    <div class="page-actions">
      <el-button type="primary" @click="addWholeSMS('add')">
        <el-icon class="icon-sign"><CirclePlus /></el-icon>
        新建短信
      </el-button>
      <el-button @click="getRecords" class="delete">
        <Clock class="record-icon" />
        历史记录
      </el-button>
    </div>
    <m-table :tableData="tableData" :columns="tableColumns" @pageChange="pageChange" :page="pageInfo" :stripe="true" :border="false" layout="total, prev, pager, next, jumper">
      <template #btn="{ row }">
        <div>
          <!-- 查看 -->
          <el-tooltip class="item" effect="dark" content="点击查看" placement="top">
            <el-button class="btn-img" type="text" @click="getItemObj(row)"><img src="@/assets/marketSMS/chakan.png" alt="" /></el-button>
          </el-tooltip>
          <!-- 通过 -->
          <el-tooltip class="item" effect="dark" content="点击通过" placement="top">
            <el-button class="btn-img" type="text" @click="adoptOrRefuseOrdel('adopt', row)"><img src="@/assets/marketSMS/tongguo.png" alt="" /></el-button>
          </el-tooltip>
          <!-- 拒绝 -->
          <el-tooltip class="item" effect="dark" content="点击拒绝" placement="top">
            <el-button class="btn-img" type="text" @click="adoptOrRefuseOrdel('refuse', row)"><img src="@/assets/marketSMS/jujue.png" alt="" /></el-button>
          </el-tooltip>
          <!-- 删除 -->
          <el-tooltip class="item" effect="dark" content="点击删除" placement="top">
            <el-button class="btn-img" type="text" @click="adoptOrRefuseOrdel('delete', row)"><img src="@/assets/marketSMS/shanchu.png" alt="" /></el-button>
          </el-tooltip>
        </div>
      </template>
    </m-table>
    <!-- 新增和修改 -->
    <WholeSMSDialog :dialogShow="dialogShow" :title="wholeTitle" @closeDialog="closeDialog" :dialogData="sendWholeDiaData" />
    <!-- 弹框动作 -->
    <el-dialog v-model="centerDialogVisible" :width="diaTypeInfo === '确认通过?' ? '371px' : '322px'" center :show-close="false" top="22vh" class="dia-whole">
      <span class="diaLog-span">{{diaTypeInfo}}</span>
      <p v-if="diaTypeInfo === '确认通过?'">确认后该信息将直接发送，并且不 可撤回，确认通过吗？</p>
      <template #footer>
        <div class="footer-btn">
          <el-button @click="centerDialogVisible = false" class="btn-sty">取 消</el-button>
          <el-button type="primary" @click="deteleWholeDialog" class="btn-sty">确 定</el-button>
        </div>
      </template>
    </el-dialog>
    <!-- 短信详情 -->
    <el-dialog title="短信详情" v-model="dialogVisible" width="660px" top="22vh">
      <m-form :formData="formInfoData" :columns="formInfoColums" />
      <template #footer>
        <div class="footer-btn">
          <el-button type="primary" @click="dialogVisible = false" class="btn-sty">确 定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { Clock } from '@element-plus/icons-vue'
import { ref, computed, watch, h } from 'vue'
import { useRouter } from 'vue-router'
import { ElButton, ElMessage } from 'element-plus'
import { CirclePlus } from '@element-plus/icons-vue'
import WholeSMSDialog from './WholeSMSDialog.vue'
import { PageInfo } from '@/types/index'
import { getList as requestList } from '@/api/ajax'
import api from '@/api'

const props = defineProps<{
  tabsIndex: number
}>()

const router = useRouter()

const formData = ref<any>({})
const formInfoData = ref<any>({})
const centerDialogVisible = ref(false)
const dialogVisible = ref(false)
const wholeTitle = ref('新建短信')
const sendWholeDiaData = ref<any>({})
const diaTypeInfo = ref('确认删除?')
const dialogShow = ref<boolean>(false)
const pageInfo = ref({
  pageSize: 15,
  pageNum: 1,
  total: 0
})
const idsObj = ref<any>({})
const tableData = ref<any[]>([])

const formColumns = computed(() => {
  return [
    {
      label: '提交时间：',
      prop: 'dateArr',
      el: 'date-picker',
      type: 'daterange',
      span: 6,
      'prefix-icon': ''
    },
    {
      label: '主题名称：',
      prop: 'title',
      span: 6,
      placeholder: '请输入',
      labelWidth: '120px',
      el: 'input'
    },
    {
      label: '申请人：',
      prop: 'createUserName',
      span: 6,
      placeholder: '请输入',
      labelWidth: '120px',
      el: 'input'
    },
    {
      prop: 'btn',
      span: 6,
      align: 'left',
      render: () => {
        return h('div', { class: 'search-actions' }, [
          h(ElButton, { type: 'primary', onClick: getList }, '搜索'),
          h(ElButton, { onClick: resetFun }, '重置')
        ])
      }
    }
  ]
})

const tableColumns = [
  {
    label: '创建时间',
    prop: 'createTime',
    align: 'left'
  },
  {
    label: '主题',
    prop: 'title',
    align: 'left'
  },
  {
    label: '短信内容',
    prop: 'contentText',
    'show-overflow-tooltip': true,
    align: 'left'
  },
  {
    label: '申请人',
    prop: 'createUserName',
    align: 'left'
  },
  {
    label: '状态',
    prop: 'status',
    format (obj: any) {
      switch (obj.status) {
        case 0: return '待审核'
        case 1: return '通过'
        case 2: return '驳回'
      }
    },
    align: 'left'
  },
  {
    prop: 'btn',
    label: '操作',
    align: 'left'
  }
]

const formInfoColums = [
  {
    label: '主题：',
    prop: 'title',
    span: 22
  },
  {
    label: '内容：',
    prop: 'contentText',
    span: 22
  },
  {
    label: '申请人：',
    prop: 'createUserName',
    span: 22
  },
  {
    label: '提交时间:',
    prop: 'createTime',
    span: 22
  }
]

// tabsIndex 变化时重新拉取列表
watch(() => props.tabsIndex, () => {
  getList()
}, { immediate: true })

function getList () {
  // tabsIndex 0通过 1审核中 2已拒绝 3已通过
  const { pageSize, pageNum } = pageInfo.value
  const params = {
    current: pageNum,
    size: pageSize,
    title: formData.value.title,
    createUserName: formData.value.createUserName,
    startCreateTime: formData.value.dateArr ? formData.value.dateArr[0] : null,
    endCreateTime: formData.value.dateArr ? formData.value.dateArr[1] : null,
    status: props.tabsIndex === 0 ? '' : props.tabsIndex === 1 ? 0 : props.tabsIndex === 2 ? 2 : 1
  }
  api.getMarketingPage(params).then((res: any) => {
    if (res && res.records !== null) {
      tableData.value = [
        ...res.records
      ]
      pageInfo.value.total = Number(res.total)
    }
  })
}

function resetFun () {
  formData.value = {}
}

function pageChange (pageInfoData: PageInfo) {
  pageInfo.value = pageInfoData
  getList()
}

// 详情接口
function getItemObj (obj: any) {
  dialogVisible.value = true
  requestList(`/api/marketing/${obj.id}`).then((res: any) => {
    if (res) {
      formInfoData.value = {
        ...res
      }
    }
  })
}

function addWholeSMS (type: string, item?: any) {
  dialogShow.value = true
  wholeTitle.value = type === 'add' ? '新建短信' : '修改短信'
  sendWholeDiaData.value = {
    ...(item || {})
  }
}

function deteleWholeDialog () {
  // 弹框动作
  // 审核短信
  let arcoss = 0
  diaTypeInfo.value === '确认通过?' ? arcoss = 1 : arcoss = 2
  if (diaTypeInfo.value !== '确认删除?') {
    api.examineMarketingAudit({ status: arcoss, id: idsObj.value.id }).then(() => {
      ElMessage.success(`${diaTypeInfo.value.slice(diaTypeInfo.value.length - 3, 4)}成功`)
      centerDialogVisible.value = false
      getList()
    })
  }
  // 删除短信
  if (diaTypeInfo.value === '确认删除?') {
    const ids = [ idsObj.value.id ]
    api.deleteMarketing(ids).then((res: any) => {
      if (res === true || res !== null) {
        ElMessage.success('删除成功')
        centerDialogVisible.value = false
        getList()
      }
    })
  }
}

function adoptOrRefuseOrdel (type: string, item: any) {
  idsObj.value = {}
  diaTypeInfo.value = type === 'delete' ? '确认删除?' : type === 'refuse' ? '确认拒绝?' : '确认通过?'
  centerDialogVisible.value = true
  idsObj.value = {
    ...item
  }
}

function closeDialog () {
  dialogShow.value = false
  getList()
}

function getRecords () {
  router.push({ path: '/businessStatist/MarketSMSStatist', query: { type: '营销' } })
}
</script>

<style lang="scss" scoped>
  .whole-SMS {

    :deep(.search-actions) {
      display: flex;
      gap: var(--space-4);
    }

    .page-actions {
      display: flex;
      gap: var(--space-5);
      margin-bottom: var(--space-5);
    }

    .record-icon {
      vertical-align: top;
    }

    .btn-img {
      img {
        width: 18px;
        height: 18px;
        margin-right: var(--space-3);
      }
    }
    :deep(.el-dialog) {
      border-radius: var(--radius-sm);
    }
    .diaLog-span {
      display: block;
      width: 100%;
      font-size: var(--font-xl);
      font-family: var(--font-sans);
      font-weight: 600;
      text-align: center;
      color: var(--text-title);
      line-height: 28px;
    }
    p {
      margin-left: var(--space-6);
      width: 240px;
      height: 56px;
      font-size: var(--font-lg);
      font-family: var(--font-sans);
      font-weight: 400;
      text-align: center;
      color: var(--text-title);
      line-height: 28px;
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
    :deep(.el-dialog__footer) {
      text-align: center;
    }
  }
</style>
