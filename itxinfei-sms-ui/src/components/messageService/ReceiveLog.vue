<template>
  <div class="ReceiveLog">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns"></m-form>
    </div>
    <m-table :tableData="tableData" :columns="tableColumns" @pageChange="pageChange" :page="pageInfo" :stripe="true" layout="total, prev, pager, next, jumper">
      <template #btn="{ row }">
        <div style="height: 40px;line-height: 40px;">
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

// 搜索表单列定义：签名名称 / 模板名称 / 应用名称 / 创建时间 / 按钮区
const formColumns = computed(() => [
  {
    label: '签名名称：',
    prop: 'signatureName',
    span: 7,
    placeholder: '请输入',
    el: 'input'
  },
  {
    label: '模板名称：',
    prop: 'templateName',
    span: 7,
    placeholder: '请输入',
    labelWidth: '120px',
    el: 'input'
  },
  {
    label: '应用名称：',
    prop: 'platformName',
    span: 7,
    placeholder: '请输入',
    labelWidth: '120px',
    el: 'input'
  },
  {
    label: '创建时间：',
    prop: 'dateArr',
    el: 'date-picker',
    'value-format': 'YYYY-MM-DD',
    format: 'YYYY-MM-DD',
    type: 'daterange',
    pickerOptions: {
      disabledDate(time: any) {
          return time.getTime() > Date.now()
      }
    },
    span: 7,
    'prefix-icon': ''
  },
  {
    prop: 'btn',
    span: 7,
    render: () => {
      return h('div', [
        h(ElButton, {
          type: 'primary',
          style: 'margin-left: 34px;margin-right: 17px;',
          onClick: getList
        }, () => '搜索'),
        h(ElButton, {
          onClick: resetFun
        }, () => '重置')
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
    label: '耗时（秒）',
    prop: 'useTime'
  },
  {
    label: '状态',
    prop: 'btn'
  }
]

// 进入页面即拉取接收日志（对应 Vue2 的 created）
getList()

function getList () {
  const { pageSize, pageNum } = pageInfo.value
  const params = {
    current: pageNum,
    size: pageSize,
    signatureName: formData.value.signatureName,
    templateName: formData.value.templateName,
    startCreateTime: formData.value.dateArr ? formData.value.dateArr[0] + ' 00:00:00' : null,
    endCreateTime: formData.value.dateArr ? formData.value.dateArr[1] + ' 23:59:59' : null,
    platformName: formData.value.platformName
  }
  api.getLogReceivePage(params).then((res: any) => {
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
  .ReceiveLog {
    width: 100%;
    .active {
      color: #0bb290;
      font-weight: 700;
    }
    .activeFile {
      color: #ff5a5a;
      font-weight: 700;
    }

    :deep(.el-date-table td.selected span) {
      background-color:  #0bb290;
    }

    // 日期框颜色样式覆盖
    :deep(.el-range-editor.is-active), :deep(.el-range-editor.is-active:hover) {
      border-color: rgba(11,178,144,1);
    }
  }
</style>
