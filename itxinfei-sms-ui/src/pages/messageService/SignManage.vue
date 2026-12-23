<template>
  <div class="sign-message">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns" />
    </div>
    <div class="list">
      <el-button type="primary" @click="addSign('add')" style="margin-right: 26px;">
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
      <span class="diaLog-span" style="text-align:center;">确认删除?</span>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="centerDialogVisible = false" class="btn-sty">取 消</el-button>
          <el-button type="primary" @click="deteleSignDialog" style="padding: 10px 20px;">确 定</el-button>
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
        return h('div', [
          h(ElButton, { type: 'primary', style: 'margin-left: 34px;margin-right: 17px;', onClick: getList }, '搜索'),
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
      .icon-sign {
        margin-right: 6px;
        :deep(.el-button--small), :deep(.el-button--small.is-round) {
          padding: 8px 20px!important;
        }
      }
    }
    .data-list {
      margin-top: 6px;
      display: flex;
      flex-direction: row;
      flex-wrap: wrap;
      justify-content: space-between;
      .box-card {
        width: 24.3%;
        margin-top: 14px;
        border-radius: 10px;
        .card {
          width: 100%;
          height: 138px;
          background-color: #fff;
          border-radius: 10px;
          overflow: hidden;
          box-sizing: border-box;
          .checkbox-style {
            margin-top: 10px;
            margin-left: 10px;
            :deep(.el-checkbox__input.is-checked .el-checkbox__inner), :deep(.el-checkbox__input.is-indeterminate .el-checkbox__inner) {
              background-color: #0bb290;
              border-color: #0bb290;
            }
          }
          .card-word {
            margin-left: 20px;
            overflow: hidden;
            position: relative;
            .word-text {
              font-size: 18px;
              font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Medium;
              font-weight: 700;
              text-align: left;
              color: #20232a;
              line-height: 25px;
              margin-right: 80px;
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
            margin-left: 20px;
            margin-top: 18px;
            p {
              margin: 0;
              margin-top: 6px;
              .name-label {
                font-size: 14px;
                font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Light;
                font-weight: 300;
                text-align: left;
                color: #777777;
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
          padding: 10px;
          min-width: 150px;
        }
      }
      @media (max-width:1366px) {
        .box-card {
          float: left;
          width: 32.6%;
          box-sizing: border-box;
          padding: 10px;
          min-width: 150px;
        }
      }
      @media (max-width:1200px) {
        .box-card {
          float: left;
          width: 32.6%;
          box-sizing: border-box;
          padding: 10px;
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
          border: 1px dashed #ccc;
        }
        p {
          margin: 0;
          margin-top: 32px;
          font-size: 16px;
          font-family: SourceHanSansCN, SourceHanSansCN-Normal;
          font-weight: Normal;
          text-align: center;
          color: #20232a;
          line-height: 24px;
        }
      }
    }
    .paging {
      margin-top: 40px;
      margin-bottom: 50px;
      text-align: right;
      right: 20px;
    }

    // js内部面板样式
    .dia-htitle {
      width: 100px;
      height: 28px;
      font-size: 20px;
      font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Semibold;
      font-weight: 600;
      text-align: left;
      color: #333333;
      line-height: 28px;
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
        margin-right: 20px;
        margin-bottom: 30px;
        padding: 10px 20px;
      }
    }

    // 按钮样式修改
    .el-button-primary {
      color: rgba(11,178,144,1);
      background-color: #8B83D2;
      border-color: #8B83D2;
    }
    .el-button-primary:hover {
      background-color: rgba(11,178,144,1);
      border-color: rgba(11,178,144,1);
    }
    .el-button-primary:focus {
      background-color: rgba(11,178,144,1);
      border-color: rgba(11,178,144,1);
    }
    .delete {
      :deep(.el-button) {
        background: #FFF;
        border: 1px solid #DCDFE6;
        color: rgba(11,178,144,1);
      }
    }

    :deep(.el-checkbox__inner:hover) {
      border-color: rgba(11,178,144,1);
    }




    .dia-sign {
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


    :deep(.el-card__body) {
      padding: 0px;
    }



  }
</style>
