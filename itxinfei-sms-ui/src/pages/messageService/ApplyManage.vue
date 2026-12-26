<template>
  <div class="ApplyManage">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns" />
    </div>
    <div>
      <el-button type="primary" @click="addApply('add')">
        <el-icon class="icon-sign"><CirclePlus /></el-icon>
        添加应用
      </el-button>
    </div>
    <div class="data-list" v-if="cardLiStData.length > 0">
      <el-card class="box-card" v-for="(item, index) of cardLiStData" :key="index"> <!--  :class="{ 'active': item.isActive === 1 }" -->
        <div class="card">
          <div class="card-title">
            <span>{{ item.name }}</span>
            <el-tooltip class="item" effect="dark" content="点击切换通道状态" placement="top">
              <!-- :disabled="item.needAuth === 1" -->
              <el-switch class="switch-status" v-model="item.isActive" @change="getSwitchValue(item)"></el-switch>
            </el-tooltip>
            <el-tooltip class="item" effect="dark" content="点击修改应用" placement="top">
              <img class="img-edit" src="@/assets/messageService/edit.png" alt="" @click="addApply('edit', item)" />
            </el-tooltip>
            <el-tooltip class="item" effect="dark" content="点击删除当前签名模板" placement="top">
              <img class="img-del" src="@/assets/messageService/delete.png" alt="" @click="deleteApply(item)" />
            </el-tooltip>
          </div>
          <div class="card-content">
            <p>
              <span class="name-label">IP：</span>
              <span class="name-label-span">{{ item.ipAddr }}</span>
            </p>
            <p>
              <span class="name-label">认证Key： </span>
              <span class="name-label-span">{{ item.accessKeyId }}</span>
            </p>
            <p>
              <span class="name-label">认证秘钥：  </span>
              <span class="name-label-span">{{ item.accessKeySecret }}</span>
            </p>
            <p>
              <span class="name-label">创建时间：  </span>
              <span class="name-date">{{ item.createTime }}</span>
            </p>
          </div>
        </div>
      </el-card>
      <div class="pick"></div>
    </div>
    <!-- TODO 暂无数据处理-->
    <div v-else class="no-data">
      <div>
        <img src="@/assets/messageService/no-data.png" alt="" />
        <p>这里什么都没有哦～</p>
      </div>
    </div>
    <div class="paging" v-if="pageInfo.total > 16">
      <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange" :current-page="pageInfo.current" :page-size="pageInfo.size" layout="total, prev, pager, next, jumper" :total="pageInfo.total">
      </el-pagination>
    </div>
    <!-- 弹框部分 -->
    <ApplyDialog :title="applyTitle" :dialogShow="dialogShow" @closeDialog="closeDialog" :dialogData="sendApplyDiaData" />
    <!-- 删除动作 -->
    <el-dialog v-model="centerDialogVisible" width="322px" center :show-close="false" top="22vh" class="dia-apply">
      <span class="diaLog-span">确认删除?</span>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="centerDialogVisible = false" class="btn-sty">取 消</el-button>
          <el-button type="primary" @click="deteleApplyDialog" class="btn-sty">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, h } from 'vue'
import { ElButton, ElMessage } from 'element-plus'
import { CirclePlus } from '@element-plus/icons-vue'
import ApplyDialog from '@/components/messageService/ApplyDialog.vue'
import api from '@/api'

const formData = ref<any>({})
const applyTitle = ref('添加应用')
const dialogShow = ref(false)
const sendApplyDiaData = ref<any>({})
const centerDialogVisible = ref(false)
const ids = ref<any[]>([])
// private cardLiStData = []
const pageInfo = ref({
  current: 1,
  size: 16,
  total: 0
})
const cardLiStData = ref<any[]>([])

