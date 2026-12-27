<template>
  <div class="barAndLine">
    <div v-if="chartError" class="chart-error">
      <span>数据加载失败</span>
      <el-button size="small" @click="retry">重试</el-button>
    </div>
    <div v-else ref="container" class="chart-container"></div>
  </div>
</template>

<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：发送量趋势图（echarts 4 → 6：init/setOption 兼容层不变，
 *       this.$api → 全局注入的 api；resize 监听修正为同一函数引用）
 */
import { ref, watch, onMounted, onBeforeUnmount, nextTick } from 'vue'
import { init } from 'echarts'
import api from '@/api'
import { chartAxisColor, chartMutedColor, chartSuccessColor, chartDangerColor } from '@/styles/echarts-theme'

const props = defineProps<{
  mounthArr: any
}>()

const container = ref<HTMLElement | null>(null)
const dataObjList = ref<any>({})
// 接口失败不再静默留空图，改为显式错误态 + 重试
const chartError = ref(false)

const option = () => ({
  // 总量浅底 / 成功品牌色 / 失败危险色，均从设计令牌读取
  color: [chartMutedColor(), chartSuccessColor(), chartDangerColor()],
  legend: {
    data: ['总量', '成功', '失败'],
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
      data: dataObjList.value.date,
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
      barWidth: 15,
      name: '总量',
      type: 'bar',
      data: dataObjList.value.count
    },
    {
      name: '成功',
      type: 'line',
      data: dataObjList.value.success,
      symbol: 'circle',
      itemStyle: {
        color: chartSuccessColor(),
        borderColor: chartSuccessColor(),
        lineStyle: {
          color: chartSuccessColor()
        }
      }
    },
    {
      name: '失败',
      type: 'line',
      data: dataObjList.value.fail,
      symbol: 'circle',
      itemStyle: {
        color: chartDangerColor(),
        borderColor: chartDangerColor(),
        lineStyle: {
          color: chartDangerColor()
        }
      }
    }
  ]
})

let myChart: any = null
const resize = () => myChart && myChart.resize()

const getBarAndLineChart = (arr?: any) => {
  const params = {
    startCreateTime: arr ? arr[0] : null,
    endCreateTime: arr ? arr[1] : null
  }
  api.getStatisticsTrend(params).then((res: any) => {
    if (res && res !== null) {
      chartError.value = false
      dataObjList.value = {
        date: res.date,
        count: res.count,
        fail: res.fail,
        success: res.success
      }
      // 等 DOM（含错误态切换后的重建）就绪再 init，避免拿到 null 容器
      nextTick(() => {
        if (container.value) {
          myChart = init(container.value)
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
  getBarAndLineChart(props.mounthArr)
}

watch(() => props.mounthArr, (val) => {
  nextTick(() => {
    getBarAndLineChart(val)
  })
})

onMounted(() => {
  getBarAndLineChart(props.mounthArr)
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
  .barAndLine {
    width: 100%;
    height: 380px;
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
</style>
