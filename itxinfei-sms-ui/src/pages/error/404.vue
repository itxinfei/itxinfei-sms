<template>
  <div class="error-page">
		<div class="error-code">
			<img src="@/assets/Error/404.png" alt="">
		</div>
		<div class="error-desc">抱歉，您访问的页面不存在</div>
		<div class="error-handle">
			<router-link to="/">
				<el-button size="large" class="go-back">返回首页</el-button>
			</router-link>
		</div>
  </div>
</template>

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
		font-weight: bolder;

		img {
			width: 760px;
			height: 280px;
			border: 1px dashed var(--line-strong);
		}
	}

	.error-handle {
		margin-top: var(--space-5);

		.go-back {
			border-radius: var(--radius-sm);
		}

		// 朴素按钮 hover / focus 统一到品牌色（Element Plus 变量已由 lib-bridge 派生）
		:deep(.el-button:first-child:hover),
		:deep(.el-button:first-child:focus) {
			color: var(--brand);
			border-color: var(--brand);
		}
	}
</style>
