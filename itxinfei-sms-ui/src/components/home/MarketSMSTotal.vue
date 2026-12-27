<template>
  <div class="MarketSMSTotal">
    <h1>营销短信发送量趋势(条）</h1>
    <div class="num-message">
      <p>
        <span class="total">总量：&nbsp;</span>
        <span class="total tetails">{{dataInfo.count}}</span>
        <span class="success">成功：&nbsp;</span>
        <span class="success tetails">{{dataInfo.success}}</span>
        <span class="fail">失败：&nbsp;</span>
        <span class="fail">{{dataInfo.fail}}</span>
      </p>
    </div>
    <div id="smsTotalChart" ref="smsTotalChartRef" class="chart-container"></div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, watch, onMounted, onBeforeUnmount, nextTick } from 'vue'
import * as echarts from 'echarts'
import api from '@/api'
import { chartAxisColor, chartMutedColor, chartSuccessColor, chartDangerColor } from '@/styles/echarts-theme'

// 原 class 组件的静态属性，迁移后保留以兼容外部引用
const componentName = 'MarketSMSTotal'

const props = defineProps<{
  mounthArr?: Array<string>
}>()

const dataInfo = ref<any>({})
const dataObjList = ref<any>({})

const smsTotalChartRef = ref<HTMLElement | null>(null)

const option = computed(() => {
  return {
    // 系列顺序为总量 / 成功 / 失败；均从设计令牌读取
    color: [chartMutedColor(), chartSuccessColor(), chartDangerColor()],
    legend: {
      data: ['总量', '成功', '失败'],
      icon: "circle",
      bottom: '34',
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
        symbol:'circle',
        // echarts 6 已移除 normal 嵌套，直接写扁平属性；色值走设计令牌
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
        symbol:'circle',
        // 失败统一走危险色，与全站统计口径一致
        itemStyle: {
          color: chartDangerColor(),
          borderColor: chartDangerColor(),
          lineStyle: {
            color: chartDangerColor()
          }
        }
      }
    ]
  }
})

// 调用 mounthArr 更新图表数据
const getMarketSMSTotalChart = (arr?: Array<string>) => {
  const params = {
    startCreateTime: arr ? arr[0] : null,
    endCreateTime: arr ? arr[1] : null
  }
  api.getStatisticsMarketingTrend(params).then((res: any) => {
    if (res && res !== null) {
      dataObjList.value = {
        date: res.date,
        count: res.count,
        fail: res.fail,
        success: res.success
      }
      dataInfo.value = {
        ...res.dataInfo
      }
      const dom = smsTotalChartRef.value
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
    }
  })
}

watch(
  () => props.mounthArr,
  val => {
    nextTick(() => {
      getMarketSMSTotalChart(val)
    })
  }
)

onMounted(() => {
  getMarketSMSTotalChart(props.mounthArr)
})
</script>

<style lang="scss" scoped>
  .MarketSMSTotal {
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
    #smsTotalChart {
      width: 100%;
      height: 380px;
    }
    .chart-container {
      height: 100%;
    }
  }
</style>
