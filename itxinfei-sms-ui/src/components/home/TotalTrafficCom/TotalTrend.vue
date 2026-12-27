<template>
  <div class="TotalTrend">
    <div v-if="chartError" class="chart-error">
      <span>数据加载失败</span>
      <el-button size="small" @click="retry">重试</el-button>
    </div>
    <template v-else>
    <div class="TotalTrend-left">
      <div class="left">
        <div class="left-word">
          <h3>{{ totalObj.count ?? '--' }}</h3>
          <p>发送总量（条）</p>
        </div>
        <div class="left-img">
          <img src="../../../assets/home/total.png" alt="" />
        </div>
      </div>
    </div>
    <div class="TotalTrend-center">
      <div class="left">
        <div class="left-word">
          <h3>{{ totalObj.success ?? '--' }}</h3>
          <p>发送成功量（条）</p>
        </div>
        <div class="left-img">
          <img src="../../../assets/home/amount_total.png" alt="" />
        </div>
      </div>
    </div>
    <div class="TotalTrend-right">
      <div class="left">
        <div class="left-word">
          <h3>{{ totalObj.fail ?? '--' }}</h3>
          <p>发送失败量（条）</p>
        </div>
        <div class="left-img">
          <img src="../../../assets/home/failure_total.png" alt="" />
        </div>
      </div>
    </div>
    </template>
  </div>
</template>

<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：发送总量趋势三卡（无图表，纯数据展示）
 */
import { reactive, ref, watch } from 'vue'
import api from '@/api'

const props = defineProps<{
  mounthArr: any
}>()

const totalObj = reactive<Record<string, any>>({})

// 接口失败不再静默留空：显式错误态 + 重试，与同屏五个图表口径一致
const chartError = ref(false)

const getTotalTrend = (arr?: any) => {
  const params = {
    startCreateTime: arr ? arr[0] : null,
    endCreateTime: arr ? arr[1] : null
  }
  api.getStatisticsCount(params).then((res: any) => {
    if (res && res !== null) {
      chartError.value = false
      Object.assign(totalObj, res)
    }
  }).catch(() => {
    chartError.value = true
  })
}

const retry = () => {
  chartError.value = false
  getTotalTrend(props.mounthArr)
}

watch(() => props.mounthArr, (val) => {
  getTotalTrend(val)
}, { immediate: true })
</script>

<style lang="scss" scoped>
  .TotalTrend {
    width: 100%;
    height: 136px;
    margin-top: var(--space-6);
    padding-left: var(--space-6);
    box-sizing: border-box;
    display: flex;

    .TotalTrend-left, .TotalTrend-center, .TotalTrend-right {
      flex: 1;
      margin-right: var(--space-5);
      background-color: var(--surface-page);
      border-radius: var(--radius-sm);
      padding-top: var(--space-6);
      box-sizing: border-box;

      .left {
        width: 100%;
        display: flex;
        .left-word {
          flex: 1;
          margin-left: var(--space-6);
          h3 {
            margin: 0;
            font-size: var(--font-2xl);
            font-family: var(--font-sans);
            font-weight: 400;
            text-align: left;
            color: var(--text-title);
            line-height: 42px;
            text-shadow: 2px 2px 4px 0px rgba(16, 24, 40, 0.18);
          }
          p {
            margin: 0;
          }
        }
        .left-img {
          width: 80px;
          margin-right: var(--space-6);
          img {
            margin-top: var(--space-3);
            display: inline-block;
            width: 57px;
            height: 56px;
            vertical-align: middle;
          }
        }
      }
    }

    .TotalTrend-center .left-word h3 {
      color: var(--brand);
    }

    .TotalTrend-right {
      margin-right: var(--space-6);

      .left-word h3 {
        color: var(--state-danger);
      }
    }

    // 接口失败占位：只用令牌，居中提示 + 重试
    .chart-error {
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      gap: var(--space-4);
      width: 100%;
      height: 100%;
      font-size: var(--font-sm);
      color: var(--text-caption);
    }
  }
</style>
