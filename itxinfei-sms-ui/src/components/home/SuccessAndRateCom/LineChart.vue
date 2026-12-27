<template>
  <div class="LineChart">
    <h1>各通道送达率（%）</h1>
    <div v-if="chartError" class="chart-error">
      <span>数据加载失败</span>
      <el-button size="small" @click="retry">重试</el-button>
    </div>
    <div v-else ref="lineChart" class="chart-container"></div>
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
// 接口失败不再回落写死数据，改为显式错误态 + 重试
const chartError = ref(false)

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
      data: dataLineList.value.rate || []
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
      chartError.value = false
      dataLineList.value = { ...res }
      // 等 DOM（含错误态切换后的重建）就绪再 init，避免拿到 null 容器
      nextTick(() => {
        if (lineChart.value) {
          myChart = init(lineChart.value)
          myChart.setOption(option(), true)
          window.addEventListener('resize', resize)
        }
      })
    }
  }).catch(() => {
    chartError.value = true
  })
}

// 重试：先清错误态让图表容器重新渲染，待 DOM 就绪后再拉数据并 init
const retry = async () => {
  chartError.value = false
  await nextTick()
  getLineChart(props.mounthArr)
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
    // 接口失败占位：只用令牌，居中提示 + 重试
    .chart-error {
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      gap: var(--space-4);
      height: 100%;
      font-size: var(--font-sm);
      color: var(--text-caption);
    }
  }
</style>
