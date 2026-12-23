<template>
  <div class="passageway-manage">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns" />
    </div>
    <div class="">
      <el-button type="primary" @click="addPassageWay('add')" style="margin-left:0px;">
        <el-icon class="icon-sign"><CirclePlus /></el-icon>
        添加通道
      </el-button>
    </div>
    <div class="data-list" v-if="cardLiStData.length > 0">
      <!-- 数据可拖动部分 -->
      <draggable v-model="cardLiStData" style="width: 100%; cursor: move;" class="draggable-list" filter=".undraggable" :move="checkMove" @end="getNewCardList">
        <el-card class="box-card" v-for="(item, index) of cardLiStData" :key="index" :class="[ item.canEdit ? 'draggable' : 'undraggable', item.isEnable === 0 ? 'active' : '' ]">
          <div class="card">
            <div class="card-title">
              <span>{{ item.name }}</span>
              <el-tooltip class="item" effect="dark" content="点击切换通道状态" placement="top"> <!-- isActive isEnable -->
                <el-switch style="margin-left:15px;width: 32px;height:16px;" v-model="item.isActive" :disabled="item.isActive === 0" @change="getSwitchValue(item)"></el-switch>
              </el-tooltip>
              <el-tooltip class="item" effect="dark" content="点击修改通道" placement="top">
                <img class="img-edit" src="@/assets/messageService/edit.png" alt="" @click="addPassageWay('edit', item)" />
              </el-tooltip>
              <el-tooltip class="item" effect="dark" content="点击设置" placement="top">
                <img class="img-shezhi" src="@/assets/messageService/shezhi.png" alt="" @click="goChannel(item)" />
              </el-tooltip>
              <el-tooltip class="item" effect="dark" content="点击删除当前通道" placement="top">
                <img class="img-delete" src="@/assets/messageService/delete.png" alt="" @click="deletePassWay(item)" />
              </el-tooltip>
            </div>
            <div class="card-content">
              <p>
                <span class="name-label">域名：</span>
                <span class="name-label-span">{{ item.domain }}</span>
              </p>
              <p>
                <span class="name-label">秘钥ID： </span>
                <span class="name-label-span">{{ item.accessKeyId }}</span>
              </p>
              <p>
                <span class="name-label">秘钥值：  </span>
                <span class="name-label-span">{{ item.accessKeySecret }}</span>
              </p>
              <p>
                <span class="name-label">创建时间：  </span>
                <span class="name-date">{{ item.createTime }}</span>
              </p>
            </div>
            <!-- 新增图片放置 -->
            <div class="level-img">
              <img class="image-card" v-if="index === 0" src="@/assets/messageService/huangguan.png" alt="" />
              <img class="image-card" v-if="index !== 0 && item.isActive === 0" src="@/assets/messageService/zuanshi1.png" alt="" />
              <img class="image-card" v-if="index !== 0 && item.isActive !== 0" src="@/assets/messageService/zuanshi2.png" alt="" />
              <span class="img-word" :class="{ 'first-word': index === 0 }">Lv{{ index + 1 }}</span>
            </div>
          </div>
        </el-card>
        <div class="pick"></div>
      </draggable>
      <!-- 拼接不能拖动的数据 -->
    </div>
    <!-- TODO 暂无数据处理-->
    <div v-else class="no-data">
      <div>
        <img src="@/assets/messageService/no-data.png" alt="" />
        <p>这里什么都没有哦～</p>
      </div>
    </div>
    <!-- 弹框部分 -->
    <PassageWayDialog :dialogShow="dialogShow" :title="passTitle" @closeDialog="closeDialog" :diaFormData="sendPassDialogData" />
    <!-- 删除动作 -->
    <el-dialog v-model="centerDialogVisible" width="322px" center :show-close="false" top="22vh" class="dia-pass">
      <span class="diaLog-span" style="text-align:center;">确认删除?</span>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="centerDialogVisible = false" class="btn-sty">取 消</el-button>
          <el-button type="primary" @click="detelePassDialog" style="padding: 10px 20px;">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, h } from 'vue'
