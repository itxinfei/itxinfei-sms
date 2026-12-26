<template>
  <div class="PieChart">
    <h1>各通道成功量（条）</h1>
    <div ref="pieChart" class="chart-container"></div>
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

const props = defineProps<{
  mounthArr: any
}>()

const pieChart = ref<HTMLElement | null>(null)
const dataPieList = ref<any[]>([])

const option = () => ({
  color: ['rgba(255,94,32,1)', 'rgba(158,174,197,1)', 'rgba(31,159,133,1)', 'rgba(87,113,222,1)', 'rgba(249,179,82,1)', 'rgba(96,159,74,1)'],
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
      data: dataPieList.value.length ? dataPieList.value : [0, 0, 0],
      itemStyle: {
        borderWidth: 4,
        borderColor: '#ffffff'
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
      dataPieList.value = [...res]
      if (pieChart.value) {
        myChart = init(pieChart.value)
        myChart.setOption(option(), true)
        window.addEventListener('resize', resize)
      }
    }
  })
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
  }
</style>
