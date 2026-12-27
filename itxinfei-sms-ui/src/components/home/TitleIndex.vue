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
    background-color: var(--surface-card);
    border-radius: var(--radius-sm);
    display: flex;
    .month {
      width: 200px;
      padding-left: var(--space-6);
      box-sizing: border-box;
      ul {
        display: flex;
        align-items: center;
        height: 48px;
        width: 100%;
        margin: 0;
        padding: 0;
        line-height: 48px;
        text-align: center;
        li {
          position: relative;
          font-size: var(--font-lg);
          cursor: pointer;
          display:inline-block;
          text-align: center;
          color: var(--text-caption);
        }
        li:last-child {
          margin-left: var(--space-6);
        }
        .active {
          color: var(--text-title);
          span {
            position: absolute;
            left: 50%;
            bottom: 2%;
            transform: translateX(-50%);
            display: block;
            width: 20px;
            height: 2px;
            background-color: var(--brand);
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
        // 日期区间胶囊形，特殊形状圆角有意保留非档值
        border-radius: 40px;
      }
      :deep(.el-input__inner) {
        border: 1px solid var(--line-strong);
      }
      :deep(.el-date-editor .el-range__icon) {
        color: var(--line-strong);
      }
    }
    .get-time {
      flex: 1;
      line-height: 48px;
      p {
        line-height: 48px;
        margin: 0;
        text-align: right;
        margin-right: var(--space-4);
        font-size: var(--font-base);
        font-family: var(--font-sans);
        font-weight: 400;
        color: var(--text-caption);
      }
    }
  }
</style>