import { useRouter } from 'vue-router'
import { ElButton, ElMessage } from 'element-plus'
import { CirclePlus } from '@element-plus/icons-vue'
import PassageWayDialog from '@/components/messageService/PassageWayDialog.vue'
// vuedraggable 已升到 v4（Vue3 版），用法与 v2 基本一致
import draggable from 'vuedraggable'
import api from '@/api'
// 图片资源：Vite 原生支持别名 import，替代原 require('@/assets/...')
import aliImg from '@/assets/messageService/ali.png'
import lexinImg from '@/assets/messageService/lexin.png'
import mengwangImg from '@/assets/messageService/mengwang.png'

interface Item {
  id: string
}

const router = useRouter()

const formData = ref<any>({})
const passTitle = ref('添加通道')
const sendPassDialogData = ref<any>({})
const dialogShow = ref(false)
const currentPage = ref(0)
const value = ref(false)
const centerDialogVisible = ref(false)
const ids = ref<any[]>([])
const cardLiStData = ref<any[]>([])
const myList = ref<any[]>([])
const leftOverList = ref<any[]>([])

const formColumns = computed(() => {
  return [
    {
      label: '通道名称：',
      prop: 'name',
      placeholder: '请输入',
      el: 'input',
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

function getImgType (name: any) {
  switch (name) {
    case 0:
      return aliImg
    case 1:
      return lexinImg
    case 2:
      return mengwangImg
    default:
      return ''
  }
}

onMounted(() => {
  getList()
})

function checkMove () {
  // TODO
}

// 触发传递后台数据
function getNewCardList () {
  let idsList = []
  idsList = cardLiStData.value.map((obj: any) => (obj.id))
  api.postConfigLevel([ ...idsList ]).then((res: any) => {
    if (res === true || res !== null) {
      getList()
    }
  })
}

function getList () {
  // const { current, size } = this.pageInfo
  const params = {
    name: formData.value.name
  }
  api.getConfigPage(params).then((res: any) => {
    if (res && res.records) {
      cardLiStData.value = res.records.map((obj: any) => ({ choseCheck: false, ...obj, isActive: obj.isActive === 0 ? false : true, canEdit: obj.isEnable === 1 ? true : false }))
    }
  })
}

function getSwitchValue (item: any) {
  const { id, isActive } = item
  const params = {
    id,
    isActive: isActive === true ? 1 : 0
  }
  api.editConfig(params).then((res: any) => {
    if (res === true || res !== null) {
      const title = isActive === false ? '关闭通道成功' : '开启通道成功'
      ElMessage.success(title)
      getList()
    }
  })
}

function resetFun () {
  formData.value = {}
}

function goChannel (item: any) {
  router.push({ path: '/messageService/ChannelDeploy', query: { id: item.id } })
}

function deletePassWay (item: any) {
  // TODO
  ids.value = []
  centerDialogVisible.value = true
  ids.value.push(item.id)
}

function detelePassDialog () {
  // TODO
  const params = [
    ...ids.value
  ]
  api.deleteConfig(params).then((res: any) => {
    if (res === true || res !== null) {
      centerDialogVisible.value = false
      ElMessage.success('删除成功')
      getList()
      ids.value = []
    }
  })
}

// 添加通道或修改通道
function addPassageWay (type: string, item?: any) {
  passTitle.value = type === 'add' ? '添加通道' : '修改通道'
  dialogShow.value = true
  let newItem = {}
  if (type === 'edit') {
    newItem = {
      ...item,
      isActive: item.isActive === true ? 1 : 0
    }
  }
  sendPassDialogData.value = {
    ...(newItem || {})
  }
}

function closeDialog () {
  dialogShow.value = false
  getList()
}
</script>

<style lang="scss" scoped>
  .passageway-manage {
    width: 100%;
    height: 100%;
    // position: relative;
    .data-list {
      // width: 100%;
      // height: 100%;
      // margin-top: 20px;
      // margin-top: 6px;
      margin-bottom: 50px;
      display: flex;
      flex-direction: row;
      flex-wrap: wrap;
      justify-content: space-between;
      .draggable-list {
        margin-top: 6px;
        display: flex;
        flex-direction: row;
        flex-wrap: wrap;
        justify-content: space-between;
      }
      .box-card {
        width: 24.3%;
        // width: 414px;
        margin-top: 14px;
        border-radius: 10px;
        // 新增逻辑
        position: relative;
        .card {
          width: 100%;
          // margin-top: 20px;
          height: 172px;
          background-color: #fff;
          border-radius: 10px;
          .card-title {
            position: relative;
            width: 100%;
            height: 40px;
            line-height: 40px;
            margin-top: 10px;
            span {
              // margin-left: 20px;
              font-size: 18px;
              font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Medium;
              font-weight: 700;
              text-align: left;
              color: #20232a;
              line-height: 25px;
            }
            .title-logo {
              width: 70px;
              height: 33px;
              vertical-align: middle;
              margin-left: 20px;

            }
            .img-edit {
              cursor: pointer;
              position: absolute;
              right: 16%;
              top: 50%;
              transform: translateY(-50%);
              width: 19px;
              height: 19px;
              display: inline-block;
              vertical-align: middle;
            }
            .img-shezhi {
              cursor: pointer;
              position: absolute;
              right: 8%;
              top: 50%;
              transform: translateY(-50%);
              width: 19px;
              height: 19px;
              display: inline-block;
              vertical-align: middle;
            }
            .img-delete {
              cursor: pointer;
              position: absolute;
              top: 50%;
              right: 0%;
              transform: translateY(-50%);
              width: 19px;
              height: 19px;
            }
          }
          .card-content {
            width: 100%;
            // margin-left: 70px;
            // margin-left: 20px;
            margin-top: 12px;
            p {
              margin: 0;
              margin-top: 6px;
              .name-label {
                display: inline-block;
                width: 80px;
                font-size: 14px;
                font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Light;
                font-weight: 300;
                text-align: left;
                color: #777777;
                line-height: 20px;
              }
              .name-label-span {
                font-size: 14px;
                font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Light;
                font-weight: 300;
                text-align: left;
                color: #20232a;
                line-height: 20px;
              }
              .name-date {
                font-size: 14px;
                font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Light;
                font-weight: 300;
                text-align: left;
                color: #a2a5ac;
                line-height: 20px;
              }
            }
          }

          // 新增图片放置
          .level-img {
            position: absolute;
            bottom: 0px;
            right: 10px;

            .image-card {
              width: 44px;
              height: 40px;
            }

            .img-word {
              font-style:italic;
              position: absolute;
              bottom: 12px;
              right: 12px;
              font-size: 12px;
              font-family: 'Noto Sans SC', Arial, Arial-ItalicMT;
              font-weight: ItalicMT;
              text-align: left;
              color: #999999;
              line-height: 14px;
              text-shadow: 0px 1px 2px 0px rgba(0,0,0,0.2);
            }

            .first-word {
              color: red;
            }
          }
        }
      }
      @media (max-width:1720px) {
        .box-card {
          float: left;
          width: 32.6%;
          box-sizing: border-box;
          padding: 10px;
          // min-width: 150px;
        }
      }
      @media (max-width:1400px) {
        .box-card {
          float: left;
          width: 49.4%;
          box-sizing: border-box;
          padding: 10px;
        }
      }

      .draggable-list:after{
        content: '';
        width: 24.3%;
      }
      .no-move {

      }
      .pick {
        width: 24.3%;
        overflow: hidden;
      }
      .active {
        background: #ebf1f0;
        .card {
          background: #ebf1f0;
        }
      }
    }
    .data-list:after{
      content: '';
      width: 24.3%;
    }
    // no-data
    .no-data {
      // margin-top: 100px;
      // width: 100%;
      // height: 100%;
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
    .dia-pass {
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
      padding: 14px;
    }
  }
</style>
