<template>
  <div class="ApplicateNum">
    <h1>应用发送数量Top10(单位：个）</h1>
    <div class="num-message">
      <p>
        <span class="success">成功：&nbsp;</span>
        <span class="success tetails">{{ dataInfo.success ?? '--' }}</span>
        <span class="fail">失败：&nbsp;</span>
        <span class="fail">{{ dataInfo.fail ?? '--' }}</span>
      </p>
    </div>
    <div v-if="chartError" class="chart-error">
      <span>数据加载失败</span>
      <el-button size="small" @click="retry">重试</el-button>
    </div>
    <div v-else id="erectBarChart" ref="erectBarChartRef" class="chart-container"></div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, watch, onMounted, onBeforeUnmount, nextTick } from 'vue'
import * as echarts from 'echarts'
import api from '@/api'
import { chartAxisColor, chartMutedColor, chartSuccessColor, chartDangerColor } from '@/styles/echarts-theme'

// 原 class 组件的静态属性，迁移后保留以兼容外部引用
const componentName = 'ApplicateNum'

const props = defineProps<{
  mounthArr?: Array<string>
}>()

// 初值不再写死演示数字：无数据时显示 '--'，接口失败有独立错误态
const dataInfo = ref<any>({
  count: null,
  success: null,
  fail: null
})

const dataApplicList = ref<any>({})
// 接口失败不再回落写死数据，改为显式错误态 + 重试
const chartError = ref(false)

const erectBarChartRef = ref<HTMLElement | null>(null)

const option = computed(() => {
  return {
    // 系列顺序为失败 / 成功，第三色预留；均从设计令牌读取
    color: [chartDangerColor(), chartSuccessColor(), chartMutedColor()],
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    grid: {
      left: '3%',
      right: '4%',
      containLabel: true
    },
    xAxis: {
      type: 'value',
      boundaryGap: [0, 0.01],
      splitLine: {
        lineStyle: {
          type: 'dashed'
        },
        show: true
      },
      axisLine: {
        show: false
      },
      axisLabel: {
        color: chartAxisColor()
      }
    },
    yAxis: {
      type: 'category',
      data: dataApplicList.value.platformNames.reverse(),
      axisLabel: {
        color: chartAxisColor()
      }
    },
    series: [
      {
        name: '失败',
        type: 'bar',
        stack: '总量',
        label: {
          show: false,
          position: 'insideRight'
        },
        data: dataApplicList.value.fail.reverse()
      },
      {
        name: '成功',
        type: 'bar',
        stack: '总量',
        label: {
          show: false,
          position: 'insideRight'
        },
        data: dataApplicList.value.success.reverse()
      }
    ]
  }
})

// 调用 mounthArr 更新图表数据
const getErectBarChart = (arr?: Array<string>) => {
  const params = {
    startCreateTime: arr ? arr[0] : null,
    endCreateTime: arr ? arr[1] : null
  }
  api.getStatisticsTop10(params).then((res: any) => {
    if (res && res !== null) {
      chartError.value = false
      dataApplicList.value = {
        ...res
      }
      dataInfo.value = {
        ...res.dataInfo
      }
      // 等 DOM（含错误态切换后的重建）就绪再 init，避免拿到 null 容器
      nextTick(() => {
        const dom = erectBarChartRef.value
        const myChart = echarts.init(dom)
        myChart.setOption(option.value, true)
        const onResize = () => {
          myChart.resize()
        }
        window.addEventListener('resize', onResize)
        // 组件销毁前移除监听，避免内存泄漏
        onBeforeUnmount(() => {
          window.removeEventListener('resize', onResize)
          myChart.dispose()
        })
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
  getErectBarChart(props.mounthArr)
}

watch(
  () => props.mounthArr,
  val => {
    nextTick(() => {
      getErectBarChart(val)
    })
  }
)

onMounted(() => {
  getErectBarChart(props.mounthArr)
})
</script>

<style lang="scss" scoped>
  .ApplicateNum {
    width: 100%;
    height: 100%;
    position: relative;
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
    .num-message {
      position: absolute;
      right: var(--space-5);
      top: var(--space-5);
      p {
        font-size: var(--font-xs);
        .total {
          color: var(--text-title);
        }
        .tetails {
          margin-right: var(--space-5);
        }
        .success {
          color: var(--brand);
        }
        .fail {
          color: var(--state-danger);
        }
      }
    }
    #erectBarChart {
      width: 100%;
      height: 340px;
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
