<template>
  <div class="SendRecord">
    <div class="search">
      <m-form ref="mformRef" :formData="formData" :columns="formColumns"></m-form>
    </div>
    <m-table :tableData="tableData" :columns="tableColumns" @pageChange="pageChange" :page="pageInfo" :stripe="true" layout="total, prev, pager, next, jumper">
      <template #name="{ row }">
        <div class="name-color" style="height: 40px;line-height: 40px;">
          <span class="name-color-success" v-if="row.status === 1">发送成功</span>
          <span class="name-color" v-else>发送失败</span>
        </div>
      </template>
    </m-table>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, nextTick, h, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElButton } from 'element-plus'
import { PageInfo } from '@/types/index'
import { formatTodayDate } from '@/utils/formValidate'
import api from '@/api'

const route = useRoute()

interface ArrValue {
  [index: number]: string
}

const mformRef = ref<any>(null)

const formData = ref<any>({
  arrDate: route.query.sendRecordParams ? route.query.sendRecordParams : formatTodayDate(),
  status: route.query.sendRecordParams ? 0 : ''
})

const pageInfo = ref({
  pageSize: 15,
  pageNum: 1,
  total: 0
})

const tableData = ref<any[]>([])

const formColumns = computed(() => {
  return [
    {
      label: '发送时间：',
      prop: 'arrDate',
      el: 'date-picker',
      type: 'date',
      placeholder: '请输入',
      span: 7,
      'value-format': 'YYYY-MM-DD',
      pickerOptions: {
        disabledDate(time: any) {
          return time.getTime() >= Date.now()
        }
      },
      rules: {
        required: true,
        trigger: 'blur',
        message: '发送时间不能为空'
      }
    },
    {
      label: '手机号：',
      prop: 'mobile',
      span: 7,
      el: 'input',
      labelWidth: '120px',
      placeholder: '请输入'
    },
    {
      label: '发送状态：',
      prop: 'status',
      el: 'mSelect',
      labelWidth: '120px',
      dataList: [
        {
          label: '失败',
          value: 0
        },
        {
          label: '成功',
          value: 1
        }
      ],
      span: 7,
      placeholder: '请选择'
    },
    {
      label: '签名名称：',
      prop: 'signatureName',
      span: 7,
      el: 'input',
      placeholder: '请输入'
    },
    {
      label: '模板类型：',
      prop: 'templateType',
      labelWidth: '120px',
      span: 7,
      el: 'mSelect',
      dataList: [
        {
          label: '验证码',
          value: 1
        },
        {
          label: '通知',
          value: 2
        },
        {
          label: '推广',
          value: 3
        }
      ],
      placeholder: '请输入'
    },
    {
      label: '发信方：',
      prop: 'platformName',
      labelWidth: '120px',
      span: 7,
      el: 'input',
      placeholder: '请输入'
    },
    {
      prop: 'btn',
      span: 7,
      labelWidth: '0',
      render: () => {
        return h('div', [
          h(ElButton, { type: 'primary', style: 'margin-left: 0px;margin-right: 17px;', onClick: getList }, '搜索'),
          h(ElButton, { onClick: resetFun }, '重置')
        ])
      }
    }
  ]
})

// 原 @Watch('$route.query.sendRecordParams', { immediate: true }) 被注释，保持不监听
// getListRightNow () {
//   getList(route.query.sendRecordParams)
// }

const tableColumns = [
  {
    label: '手机号',
    prop: 'mobile'
  },
  {
    label: '发送时间',
    prop: 'createTime'
  },
  {
    label: '签名名称',
    prop: 'signatureName'
  },
  {
    label: '模板类型',
    prop: 'templateType',
    format (obj: any) {
      switch (obj.templateType) {
        case '1': return '验证码'
        case '2': return '通知'
        case '3': return '推广'
      }
    }
  },
  {
    label: '发送状态',
    prop: 'name'
  },
  {
    label: '失败原因',
    prop: 'remark',
    'show-overflow-tooltip': true,
    width: 260
  }
]

onMounted(() => {
  nextTick(() => {
    getList()
  })
})

function getList () {
  mformRef.value?.validate().then((value: boolean) => {
    if (value) {
      const { pageSize, pageNum } = pageInfo.value
      let params = {
        current: pageNum,
        size: pageSize,
        arrDate: formData.value.arrDate,
        mobile: formData.value.mobile,
        status: formData.value.status,
        signatureName: formData.value.signatureName,
        templateType: formData.value.templateType,
        platformName: formData.value.platformName,
      } as any
      if (!route.query) {
        params = {
          ...params
        }
        // 不带时间
      } else if (route.query.name === '营销') {
        params = {
          ...params,
          marketingId: route.query.sendRecordParams,
          status: 0
        }
        // 带时间
      } else {
        params = {
          ...params,
          date: route.query.sendRecordParams
          // status
        }
      }
      api.getLogSendLogPage(params).then((res: any) => {
        if (res && res.records) {
          tableData.value = [
            ...res.records
          ]
          pageInfo.value.total = Number(res.total)
        }
      })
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
</script>

<style lang="scss" scoped>
  .SendRecord {
    .name-color {
      color: rgba(255,90,90,1);
      font-weight: 700;
    }

    .name-color-success {
      color: rgba(11,178,144,1);
      font-weight: 700;
    }
    :deep(.el-range-editor.is-active), :deep(.el-range-editor.is-active:hover) {
      border-color: rgba(11,178,144,1);
    }

    :deep(.el-select .el-input.is-focus .el-input__inner) {
      border-color: rgba(11,178,144,1);
    }
    :deep(.el-input.is-active .el-input__inner), :deep(.el-input__inner:focus) {
      border-color: rgba(11,178,144,1);
    }

  }
</style>
