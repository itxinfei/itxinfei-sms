<template>
  <div class="SendOutLog">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns"></m-form>
    </div>
    <m-table :tableData="tableData" :columns="tableColumns" @pageChange="pageChange" :page="pageInfo" :stripe="false" layout="total, prev, pager, next, jumper">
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
    // rules: {
    //   required: true,
    //   trigger: 'blur',
    //   validator: (rule: any, value: any, callback: Function) => {
    //     if (!value) {
    //       callback(new Error('创建时间不能为空'))
    //     } else {
    //       // 判断时间是不是在一个月之内
    //       const time1 = new Date(formData.value.dateArr[0]).getTime()
    //       const time2 = new Date(formData.value.dateArr[1]).getTime()
    //       const time3 = time2 - time1
    //       const time4 = 1000 * 3600 * 24 * 30
    //       if (time3 > time4) {
    //         // TODO
    //         callback(new Error('时间查询跨度不能超过30天'))
    //       } else {
    //         callback()
    //       }
    //     }
    //   }
    // },
    // pickerOptions: {
    //   disabledDate(time: any) {
    //     return time.getTime() > Date.now() - 8.64e6
    //   }
    // }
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
    // ...formData,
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
  // TODO
  formData.value = {}
}

function pageChange (page: PageInfo) {
  pageInfo.value = page
  getList()
}
</script>

<style lang="scss" scoped>
  .SendOutLog {
    .active {
      color: #0bb290;
      font-weight: 700;
    }
    .activeFile {
      color: #ff5a5a;
      font-weight: 700;
    }
    :deep(.el-table--border), :deep(.el-table--group) {
      border: 1px solid #EBEEF5;
      border-radius: 10px;
    }

    :deep(.el-date-table td.selected span) {
      background-color:  #0bb290!important;
    }
    :deep(.el-date-table td.today span) {
      color: #409EFF;
    }

    // 日期框颜色样式覆盖
    :deep(.el-range-editor.is-active), :deep(.el-range-editor.is-active:hover) {
      border-color: rgba(11,178,144,1);
    }
  }
</style>
