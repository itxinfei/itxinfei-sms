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

const props = defineProps<{
  mounthArr: any
}>()

const lineChart = ref<HTMLElement | null>(null)
const dataLineList = ref<any>({})

const colorList = ['rgba(255,94,32,1)', 'rgba(158,174,197,1)', 'rgba(31,159,133,1)', 'rgba(87,113,222,1)', 'rgba(249,179,82,1)', 'rgba(96,159,74,1)']

const option = () => ({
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
        color: '#999999'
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
        color: '#999999'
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
        color: (params: any) => colorList[params.dataIndex]
      },
      data: dataLineList.value.rate ? dataLineList.value.rate : [10, 10, 10]
    }
  ]
})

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
