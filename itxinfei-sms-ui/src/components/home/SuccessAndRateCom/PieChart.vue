<template>
  <div class="PieChart">
    <h1>各通道成功量（条）</h1>
    <div v-if="chartError" class="chart-error">
      <span>数据加载失败</span>
      <el-button size="small" @click="retry">重试</el-button>
    </div>
    <div v-else ref="pieChart" class="chart-container"></div>
  </div>
</template>

<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：各通道成功量饼图（echarts 4 → 6；normalize itemStyle.normal 写法为兼容层仍可用，迁移去掉）
 */
import { ref, watch, onMounted, onBeforeUnmount, nextTick } from 'vue'
import { init } from 'echarts'
import api from '@/api'
import { chartPalette, chartSurfaceColor } from '@/styles/echarts-theme'

const props = defineProps<{
  mounthArr: any
}>()

const pieChart = ref<HTMLElement | null>(null)
const dataPieList = ref<any[]>([])
// 接口失败不再回落写死数据，改为显式错误态 + 重试
const chartError = ref(false)

const option = () => ({
  // 分类色板从设计令牌读取
  color: chartPalette(),
  title: {
    left: 'center'
  },
  tooltip: {
    trigger: 'item',
    formatter: '{a} <br/>{b} : {c} ({d}%)'
  },
  series: [
    {
      name: '各通道成功量（条）',
      type: 'pie',
      radius: [30, 90],
      center: ['50%', '50%'],
      roseType: 'radius',
      data: dataPieList.value,
      itemStyle: {
        borderWidth: 4,
        borderColor: chartSurfaceColor()
      }
    }
  ]
})

let myChart: any = null
const resize = () => myChart && myChart.resize()

const getPieChart = (arr?: any) => {
  const params = {
    startCreateTime: arr ? arr[0] : null,
    endCreateTime: arr ? arr[1] : null
  }
  api.getStatisticsCountForConfig(params).then((res: any) => {
    if (res && res !== null) {
      chartError.value = false
      dataPieList.value = [...res]
      // 等 DOM（含错误态切换后的重建）就绪再 init，避免拿到 null 容器
      nextTick(() => {
        if (pieChart.value) {
          myChart = init(pieChart.value)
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
  getPieChart(props.mounthArr)
}

watch(() => props.mounthArr, (val) => {
  nextTick(() => {
    getPieChart(val)
  })
})

onMounted(() => {
  getPieChart(props.mounthArr)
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
  .PieChart {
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
    width: 100%;
    height: 290px;
    background-color: var(--surface-card);
    border-radius: var(--radius-sm);
    #pieChart {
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
