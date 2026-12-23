<template>
  <div class="TemplateManage">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns"></m-form>
    </div>
    <div class="list">
      <el-button type="primary" style="margin-left: 0px;margin-right: 26px;" @click="addTemplate('add')">
        <el-icon class="icon-sign"><CirclePlus /></el-icon>
        添加模板
      </el-button>
      <el-button :disabled="ids.length === 0" @click="deleteTemIds" class="delete">
        <el-icon class="icon-sign"><Delete /></el-icon>
        批量删除
      </el-button>
    </div>
    <div class="data-list" v-if="cardLiStData.length > 0">
      <el-card class="box-card" v-for="(item, index) of cardLiStData" :key="index">
        <div class="card">
          <el-checkbox v-model="item.choseCheck" class="checkbox-style" @change="getTemplateIds(item, $event)"></el-checkbox>
          <div class="card-word">
            <span class="word-text">{{item.code}}</span>
            <span class="card-img edit" @click="addTemplate('edit', item)">
              <el-tooltip class="item" effect="dark" content="点击修改签名模板" placement="top">
                <img src="@/assets/messageService/edit.png" alt="" />
              </el-tooltip>
            </span>
            <span class="card-img juli" @click="deleteTemplate(item)">
              <el-tooltip class="item" effect="dark" content="点击删除当前签名模板" placement="top">
                <img src="@/assets/messageService/delete.png" alt="" />
              </el-tooltip>
            </span>
          </div>
          <div class="name-date">
            <p>
              <span class="name-label">模板类型：</span>
              <span class="name-label">{{ signNameType(item.type) }}</span>
            </p>
            <p>
              <span class="name-label">模板名称：</span>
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
    <!-- 修改弹框模块 -->
    <TemplateDialog :dialogShow="dialogShow" @closeDialog="closeDialog" :title="TemTitle" :diaFormData="templateFormData" />
    <!-- 删除动作 -->
    <el-dialog v-model="centerDialogVisible" width="322px" center :show-close="false" top="22vh" class="dia-tem">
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
import TemplateDialog from '@/components/messageService/TemplateDialog.vue'
import api from '@/api'

const formData = ref<any>({})
const ids = ref<Array<number>>([])
const currentPage = ref(0)
const templateFormData = ref<any>({})
const dialogShow = ref(false)
const TemTitle = ref('添加模板')
const centerDialogVisible = ref(false)
const cardLiStData = ref<any[]>([])
const pageInfo = ref({
  current: 1,
  size: 16,
  total: 0
})

const formColumns = computed(() => {
  return [
    {
      label: '模板编号:',
      prop: 'code',
      placeholder: '请输入',
      el: 'input',
      span: 6
    },
    {
      label: '模板名称:',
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

function signNameType (type: number) {
  switch (type) {
    case 1: return '验证码'
    case 2: return '通知'
    case 3: return '推广'
  }
}

function getList () {
  const { current, size } = pageInfo.value
  const params = {
    current,
    size,
    code: formData.value.code,
    name: formData.value.name
  }
  api.getTemplate(params).then((res: any) => {
    if (res && res.records) {
      // TODO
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

function getTemplateIds (item: any, _event?: any) {
  ids.value = cardLiStData.value.filter((obj: any) => {
    return obj.choseCheck === true
  }).map((item: any) => (item.id))
}

function addTemplate (type: string, item?: any) {
  templateFormData.value = {}
  TemTitle.value = type === 'add' ? '添加模板' : '修改模板'
  dialogShow.value = true
  templateFormData.value = {
    ...(item || {})
    // type: 1
  }
}

function deleteTemIds () {
  if (ids.value.length === 0) {
    ElMessage.error('请勾选要删除的模板')
  } else {
    centerDialogVisible.value = true
  }
}

function deleteTemplate (item: any) {
  ids.value = []
  centerDialogVisible.value = true
  ids.value.push(item.id)
}

function closeDialog () {
  dialogShow.value = false
  getList()
}

function deteleSignDialog () {
  // TODO
  const params = [ ...ids.value ]
  api.deleteTemplate(params).then((res: any) => {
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
</script>

<style lang="scss" scoped>
  .TemplateManage {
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
      // width: 100%;
      // height: 100%;
      // margin-top: 20px;
      margin-top: 6px;
      display: flex;
      flex-direction: row;
      flex-wrap: wrap;
      justify-content: space-between;
      .box-card {
        width: 24.3%;
        margin-top: 14px;
        border-radius: 10px;
        // min-width: 400px;
        .card {
          width: 100%;
          // margin-top: 20px;
          height: 160px;
          background-color: #fff;
          border-radius: 10px;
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
            // text-align: center;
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
              // margin-left: 15px;
              position: absolute;
              right: 14px;
            }
          }
          .name-date {
            // margin-left: 70px;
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
    }
    .data-list:after{
      content: '';
      width: 24.3%;
    }
    // no-data
    .no-data {
      // margin-top: 100px;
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
      // position: absolute;
      margin-top: 40px;
      margin-bottom: 50px;
      text-align: right;
      // bottom: -60px;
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
      background-color: #0ABBF9;
      border-color: #0ABBF9;
    }
    .el-button-primary:focus {
      background-color: #0ABBF9;
      border-color: #0ABBF9;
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



    .dia-tem {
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