const formColumns = computed(() => {
  return [
    {
      label: '模板名称：',
      prop: 'name',
      span: 6,
      el: 'input',
      placeholder: '请输入'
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

onMounted(() => {
  getList()
})

function getList () {
  const { current, size } = pageInfo.value
  const params = {
    current,
    size,
    name: formData.value.name
  }
  api.getPlatformPage(params).then((res: any) => {
    if (res && res !== null) {
      cardLiStData.value = res.records.map((obj: any) => ({ choseCheck: false, ...obj, isActive: obj.isActive === 0 ? false : true }))
      pageInfo.value.total = Number(res.total)
    }
  })
}

function getSwitchValue (item: any) {
  const { id, isActive } = item
  const params = {
    id,
    isActive: isActive === true ? 1 : 0
  }
  api.editPlatform(params).then((res: any) => {
    if (res === true || res !== null) {
      const title = isActive === false ? '关闭应用成功' : '开启应用成功'
      ElMessage.success(title)
      getList()
    }
  })
}

function resetFun () {
  formData.value = {}
}

function handleSizeChange (val: any) {
  pageInfo.value.size = val
}

function handleCurrentChange (val: any) {
  pageInfo.value.current = val
  getList()
}

function addApply (type: string, item?: any) {
  applyTitle.value = type === 'add' ? '添加应用' : '修改应用'
  dialogShow.value = true
  let newItem = {}
  if (type === 'edit') {
    newItem = {
      ...item,
      isActive: item.isActive === true ? 1 : 0
    }
  }
  sendApplyDiaData.value = {
    ...(newItem || {})
  }
}

function deleteApply (item: any) {
  ids.value = []
  centerDialogVisible.value = true
  ids.value.push(item.id)
}

function closeDialog () {
  dialogShow.value = false
  getList()
}

function deteleApplyDialog () {
  // TODO
  const params = [
    ...ids.value
  ]
  api.deletePlatform(params).then((res: any) => {
    if (res === true || res !== null) {
      ElMessage.success('删除成功')
      centerDialogVisible.value = false
      getList()
    }
  })
}
</script>

<style lang="scss" scoped>
  .ApplyManage {
    width: 100%;
    height: 100%;
    position: relative;

    :deep(.search-actions) {
      display: flex;
      gap: var(--space-4);
    }

    .data-list {
      margin-top: var(--space-2);
      display: flex;
      flex-direction: row;
      flex-wrap: wrap;
      justify-content: space-between;

      .box-card {
        width: 24.3%;
        margin-top: var(--space-4);
        border-radius: var(--radius-md);
        // 卡片内边距由 Element Plus 变量控制，不写 :deep()
        --el-card-padding: 0;

        .card {
          width: 100%;
          height: 172px;
          background-color: var(--surface-card);
          border-radius: var(--radius-md);

          .card-title {
            position: relative;
            width: 100%;
            height: 40px;
            line-height: 40px;
            margin-top: var(--space-3);

            span {
              margin-left: var(--space-5);
              font-size: var(--font-lg);
              font-family: var(--font-sans);
              font-weight: 700;
              text-align: left;
              color: var(--text-title);
              line-height: 25px;
            }

            .switch-status {
              margin-left: var(--space-4);
            }

            .img-edit {
              cursor: pointer;
              position: absolute;
              right: 12%;
              top: 50%;
              transform: translateY(-50%);
              width: 19px;
              height: 19px;
              display: inline-block;
              vertical-align: middle;
            }

            .img-del {
              cursor: pointer;
              position: absolute;
              right: 4%;
              top: 50%;
              transform: translateY(-50%);
              width: 19px;
              height: 19px;
              display: inline-block;
              vertical-align: middle;
            }
          }

          .card-content {
            width: 100%;
            margin-left: var(--space-5);
            margin-top: var(--space-3);

            p {
              margin: 0;
              margin-top: var(--space-2);

              .name-label {
                display: inline-block;
                width: 80px;
                font-size: var(--font-base);
                font-family: var(--font-sans);
                font-weight: 300;
                text-align: left;
                color: var(--text-body);
                line-height: 20px;
              }

              .name-label-span {
                font-size: var(--font-base);
                font-family: var(--font-sans);
                font-weight: 300;
                text-align: left;
                color: var(--text-title);
                line-height: 20px;
              }

              .name-date {
                font-size: var(--font-base);
                font-family: var(--font-sans);
                font-weight: 300;
                text-align: left;
                color: var(--text-caption);
                line-height: 20px;
              }
            }
          }
        }
      }

      @media (max-width:1720px) {
        .box-card {
          float: left;
          width: 32.6%;
          box-sizing: border-box;
          padding: var(--space-3);
          min-width: 150px;
        }
      }
      @media (max-width:1366px) {
        .box-card {
          float: left;
          width: 32.6%;
          box-sizing: border-box;
          padding: var(--space-3);
          min-width: 150px;
        }
      }
      @media (max-width:1200px) {
        .box-card {
          float: left;
          width: 32.6%;
          box-sizing: border-box;
          padding: var(--space-3);
          min-width: 150px;
        }
      }

      .pick {
        width: 24.3%;
        overflow: hidden;
      }
    }

    .data-list:after{
      content: '';
      width: 24.3%;
    }

    // no-data
    .no-data {
      width: 100%;
      height: 100%;
      display: flex;
      justify-content: center;
      align-items: center;

      div {
        img {
          display: block;
          width: 200px;
          height: 168px;
          border: 1px dashed var(--line-strong);
        }

        p {
          margin: 0;
          margin-top: var(--space-6);
          font-size: var(--font-lg);
          font-family: var(--font-sans);
          font-weight: 400;
          text-align: center;
          color: var(--text-title);
          line-height: 24px;
        }
      }
    }

    .paging {
      margin-top: var(--space-6);
      margin-bottom: var(--space-6);
      text-align: right;
      right: 20px;
    }

    :deep(.el-dialog) {
      border-radius: var(--radius-sm);
    }

    .dia-apply {
      // 朴素按钮的 hover / focus：交给 Element Plus 按钮变量
      --el-button-hover-text-color: var(--brand);
      --el-button-hover-border-color: var(--brand);
      --el-button-active-text-color: var(--brand);
      --el-button-active-border-color: var(--brand);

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

      .dialog-footer {
        .btn-sty {
          margin-right: var(--space-5);
          margin-bottom: var(--space-6);
          padding: var(--space-3) var(--space-5);
        }
      }
    }
  }
</style>
