<template>
  <div class="layout">
		<SiderBar :menuList="mainStore.menuList" :isCollapse="mainStore.isCollapse" />
		<div class="layout-right">
			<!-- 路由区尺寸随窗口与侧栏折叠态动态计算，无法静态化，保留绑定 -->
			<div class="main-router" :style="routeStyle" v-loading="mainStore.loading" element-loading-spinner="el-icon-loading" element-loading-text="拼命加载中" element-loading-background="rgba(255, 255, 255, 0.7)">
				<transition name="fade-transform" mode="out-in">
					<router-view class="router"></router-view>
				</transition>
			</div>
		</div>
	</div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import SiderBar from '@/components/layout/SiderBar.vue'
import { useMainStore } from '@/store'

const mainStore = useMainStore()

// 布局尺寸魔数：56 = 顶栏高度，200 / 54 = 侧栏展开 / 折叠后的宽度
const HEADER_HEIGHT = 56
const SIDER_EXPANDED = 200
const SIDER_COLLAPSED = 54

// 路由区尺寸随窗口与侧栏折叠态自适应
const routeStyle = computed(() => {
  const { height, width } = mainStore.windowSize || {}
  return {
    height: height ? height - HEADER_HEIGHT + 'px' : '100%',
    width: width ? (mainStore.isCollapse ? width - SIDER_COLLAPSED + 'px' : width - SIDER_EXPANDED + 'px') : '100%'
  }
})
</script>

<style lang="scss" scoped>
	.layout {
		display: flex;
		height: 100%;
		.layout-right {
			overflow: auto;
			width: 100%;
			min-width: 1200px;
		}
		.main-router {
			padding: var(--space-5);
			border-radius: var(--radius-sm);
			box-sizing: border-box;
			transition: all 0.5s;
			background-color: var(--surface-page);
		}
	}
</style>
