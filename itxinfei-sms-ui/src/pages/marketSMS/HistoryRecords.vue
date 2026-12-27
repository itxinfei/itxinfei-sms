<template>
  <div class="HistoryRecords">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns"></m-form>
    </div>
    <m-table :tableData="tableData" :columns="tableColumns" @pageChange="pageChange" :page="pageInfo" :stripe="true">
      <template #sendTotal="{ row }">
        <span class="total">{{row['发送总数（条）']}}</span>
      </template>
      <template #sendSuccess="{ row }">
        <span class="success">{{row['发送成功（条）']}}</span>
      </template>
      <template #sendFail="{ row }">
        <span class="file">{{row['发送失败（条）']}}</span>
      </template>
      <template #btn="{ row }">
        <el-tooltip class="item" effect="dark" content="点击查看" placement="top">
          <el-button class="btn-img" type="text"><img src="@/assets/marketSMS/xiangqing.png" alt="" /></el-button>
        </el-tooltip>
        <el-tooltip class="item" effect="dark" content="点击重发" placement="top">
          <el-button @click="recordsFun(row)" class="btn-img" type="text"><img src="@/assets/marketSMS/xinxichakan.png" alt="" /></el-button>
        </el-tooltip>
      </template>
    </m-table>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, h } from 'vue'
import { ElButton, ElMessage } from 'element-plus'
import { PageInfo } from '@/types/index'

const formData = ref<any>({})
// TODO 静态假数据，原样保留
const tableData = ref([
  {
    date: '2020',
    content: '人工智能大咖座谈会',
    info: '&#91心飞]您的验证码…',
    name: '慕容小鱼',
    type: 0
  },
  {
    date: '2020',
    content: '人工智能大咖座谈会',
    info: '&#91心飞]您的验证码…',
    name: '慕容小鱼',
    type: 1
  },
  {
    date: '2020',
    content: '人工智能大咖座谈会',
    info: '&#91心飞]您的验证码…',
    name: '慕容小鱼',
    type: 0
  },
  {
    date: '2020',
    content: '人工智能大咖座谈会',
    info: '&#91心飞]您的验证码…',
    name: '慕容小鱼',
    type: 1
  }
])
const pageInfo = ref({
  pageSize: 15,
  pageNum: 1,
  total: 0
})

const formColumns = computed(() => {
  return [
    {
      label: '签名名称：',
      prop: '签名名称',
      span: 6,
      el: 'input',
      placeholder: '请输入'
    },
    {
      label: '主题名称：',
      prop: '主题名称',
      span: 6,
      el: 'input',
      placeholder: '请输入'
    },
    {
      label: '发送时间：',
      prop: '发送时间',
      el: 'date-picker',
      type: 'dates',
      span: 6
    },
    {
      prop: 'btn',
      span: 6,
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
    label: '发送时间',
    prop: '发送时间'
  },
  {
    label: '签名名称',
    prop: '签名名称'
  },
  {
    label: '主题名称',
    prop: '主题名称'
  },
  {
    label: '发送总数（条）',
    slot: 'sendTotal',
    prop: 'sendTotal'
  },
  {
    label: '发送成功（条）',
    slot: 'sendSuccess',
    prop: 'sendSuccess'
  },
  {
    label: '发送失败（条）',
    slot: 'sendFail',
    prop: 'sendFail'
  },
  {
    label: '操作',
    prop: 'btn'
  }
]

function getList () {
  // TODO
}

function resetFun () {
  formData.value = {}
}

function pageChange (pageInfoData: PageInfo) {
  pageInfo.value = pageInfoData
}

function recordsFun (item: any) {
  ElMessage.success('短信已发出，请稍后查看结果！')
}
</script>

<style lang="scss" scoped>
  .HistoryRecords {
    // 统计三色口径：总数 --text-title、成功 --brand、失败 --state-danger
    .total {
      color: var(--text-title);
      font-weight: 500;
    }
    .success {
      color: var(--brand);
      font-weight: 500;
    }
    .file {
      color: var(--state-danger);
      font-weight: 500;
    }
    .btn-img {
      img {
        width: 24px;
        height: 24px;
        margin-right: var(--space-3);
      }
    }
    // 搜索按钮区在 m-form 内渲染，必须穿透
    :deep(.search-actions) {
      display: flex;
      gap: var(--space-4);
      padding: 0 var(--space-6);
    }
  }
</style>
