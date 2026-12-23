<template>
  <div class="title-index">
    <div class="month">
      <ul class="tabs">
        <li class="li-tab" v-for="(item,index) in tabsParam" @click="toggleTabs(index)" :class="{ active: index === nowIndex }" :key="index">
          {{item}}
          <span></span>
        </li>
      </ul>
    </div>
    <div class="date-picker">
      <el-date-picker v-model="value" type="daterange" range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期" @change="getArrDate" format="YYYY-MM-DD" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
    </div>
    <div class="get-time">
      <p>数据获取时间：{{ newDate }}</p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, watch } from 'vue'
import { formatDate, get1stAndToday } from '@/utils/formValidate'

const emit = defineEmits<{
  (e: 'sendTitleInd', index: number | Array<string>): void
}>()

// 本月、上月、自定义
const nowIndex = ref<number>(0)
// daterange 双向绑定：el-date-picker 的 model 类型含 Date，统一收口为 any[]
const value = ref<any[]>([])
const tabsParam = ['本月', '上月']

const newDate = computed(() => formatDate())

watch(
  nowIndex,
  () => {
    newDate
  },
  { immediate: true }
)

const toggleTabs = (index: number) => {
  nowIndex.value = index
  value.value = []
  emit('sendTitleInd', index)
}

const getArrDate = () => {
  nowIndex.value = 2
  const arr = (value.value || []) as string[]
  emit('sendTitleInd', (arr.length ? arr : [ ...get1stAndToday() ]) as any)
}
</script>

<style lang="scss" scoped>
  .title-index {
    width: 100%;
    height: 48px;
    background-color: #fff;
    border-radius: 10px;
    display: flex;
    .month {
      width: 200px;
      padding-left: 29px;
      box-sizing: border-box;
      // .active {
      //   border-bottom: 2px solid rgba(11,178,144,1);
      //   color: #333333;
      //   border-radius: 1px;
      // }
      ul {
        height: 18px;
        line-height: 48px;
        width: 100%;
        padding: 0;
        display: flex;
        text-align: center;
        margin: 0;
        li {
          position: relative;
          font-size: 16px;
          cursor: pointer;
          display:inline-block;
          text-align: center;
          color: #999999;
          margin-bottom: -20px;
        }
        li:last-child {
          margin-left: 40px;
        }
        .active {
          color: #333333;
          border-radius: 1px;
          span {
            position: absolute;
            left: 50%;
            bottom: 2%;
            transform: translateX(-50%);
            display: block;
            width: 20px;
            height: 2px;
            background-color: rgba(11,178,144,1);
            text-align: center;
          }
        }
      }
    }
    .date-picker {
      flex: 1;
      line-height: 48px;
      :deep(.el-date-editor--daterange.el-input, .el-date-editor--daterange.el-input__inner, .el-date-editor--timerange.el-input, .el-date-editor--timerange.el-input__inner) {
        width: 350px;
        border-radius: 40px;
      }
      :deep(.el-input__inner) {
        border: 1px solid #afd0bd;
      }
      :deep(.el-input__inner:hover) {
        border: 1px solid rgba(11,178,144,1);
      }
      :deep(.el-date-editor--daterange:focus) {
        border: 1px solid rgba(11,178,144,1);
      }
      :deep(.el-date-editor .el-range__icon) {
        color: #afd0bd;
      }
    }
    .get-time {
      flex: 1;
      line-height: 48px;
      p {
        line-height: 48px;
        margin: 0;
        text-align: right;
        margin-right: 16px;
        font-size: 14px;
        font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Regular;
        font-weight: 400;
        color: #9eaec5;
      }
    }
  }
</style>
