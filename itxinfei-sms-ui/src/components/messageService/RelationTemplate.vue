<template>
  <div class="RelationTemplate">
    <div class="search">
      <m-form :formData="formData" :columns="formColumns"></m-form>
    </div>
    <div class="page-actions">
      <el-button type="primary" @click="addRelTemplate('add')">关联更多模板</el-button>
    </div>
    <div class="data-list" v-if="cardLiStData.length > 0">
      <el-card class="box-card" v-for="(item, index) of cardLiStData" :key="index">
        <div class="card">
          <div class="card-word">
            <span class="word-text">{{item.code}}</span>
            <span class="card-img juli" @click="addRelTemplate('edit', item)">
              <el-tooltip class="item" effect="dark" content="修改其他配置" placement="top">
                <img src="@/assets/messageService/edit.png" alt="" />
              </el-tooltip>
            </span>
          </div>
          <div class="name-date">
            <p>
              <span class="name-label">模板名称：</span>
              <span class="name-label">{{ item.name }}</span>
            </p>
            <p>
              <span class="name-label">其他配置：</span>
              <span class="name-label">{{ item.configTemplateCode }}</span>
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
    <SignOrTemRelateDialog :dialogShow="dialogShow" @closeDialog="closeDialog" :title="TemTitle" :diaFormData="temFormData" />
  </div>
</template>

<script setup lang="ts">
import { ref, computed, h } from 'vue'
import { useRoute } from 'vue-router'
import { ElButton } from 'element-plus'
import { getList } from '@/api/ajax'
import api from '@/api'
import SignOrTemRelateDialog from './signOrTemRelate/SignOrTemRelateDialog.vue'

const route = useRoute()

// 查询表单数据
const formData = ref<any>({})

const dialogShow = ref(false)
const TemTitle = ref('关联更多模板')
const temFormData = ref<any>({})

const pageInfo = ref({
  current: 1,
  size: 16,
  total: 0
})
const diaChoiceList = ref<any[]>([])
const cardLiStData = ref<any[]>([])

// 搜索表单列定义：模板编号 / 模板名称 / 按钮区
const formColumns = computed(() => [
  {
    label: '模板编号：',
    prop: 'code',
    span: 6,
    el: 'input',
    placeholder: '请输入'
  },
  {
    label: '模板名称：',
    prop: 'name',
    span: 6,
    el: 'input',
    placeholder: '请输入'
  },
  {
    prop: 'btn',
    render: () => {
      return h('div', { class: 'search-actions' }, [
        h(ElButton, {
          type: 'primary',
          onClick: getListFun
        }, () => '搜索'),
        h(ElButton, {
          onClick: resetFun
        }, () => '重置')
      ])
    }
  }
])

// 进入页面即拉取列表（对应 Vue2 的 created）
getListFun()
getTemplateList()

// 模板自定义关联列表（当前通道下）
function getListFun () {
  // TODO
  const { current, size } = pageInfo.value
  const params = {
    current,
    size,
    code: formData.value.code,
    name: formData.value.name,
    configId: route.query.id
  }
  api.getTemplateCustomPage(params).then((res: any) => {
    if (res && res !== null) {
      cardLiStData.value = [
        ...res.records
      ]
    }
  })
}

// 获取签名管理所有数据
function getTemplateList () {
  const params = {}
  api.getTemplate(params).then((res: any) => {
    if (res && res !== null) {
      diaChoiceList.value = res.records.map((obj: any) => ({ label: obj.name, value: obj.id }))
    }
  })
}

function resetFun () {
  formData.value = {}
}

function addRelTemplate (type: string, item?: any) {
  // TODO
  TemTitle.value = type === 'add' ? '关联更多模板': '修改其他配置'
  dialogShow.value = true
  const params = {
    current: 1,
    size: 16
  }
  // 请求mSelect数据传递子组件
  getList(`/config/${route.query.id}`, params).then((res: any) => {
    if (res && res !== null) {
      let newItem = {}
      newItem = {
        dataList: [ ...diaChoiceList.value ],
        templateIds: res.templateIds,
        ...item,
        formPassWayIdTem: route.query.id,
        title: '模板'
      }

      temFormData.value = {
        ...(newItem || {})
      }
    }
  })
}

function handleSizeChange (val: any) {
  pageInfo.value.size = val
}

function handleCurrentChange (val: any) {
  pageInfo.value.current = val
  getListFun()
}

function closeDialog () {
  dialogShow.value = false
  getListFun()
}
</script>

<style lang="scss" scoped>
  .RelationTemplate {
    width: 100%;
    height: 100%;
    position: relative;

    .search-actions {
      display: flex;
      gap: var(--space-4);
    }

    .page-actions {
      margin-top: var(--space-4);
    }

    .data-list {
      // width: 100%;
      // height: 100%;
      margin-top: var(--space-5);
      display: flex;
      flex-direction: row;
      flex-wrap: wrap;
      justify-content: space-between;
      .box-card {
        width: 24.3%;
        margin-top: var(--space-4);
        border-radius: var(--radius-md);
        // 卡片内边距交给外层统一控制，不再穿透 el-card__body
        --el-card-padding: 0;
        .card {
          width: 100%;
          // margin-top: 20px;
          height: 128px;
          background-color: var(--surface-card);
          border-radius: var(--radius-md);
          overflow: hidden;
          .card-word {
            margin-left: var(--space-5);
            margin-top: var(--space-5);
            // text-align: center;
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
            .juli {
              // margin-left: 15px;
              position: absolute;
              right: var(--space-4);
            }
          }
          .name-date {
            margin-left: var(--space-5);
            margin-top: var(--space-4);
            p {
              margin: 0;
              margin-top: var(--space-1);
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
    }
    .data-list:after{
      content: '';
      width: 24.3%;
    }
    // no-data
    .no-data {
      margin-top: var(--space-6);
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
          font-family: SourceHanSansCN, SourceHanSansCN-Normal;
          font-weight: Normal;
          text-align: center;
          color: var(--text-title);
          line-height: 24px;
        }
      }
    }

    .paging {
      position: absolute;
      margin-top: var(--space-6);
      margin-bottom: var(--space-6);
      text-align: right;
      bottom: -10px;
      right: 20px;
    }
  }
</style>
