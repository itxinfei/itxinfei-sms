<template>
  <div class="sign-message">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns" />
    </div>
    <div class="list">
      <el-button type="primary" @click="addSign('add')">
        <el-icon class="icon-sign"><CirclePlus /></el-icon>
        添加签名
      </el-button>
      <el-button @click="deleteSignIds" :disabled="ids.length === 0" class="delete">
        <el-icon class="icon-sign"><Delete /></el-icon>
        批量删除
      </el-button>
    </div>
    <div class="data-list" v-if="cardLiStData.length > 0">
      <el-card class="box-card" v-for="(item, index) of cardLiStData" :key="index">
        <div class="card">
          <el-checkbox v-model="item.choseCheck" class="checkbox-style" @change="getSignIds(item, $event)"></el-checkbox>
          <div class="card-word">
            <span class="word-text">{{item.code}}</span>
            <span class="card-img edit" @click="addSign('edit', item)">
              <el-tooltip class="item" effect="dark" content="点击修改签名模板" placement="top">
                <img src="@/assets/messageService/edit.png" alt="" />
              </el-tooltip>
            </span>
            <span class="card-img juli" @click="deleteSign(item)">
              <el-tooltip class="item" effect="dark" content="点击删除当前签名模板" placement="top">
                <img src="@/assets/messageService/delete.png" alt="" />
              </el-tooltip>
            </span>
          </div>
          <div class="name-date">
            <p>
              <span class="name-label">签名名称：</span>
              <span class="name-label">{{ item.name }}</span>
            </p>
            <p>
              <span class="name-label">创建时间：</span>
              <span class="name-label">{{ item.createTime }}</span>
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
      <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange" :current-page="currentPage" :page-size="pageInfo.size" layout="total, prev, pager, next, jumper" :total="pageInfo.total">
      </el-pagination>
    </div>
    <!-- 新增和修改 -->
    <MessageListDialog :dialogShow="dialogShow" @closeDialog="closeDialog" :title="DiaTile" :diaFormData="signFormData" />
    <!-- 删除动作 -->
    <el-dialog v-model="centerDialogVisible" width="322px" center :show-close="false" top="22vh" class="dia-sign">
      <span class="diaLog-span">确认删除?</span>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="centerDialogVisible = false" class="btn-sty">取 消</el-button>
          <el-button type="primary" @click="deteleSignDialog" class="btn-sty">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, h } from 'vue'
import { ElButton, ElMessage } from 'element-plus'
import { CirclePlus, Delete } from '@element-plus/icons-vue'
import MessageListDialog from '@/components/messageService/MessageListDialog.vue'
import api from '@/api'

const formData = ref<any>({})
const currentPage = ref(0)
const checked = ref(false)
const dialogShow = ref(false)
const DiaTile = ref('添加签名')
const ids = ref<Array<number>>([])
const centerDialogVisible = ref(false)
const signFormData = ref<any>({})
const pageInfo = ref({
  current: 1,
  total: 0,
  size: 16
})
const cardLiStData = ref<any[]>([])

const formColumns = computed(() => {
  return [
    {
      label: '签名编号：',
      prop: 'code',
      placeholder: '请输入',
      el: 'input',
      labelWidth: '120px',
      labelPosition: 'left',
      span: 6
    },
    {
      label: '签名名称：',
      prop: 'name',
      placeholder: '请输入',
      el: 'input',
      labelWidth: '120px',
      span: 6
    },
    {
      span: 6,
      prop: 'btn',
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
    code: formData.value.code,
    name: formData.value.name
  }
  api.getSignaturePage(params).then((res: any) => {
    if (res && res.records) {
      cardLiStData.value = res.records.map((obj: any) => ({ choseCheck: false, ...obj }))
      pageInfo.value.total = Number(res.total)
      // this.resetFun()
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

function addSign (type: string, item?: any) {
  signFormData.value = {}
  DiaTile.value = type === 'add' ? '添加签名' : '修改签名'
  dialogShow.value = true
  signFormData.value = {
    ...(item || {})
  }
}

function deleteSignIds () {
  if (ids.value.length === 0) {
    ElMessage.error('请勾选要删除的签名')
  } else {
    centerDialogVisible.value = true
  }
}

function getSignIds (_item?: any, _event?: any) {
  ids.value = cardLiStData.value.filter((obj: any) => {
    return obj.choseCheck === true
  }).map((item: any) => (item.id))
}

function deleteSign (item: any) {
  ids.value = []
  centerDialogVisible.value = true
  ids.value.push(item.id)
}

function deteleSignDialog () {
  const params = [ ...ids.value ]
  api.deleteSignature(params).then((res: any) => {
    if (res && res.length <= 0) {
      centerDialogVisible.value = false
      ElMessage.success('删除成功')
      getList()
      ids.value = []
    } else {
      centerDialogVisible.value = false
      ElMessage.warning(`${res.join(',')}已使用，无法删除`)
      getList()
      ids.value = []
    }

  })
}

function closeDialog () {
  dialogShow.value = false
  getList()
}
</script>

<style lang="scss" scoped>
  .sign-message {
    width: 100%;
    height: 100%;
    position: relative;

    .list {
      display: flex;
      gap: var(--space-5);

      .icon-sign {
        margin-right: var(--space-2);
      }
    }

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
          height: 138px;
          background-color: var(--surface-card);
          border-radius: var(--radius-md);
          overflow: hidden;
          box-sizing: border-box;

          .checkbox-style {
            margin-top: var(--space-3);
            margin-left: var(--space-3);
          }

          .card-word {
            margin-left: var(--space-5);
            overflow: hidden;
            position: relative;

            .word-text {
              display: block;
              max-width: calc(100% - 96px);
              overflow: hidden;
              white-space: nowrap;
              text-overflow: ellipsis;
              font-size: var(--font-lg);
              font-family: var(--font-sans);
              font-weight: 700;
              text-align: left;
              color: var(--text-title);
              line-height: 25px;
            }

            .card-img {
              cursor: pointer;
              display: inline-block;
              text-align: right;

              img {
                width: 18px;
                height: 18px;
                vertical-align: middle;
              }
            }

            .edit {
              position: absolute;
              right: 40px;
            }

            .juli {
              position: absolute;
              right: 14px;
            }
          }

          .name-date {
            margin-left: var(--space-5);
            margin-top: var(--space-4);

            p {
              margin: 0;
              margin-top: var(--space-2);

              .name-label {
                font-size: var(--font-base);
                font-family: var(--font-sans);
                font-weight: 300;
                text-align: left;
                color: var(--text-body);
                line-height: 20px;
              }
            }
          }
        }
      }

      @media (max-width:1630px) {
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

      .card {
        width: 100%;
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

    // 批量删除：白底品牌边，用 Element Plus 按钮变量，不写 :deep()
    .delete.el-button {
      --el-button-bg-color: var(--surface-card);
      --el-button-text-color: var(--brand);
      --el-button-border-color: var(--line-strong);
      --el-button-hover-bg-color: var(--surface-card);
      --el-button-hover-text-color: var(--brand-hover);
      --el-button-hover-border-color: var(--brand);
    }

    .dia-sign {
      // 朴素按钮的 hover / focus：交给 Element Plus 按钮变量
      --el-button-hover-text-color: var(--brand);
      --el-button-hover-border-color: var(--brand);
      --el-button-active-text-color: var(--brand);
      --el-button-active-border-color: var(--brand);
    }
  }
</style>
