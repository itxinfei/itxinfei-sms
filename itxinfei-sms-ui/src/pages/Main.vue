<template>
  <div class="layout">
		<SiderBar :menuList="mainStore.menuList" :isCollapse="mainStore.isCollapse">
			<template #logo>
				<!-- <img :src="isCollapse ? require() : require()" alt="" /> -->
			</template>
		</SiderBar>
		<div class="layout-right">
			<!-- <HeaderBar @toggleClick='toggleClick'>
				<div class="bar">
					<el-dropdown>
						<span class="el-dropdown-link">
							欢迎您，{{ sysInfoName }} <i class="el-icon-arrow-down el-icon--right"></i>
						</span>
						<el-dropdown-menu #dropdown class="dropdown">
							<el-dropdown-item @click="logout">退出</el-dropdown-item>
							<el-dropdown-item @click="showModifyPass">修改密码</el-dropdown-item>
						</el-dropdown-menu>
					</el-dropdown>
				</div>
			</HeaderBar> -->
			<div class="main-router" :style="routeStyle" v-loading="mainStore.loading" element-loading-spinner="el-icon-loading" element-loading-text="拼命加载中" element-loading-background="rgba(255, 255, 255, 0.7)">
				<!-- <BreadcrumBar :breadcrumbList='breadcrumbList' /> -->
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

// 侧栏宽度随 windowSize 自适应（原 computed routeStyle）
const routeStyle = computed(() => {
  const { height, width } = mainStore.windowSize || {}
  return {
    height: height ? height - 56 + 'px' : '100%',
    width: width ? (mainStore.isCollapse ? width - 54 + 'px' : width - 200 + 'px') : '100%'
  }
})

// 原 methods.toggleClick：侧栏折叠开关（HeaderBar 注释掉了，保留逻辑备用）
function toggleClick () {
  mainStore.setIsCollapse(!mainStore.isCollapse)
}

// eslint-disable-next-line @typescript-eslint/no-empty-function
function logout () {}
// eslint-disable-next-line @typescript-eslint/no-empty-function
function showModifyPass () {}
</script>

<style lang="scss" scoped>
	.layout {
		display: flex;
		height: 100%;
		.layout-right {
			overflow: auto;
			width: 100%;
			min-width: 1200px;
			.bar {
				display: flex;
				align-items: center;
			}
			.el-dropdown-link {
				color: #fff;
			}
		}
		.main-router {
			// padding: 10px;
			padding-top: 20px;
			padding-right: 20px;
			padding-bottom: 20px;
			border-radius: 5px;
			box-sizing: border-box;
			transition: all 0.5s;
			// overflow: auto;
			background-color: #f5f5f5;
			// 处理一些分页数据不够不能统一展示问题
			// position: relative;
		}
	}
</style>
