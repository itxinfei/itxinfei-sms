<template>
  <div class="SendingNum">
    <div class="search">
      <m-form :formData="formData" :columns="formDataColumns"></m-form>
    </div>
    <m-table :tableData="tableData" :columns="tableColumns" @pageChange="pageChange" :page="pageInfo" :stripe="true" layout="total, prev, pager, next, jumper">
      <template #count="{ row }">
        <span class="total-info">{{ row.count }}</span>
      </template>
      <template #success="{ row }">
        <span class="success">{{ row.success }}</span>
      </template>
      <template #fail="{ row }">
        <span class="file">{{ row.fail }}</span>
      </template>
      <template #btn="{ row }">
        <div class="btn-cell">
          <el-tooltip class="item" effect="dark" content="点击查看失败详情" placement="top">
            <el-button @click="goDetail(row)" type="text" class="btn-img" v-show="row.fail !== 0">
              <img src="@/assets/marketSMS/xiangqing.png" alt="" />
            </el-button>
          </el-tooltip>
        </div>
      </template>
    </m-table>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, h } from 'vue'
import { useRouter } from 'vue-router'
import { ElButton } from 'element-plus'
import { PageInfo } from '@/types/index'
import { monthOneDay, formatTodayDate } from '@/utils/formValidate'
import api from '@/api'

const router = useRouter()

const formData = ref<any>({
  dateArr: [ monthOneDay(), formatTodayDate() ]
})
const pageInfo = ref({
  pageSize: 15,
  pageNum: 1,
  total: 0
})
const tableData = ref<any[]>([])

const formDataColumns = computed(() => {
  return [
    {
      label: '发送时间：',
      prop: 'dateArr',
      'value-format': 'YYYY-MM-DD',
      format: 'YYYY-MM-DD',
      el: 'date-picker',
      type: 'daterange',
      span: 6,
    },
    {
      prop: 'btn',
      span: 6,
      render: () => {
        // m-form 的 render 结果由子组件渲染，容器类需父组件用 :deep() 才能命中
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
    prop: 'date'
  },
  {
    label: '发送总数（条）',
    prop: 'count'
  },
  {
    label: '发送成功（条）',
    prop: 'success'
  },
  {
    label: '发送失败（条）',
    prop: 'fail'
  },
  {
    label: '发送成功率',
    prop: 'successRate'
  },
  {
    label: '操作',
    prop: 'btn'
  }
]

onMounted(() => {
  getList()
})

function getList () {
  const { pageSize, pageNum } = pageInfo.value
  const params = {
    current: pageNum,
    size: pageSize,
    startCreateTime: formData.value.dateArr ? formData.value.dateArr[0] + ' 00:00:00' : null,
    endCreateTime: formData.value.dateArr ? formData.value.dateArr[1] + ' 23:59:59' : null
  }
  api.getStatisticsCountPage(params).then((res: any) => {
    if (res && res.records) {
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

function goDetail (item: any) {
  router.push({ path: '/businessStatist/SendRecord', query: { sendRecordParams: item.date, name: '发送量' } })
}
</script>

<style lang="scss" scoped>
  .SendingNum {
    .total-info {
      color: var(--text-title);
      font-weight: 700;
    }
    .success {
      color: var(--brand);
      font-weight: 700;
    }
    .file {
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

    .btn-cell {
      display: flex;
      align-items: center;
      height: 40px;
    }

    .btn-img {
      img {
        width: 18px;
        height: 18px;
      }
    }
  }
</style>
