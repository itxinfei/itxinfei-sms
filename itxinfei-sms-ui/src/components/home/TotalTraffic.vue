<template>
  <div class="total-traffic">
    <h1>总发送量趋势</h1>
    <TotalTrend :mounthArr="mounthArr" />
    <BarChartAndLineChart :mounthArr="mounthArr" />
  </div>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
// 顶部发送量信息展示
import TotalTrend from './TotalTrafficCom/TotalTrend.vue'
// 柱状图和折线图整合图表
import BarChartAndLineChart from './TotalTrafficCom/BarChartAndLineChart.vue'

// 原 class 组件的静态属性，迁移后保留以兼容外部引用
const componentName = 'TotalTraffic'

const props = defineProps<{
  mounthArr?: Array<string>
}>()

const mounthArr = ref<Array<string>>(props.mounthArr ?? [])

watch(
  () => props.mounthArr,
  val => {
    mounthArr.value = val ?? []
  },
  { immediate: true }
)

// 原 created 钩子，迁移后保留
</script>

<style lang="scss" scoped>
  .total-traffic {
    width: 100%;
    height: 100%;
    background-color: var(--surface-card);
    border-radius: var(--radius-sm);
    box-shadow: var(--shadow-card);
    h1 {
      margin: 0;
      height: 22px;
      font-size: var(--font-lg);
      font-family: var(--font-sans);
      font-weight: 700;
      text-align: left;
      color: var(--text-title);
      line-height: 22px;
      padding-top: var(--space-6);
      padding-left: var(--space-6);
      box-sizing: border-box;
    }
  }
</style>
