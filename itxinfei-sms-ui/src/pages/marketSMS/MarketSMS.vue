<template>
  <div class="MarketSMS">
    <Tabs :tabsParam="['全部', '审核中', '已拒绝', '已通过']" @toggleTabs="getToggleTabs" type="营销" />
    <!-- 0---全部 1---审核中 2---已拒绝 3---已通过 -->
    <!-- <WholeSMS :tabsIndex="tabsIndex" /> -->
    <WholeSMS v-show="tabsIndex === 0" :tabsIndex="tabsIndex" />
    <UnderReviewWholeSMS v-show="tabsIndex === 1" :tabsIndex="tabsIndex" />
    <RefuseWholeSMS v-show="tabsIndex === 2" :tabsIndex="tabsIndex" />
    <AdoptWholeSMS v-show="tabsIndex === 3" :tabsIndex="tabsIndex" />
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import WholeSMS from '@/components/marketSMS/WholeSMS.vue'
import UnderReviewWholeSMS from '@/components/marketSMS/UnderReviewWholeSMS.vue'
import RefuseWholeSMS from '@/components/marketSMS/RefuseWholeSMS.vue'
import AdoptWholeSMS from '@/components/marketSMS/AdoptWholeSMS.vue'

// Tabs 为全局注册组件（components/common/index.ts），无需局部注册
// 0---全部 1---审核中 2---已拒绝 3---已通过
const tabsIndex = ref(1)

function getToggleTabs (index: number) {
  tabsIndex.value = index
}
</script>

<style lang="scss" scoped>
  .MarketSMS {
  }
</style>
