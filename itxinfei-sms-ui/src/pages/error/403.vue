<template>
  <div class="error-page">
		<div class="error-code">4<span>0</span>3</div>
		<div class="error-desc">啊哦~ 你没有权限访问该页面哦</div>
		<div class="error-handle">
			<router-link to="/">
				<el-button type="primary" size="large">返回首页</el-button>
			</router-link>
			<el-button type="primary" size="large" @click="goBack">返回上一页</el-button>
		</div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'

const router = useRouter()

function goBack () {
  router.back()
}
</script>

<style lang="scss" scoped>
	.error-page {
		display: flex;
		justify-content: center;
		align-items: center;
		flex-direction: column;
		width: 100%;
		height: 100%;
		background: var(--surface-page);
		box-sizing: border-box;
	}

	.error-code {
		line-height: 1;
		font-size: var(--font-display);
		font-weight: bolder;
		color: var(--state-danger);
	}

	.error-code span {
		color: var(--brand);
	}

	.error-desc {
		font-size: var(--font-2xl);
		color: var(--text-body);
	}

	.error-handle {
		display: flex;
		gap: var(--space-5);
		margin-top: var(--space-6);

		// 用底部留白把内容整体往上推，纯布局偏移，保留非档几何值
		padding-bottom: 200px;
	}
</style>
