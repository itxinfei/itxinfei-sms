<template>
  <div class="blacklistManage">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns"></m-form>
    </div>
    <div class="list">
      <el-button type="primary" style="margin-left: 0px;margin-right: 26px;" @click="importDialog" class="delete">
        <i class="iconfont icon-xiazai"></i>
        导入
      </el-button>
      <el-button @click="cancelNums" class="delete" style="padding: 10px 16px;" :disabled="ids.length === 0">
        <el-icon class="icon-sign"><Delete /></el-icon>
        取消拉黑
      </el-button>
    </div>
    <m-table :tableData="tableData" :columns="tableColumns" @pageChange="pageChange" :page="pageInfo" :stripe="true" @selection-change="selectChange" selection layout="total, prev, pager, next, jumper">
      <template #btn="{ row }">
        <el-tooltip class="item" effect="dark" content="点击取消拉黑" placement="top">
          <el-button @click="cancelBlackout(row)" type="text" class="btn-img">
            <img src="@/assets/systemManage/xingzhuang.png" alt="" />
          </el-button>
        </el-tooltip>
      </template>
    </m-table>
    <!-- 导入动作 -->
    <BlacklistManageDialog :dialogShow="dialogShow" title="导入黑名单" @closeDialog="closeDialog" />
    <!-- 取消拉黑动作 -->
    <el-dialog v-model="centerDialogVisible" width="322px" center :show-close="false" top="22vh" class="dia-black">
      <span class="diaLog-span" style="text-align:center;">确认取消拉黑?</span>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="centerDialogVisible = false" class="btn-sty">取 消</el-button>
          <el-button type="primary" @click="cancelDialog" style="padding: 10px 20px;">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, h } from 'vue'
import { ElButton, ElMessage } from 'element-plus'
import { Delete } from '@element-plus/icons-vue'
import { PageInfo } from '@/types/index'
import BlacklistManageDialog from '@/components/systemManage/BlacklistManageDialog.vue'
import api from '@/api'

const formData = ref<any>({})
const centerDialogVisible = ref(false)
const fileSuffixXls = ['xlsx', 'xls']
const ids = ref<Array<number>>([])
const tableData = ref<any[]>([])
const dialogShow = ref(false)
const wholeTitle = ref('')
const pageInfo = ref({
  pageSize: 15,
  pageNum: 1,
  total: 0
})

const formColumns = computed(() => {
  return [
    {
      label: '手机号：',
      prop: 'content',
      el: 'input',
      placeholder: '请输入',
      span: 6
    },
    {
      prop: 'btn',
      span: 6,
      labelWidth: '0',
      render: () => {
        return h('div', [
          h(ElButton, { type: 'primary', style: 'margin-left: 34px;margin-right: 17px;', onClick: getList }, '搜索'),
          h(ElButton, { onClick: resetFun }, '重置')
        ])
      }
    }
  ]
})

const tableColumns = [
  {
    label: '手机号',
    prop: 'content'
  },
  {
    label: '发送时间',
    prop: 'createTime'
  },
  {
    label: '备注',
    prop: 'remark'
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
  // TODO
  const { pageSize, pageNum } = pageInfo.value
  const params = {
    current: pageNum,
    size: pageSize,
    content: formData.value.content
  }
  api.getBlacklistPage(params).then((res: any) => {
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

function importExcel () {
  // TODO
}

function importDialog () {
  dialogShow.value = true
}

function cancelNums () {
  // TODO
  centerDialogVisible.value = true
}

function selectChange (arr: any) {
  ids.value = []
  // 处理ids展示批量删除
  ids.value = arr.map((item: any) => (item.id))
}

function pageChange (pageInfoData: PageInfo) {
  pageInfo.value = pageInfoData
  getList()
}

function cancelBlackout (item: any) {
  // TODO
  ids.value = []
  centerDialogVisible.value = true
  ids.value.push(item.id)
}

function cancelDialog () {
  // TODO
  const params = [
    ...ids.value
  ]
  api.deleteBlacklist(params).then((res: any) => {
    if (res === true || res !== null) {
      centerDialogVisible.value = false
      ElMessage.success('取消拉黑成功')
      ids.value = []
      getList()
    }
  })
}

function closeDialog () {
  dialogShow.value = false
  getList()
}
</script>

<style lang="scss" scoped>
  .blacklistManage {
    .list-block {
      margin-bottom: 20px;
      .icon-sign {
        margin-right: 6px;
        :deep(.el-button--small), :deep(.el-button--small.is-round) {
          padding: 8px 20px!important;
        }
      }
    }
    .list {
      margin-bottom: 10px;
    }
    .btn-img {
      img {
        width: 18px;
        height: 18px;
        margin-right: 10px;
      }
    }

    :deep(.el-dialog) {
      border-radius: 10px;
    }
    .diaLog-span {
      display: block;
      width: 100%;
      font-size: 20px;
      font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Semibold;
      font-weight: 600;
      text-align: center;
      color: #333333;
      line-height: 28px;
    }
    .dialog-footer {
      .btn-sty {
        margin-right: 30px;
        margin-bottom: 30px;
        padding: 10px 20px;
      }
    }

    :deep(.el-checkbox__input.is-checked .el-checkbox__inner), :deep(.el-checkbox__input.is-indeterminate .el-checkbox__inner) {
      background-color: rgba(11,178,144,1);
      border-color:rgba(11,178,144,1);
    }

    :deep(.el-checkbox__inner:hover) {
      border-color: rgba(11,178,144,1);
    }

    .dia-black {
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
    }
  }
</style>
