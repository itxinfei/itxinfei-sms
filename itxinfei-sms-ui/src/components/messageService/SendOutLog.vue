<template>
  <div class="SendOutLog">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns"></m-form>
    </div>
    <m-table :tableData="tableData" :columns="tableColumns" @pageChange="pageChange" :page="pageInfo" :stripe="false" layout="total, prev, pager, next, jumper">
      <template #btn="{ row }">
        <div class="status-cell">
          <span v-if="row.status === 1" :class="{ 'active': row.status === 1 }">成功</span>
          <span v-else :class="{ 'activeFile': row.status === 0 }">失败</span>
        </div>
      </template>
    </m-table>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, h } from 'vue'
import { ElButton } from 'element-plus'
import { PageInfo } from '@/types/index'
import { monthOneDay, formatTodayDate } from '@/utils/formValidate'
import api from '@/api'

// 查询表单数据（默认最近一个月区间）
const formData = ref<any>({
  dateArr: [ monthOneDay(), formatTodayDate() ]
})

const tableData = ref<any[]>([])

const pageInfo = ref({
  pageSize: 15,
  pageNum: 1,
  total: 0
})

// 搜索表单列定义：手机号 / 签名名称 / 模板名称 / 应用名称 / 创建时间 / 按钮区
const formColumns = computed(() => [
  {
    label: '手机号：',
    prop: 'mobile',
    span: 7,
    placeholder: '请输入',
    el: 'input'
  },
  {
    label: '签名名称：',
    prop: 'signatureName',
    span: 7,
    labelWidth: '120px',
    placeholder: '请输入',
    el: 'input'
  },
  {
    label: '模板名称：',
    prop: 'templateName',
    span: 7,
    labelWidth: '120px',
    placeholder: '请输入',
    el: 'input'
  },
  {
    label: '应用名称：',
    prop: 'platformName',
    span: 7,
    placeholder: '请输入',
    el: 'input'
  },
  {
    label: '创建时间：',
    prop: 'dateArr',
    el: 'date-picker',
    'value-format': 'YYYY-MM-DD',
    format: 'YYYY-MM-DD',
    type: 'daterange',
    labelWidth: '120px',
    span: 7,
    pickerOptions: {
      disabledDate(time: any) {
          return time.getTime() > Date.now()
      }
    },
    'prefix-icon': ''
  },
  {
    prop: 'btn',
    span: 7,
    render: () => {
      // m-form 的 render 结果由子组件渲染，容器类需父组件用 :deep() 才能命中
      return h('div', { class: 'search-actions' }, [
        h(ElButton, { type: 'primary', onClick: getList }, () => '搜索'),
        h(ElButton, { onClick: resetFun }, () => '重置')
      ])
    }
  }
])

// 表格列定义
const tableColumns = [
  {
    label: '创建时间',
    prop: 'createTime'
  },
  {
    label: '通道名称',
    prop: 'configName'
  },
  {
    label: '签名名称',
    prop: 'signatureName'
  },
  {
    label: '模板名称',
    prop: 'templateName'
  },
  {
    label: '应用',
    prop: 'platformName'
  },
  {
    label: '手机号',
    prop: 'mobile'
  },
  {
    label: '耗时（秒）',
    prop: 'useTime'
  },
  {
    label: '状态',
    prop: 'btn'
  }
]

// 进入页面即拉取发送日志（对应 Vue2 的 created）
getList()

function getList () {
  const { pageNum, pageSize } = pageInfo.value
  const params = {
    current: pageNum,
    size: pageSize,
    mobile: formData.value.mobile,
    signatureName: formData.value.signatureName,
    templateName: formData.value.templateName,
    platformName: formData.value.platformName,
    startCreateTime: formData.value.dateArr ? formData.value.dateArr[0] + ' 00:00:00' : null,
    endCreateTime: formData.value.dateArr ? formData.value.dateArr[1] + ' 23:59:59' : null
  }
  api.getLogSendPage(params).then((res: any) => {
    if (res && res !== null) {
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

function pageChange (page: PageInfo) {
  pageInfo.value = page
  getList()
}
</script>

<style lang="scss" scoped>
  .SendOutLog {
    .status-cell {
      height: 40px;
      line-height: 40px;
    }
    .active {
      color: var(--brand);
      font-weight: 700;
    }
    .activeFile {
      color: var(--state-danger);
      font-weight: 700;
    }
    :deep(.el-table--border), :deep(.el-table--group) {
      border: 1px solid var(--line);
      border-radius: var(--radius-sm);
    }

    // 搜索按钮区在 m-form 内渲染，必须穿透
    :deep(.search-actions) {
      display: flex;
      gap: var(--space-4);
    }
  }
</style>
