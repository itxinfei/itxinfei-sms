<template>
  <div class="LineChart">
    <h1>各通道送达率（%）</h1>
    <div ref="lineChart" class="chart-container"></div>
  </div>
</template>

<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：各通道送达率柱状图（echarts 4 → 6；itemStyle.normal.color 函数写法直接内联）
 */
import { ref, watch, onMounted, onBeforeUnmount, nextTick } from 'vue'
import { init } from 'echarts'
import api from '@/api'
import { chartPalette, chartAxisColor } from '@/styles/echarts-theme'

const props = defineProps<{
  mounthArr: any
}>()

const lineChart = ref<HTMLElement | null>(null)
const dataLineList = ref<any>({})

const option = () => {
  // 色板从设计令牌读取，逐柱分色
  const palette = chartPalette()
  return ({
  legend: {
    icon: 'circle',
    bottom: '15',
    itemWidth: 6,
    itemHeight: 6
  },
  tooltip: {},
  grid: {
    left: '3%',
    width: '94%',
    containLabel: true
  },
  xAxis: [
    {
      type: 'category',
      data: dataLineList.value.name,
      axisLabel: {
        color: chartAxisColor()
      }
    }
  ],
  yAxis: [
    {
      type: 'value',
      axisTick: {
        show: false
      },
      axisLine: {
        show: false
      },
      // 网格线
      splitLine: {
        lineStyle: {
          type: 'dashed'
        },
        show: true
      },
      axisLabel: {
        color: chartAxisColor()
      }
    }
  ],
  series: [
    {
      barWidth: 30,
      type: 'bar',
      itemStyle: {
        emphasis: {
          borderRadius: 30
        },
        color: (params: any) => palette[params.dataIndex]
      },
      data: dataLineList.value.rate ? dataLineList.value.rate : [10, 10, 10]
    }
  ]
  })
}

let myChart: any = null
const resize = () => myChart && myChart.resize()

const getLineChart = (arr?: any) => {
  const params = {
    startCreateTime: arr ? arr[0] : null,
    endCreateTime: arr ? arr[1] : null
  }
  api.getStatisticsRateForConfig(params).then((res: any) => {
    if (res && res !== null) {
      dataLineList.value = { ...res }
      if (lineChart.value) {
        myChart = init(lineChart.value)
        myChart.setOption(option(), true)
        window.addEventListener('resize', resize)
      }
    }
  })
}

watch(() => props.mounthArr, (val) => {
  nextTick(() => {
    getLineChart(val)
  })
})

onMounted(() => {
  getLineChart(props.mounthArr)
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', resize)
  if (myChart) {
    myChart.dispose()
    myChart = null
  }
})
</script>

<style lang="scss" scoped>
  .LineChart {
    width: 100%;
    margin-top: var(--space-5);
    background-color: var(--surface-card);
    border-radius: var(--radius-sm);
    height: 290px;
    h1 {
      margin: 0;
      height: 22px;
      font-size: var(--font-lg);
      font-family: var(--font-sans);
      font-weight: 700;
      text-align: left;
      color: var(--text-title);
      line-height: 22px;
      padding: var(--space-6) 0 0 var(--space-6);
      box-sizing: border-box;
    }
    #lineChart {
      width: 400px;
      height: 200px;
    }
    .chart-container {
      height: 100%;
    }
  }
</style>
