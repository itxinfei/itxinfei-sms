<template>
	<div class="index-home">
		<div class="container">
			<!-- 头部 -->
			<TitleIndex @sendTitleInd="getTitleNum" />
			<!-- 中间部分 -->
			<div class="toallAndPass">
				<!-- 中间-左边部分 -->
				<div class="toallAndPass-left">
					<TotalTraffic :mounthArr="thisOrLastOrcertainMonth" />
				</div>
				<!-- 中间-右边部分 -->
				<div class="toallAndPass-right">
					<SuccessAndRate :mounthArr="thisOrLastOrcertainMonth" />
				</div>
			</div>
			<!-- 底部 -->
			<div class="chart-bottom">
				<!-- 左边 -->
				<div class="chart-bottom-left">
					<ApplicateNum :mounthArr="thisOrLastOrcertainMonth" />
				</div>
				<!-- 右边 -->
				<div class="chart-bottom-right">
					<MarketSMSTotal :mounthArr="thisOrLastOrcertainMonth" />
				</div>
			</div>
		</div>
	</div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
// 头部
import TitleIndex from '@/components/home/TitleIndex.vue'
// 中间左侧部分
import TotalTraffic from '@/components/home/TotalTraffic.vue'
// 中间右侧部分
import SuccessAndRate from '@/components/home/SuccessAndRate.vue'
// 底部-左边部分
import ApplicateNum from '@/components/home/ApplicateNum.vue'
// 底部-右边部分
import MarketSMSTotal from '@/components/home/MarketSMSTotal.vue'
import { get1stAndToday, getLastMonthStartDateAndEndDate } from '@/utils/formValidate'

// 本月、上月、自定义月份
const thisOrLastOrcertainMonth = ref<any[]>([ ...get1stAndToday() ])

const getTitleNum = (data: number | Array<string> | Array<Date>) => {
  thisOrLastOrcertainMonth.value = []
  if (typeof data === 'object' && data !== null) {
    // 自定义
    thisOrLastOrcertainMonth.value = [ ...data ]
  } else {
    switch (data as number) {
      case 0:
        // 本月
        thisOrLastOrcertainMonth.value = [ ...get1stAndToday() ]
        break;
      case 1:
        // 上月
        thisOrLastOrcertainMonth.value = [ ...getLastMonthStartDateAndEndDate() ]
        break;
      default:
        thisOrLastOrcertainMonth.value = []
    }
  }
}
</script>

<style lang="scss" scoped>
	.index-home {
		width: 100%;
		height: 100%;
		min-width: 1366px;
		overflow: auto;

		.container {
			width: 100%;
			height: 100%;
			min-width: 1366px;
			overflow: auto;
		}

		// 中间部分
		.toallAndPass {
			display: flex;
			width: 100%;
			height: 600px;
			margin-top: var(--space-5);

			// 中间-左边部分
			.toallAndPass-left {
				flex: 1;
				margin-right: var(--space-5);
			}

			// 中间-右边部分
			.toallAndPass-right {
				width: 400px;
			}
		}

		// 底部
		.chart-bottom {
			display: flex;
			width: 100%;
			height: 350px;
			margin-top: var(--space-5);

			.chart-bottom-left {
				flex: 1;
				margin-right: var(--space-3);
				background-color: var(--surface-card);
				border-radius: var(--radius-sm);
			}

			.chart-bottom-right {
				flex: 1;
				margin-left: var(--space-3);
				background-color: var(--surface-card);
				border-radius: var(--radius-sm);
			}
		}
	}
</style>
