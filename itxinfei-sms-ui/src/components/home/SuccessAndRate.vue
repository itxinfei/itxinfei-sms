<template>
  <div class="SuccessAndRate">
    <PieChart :mounthArr="mounthArr" />
    <LineChart :mounthArr="mounthArr" />
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
// 饼图
import PieChart from './SuccessAndRateCom/PieChart.vue'
// 柱状图
import LineChart from './SuccessAndRateCom/LineChart.vue'

// 原 class 组件的静态属性，迁移后保留以兼容外部引用
const componentName = 'SuccessAndRate'

const props = defineProps<{
  mounthArr?: Array<string>
}>()

const mounthArr = computed(() => props.mounthArr ?? [])
</script>

<style lang="scss" scoped>
  .SuccessAndRate {
    width: 100%;
    height: 100%;
    border-radius: var(--radius-sm);
    box-shadow: var(--shadow-card);
  }
</style>
