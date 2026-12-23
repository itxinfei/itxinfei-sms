<template>
  <div class="ApplicateNum">
    <h1>应用发送数量Top10(单位：个）</h1>
    <div class="num-message">
      <p>
        <!-- <span class="total">总量：&nbsp;</span> -->
        <!-- <span class="total tetails">{{dataInfo.count}}</span> -->
        <span class="success">成功：&nbsp;</span>
        <span class="success tetails">{{dataInfo.success}}</span>
        <span class="fail">失败：&nbsp;</span>
        <span class="fail">{{dataInfo.fail}}</span>
      </p>
    </div>
    <div id="erectBarChart" ref="erectBarChartRef" style="height: 100%"></div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, watch, onMounted, onBeforeUnmount, nextTick } from 'vue'
import * as echarts from 'echarts'
import api from '@/api'

// 原 class 组件的静态属性，迁移后保留以兼容外部引用
const componentName = 'ApplicateNum'

const props = defineProps<{
  mounthArr?: Array<string>
}>()

const dataInfo = ref<any>({
  count: 1800,
  success: 1780,
  fail: 20
})

const dataApplicList = ref<any>({})

const erectBarChartRef = ref<HTMLElement | null>(null)

const option = computed(() => {
  return {
    color: ['rgba(255,94,32,1)', 'rgba(11,178,144,1)', 'rgba(218,232,255,1)'],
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
        color: '#999999'
      }
    },
    yAxis: {
      type: 'category',
      data: dataApplicList.value.platformNames.reverse(),
      axisLabel: {
        color: '#999999'
      }
    },
    // series: dataApplicList.services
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
      // {
      //   name: '总量',
      //   type: 'bar',
      //   stack: '总量',
      //   label: {
      //     show: false,
      //     position: 'insideRight'
      //   },
      //   data: dataApplicList.value.count.reverse()
      // }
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

      dataApplicList.value = {
        ...res
      }
      dataInfo.value = {
        ...res.dataInfo
      }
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
    }
  })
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
      font-size: 16px;
      font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Medium;
      font-weight: 700;
      text-align: left;
      color: #333333;
      line-height: 22px;
      padding: 30px 0 0 30px;
      box-sizing: border-box;
    }
    .num-message {
      position: absolute;
      right: 20px;
      top: 20px;
      p {
        font-size: 12px;
        .total {
          color: rgba(87,113,222,1);
        }
        .tetails {
          margin-right: 20px;
        }
        .success {
          color: rgba(79,171,152,1);
        }
        .fail {
          color: rgba(255,94,32,1);
        }
      }
    }
    #erectBarChart {
      width: 100%;
      height: 340px;
    }
  }
</style>
