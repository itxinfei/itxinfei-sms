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
    background-color: #fff;
    border-radius: 10px;
    box-shadow: 0px 2px 23px 0px rgba(159,195,177,0.12);
    h1 {
      margin: 0;
      height: 22px;
      font-size: 16px;
      font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Medium;
      font-weight: 700;
      text-align: left;
      color: #333333;
      line-height: 22px;
      padding-top: 27px;
      padding-left: 30px;
      box-sizing: border-box;
    }
  }
</style>
