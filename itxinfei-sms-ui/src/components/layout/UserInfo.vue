<template>
	<div class="user-info">
		<div class="user-content">
			<img :src="getSrc" alt="用户头像" />
			<h3>{{ mainStore.userInfo.userName }}</h3>
			<div class="modalDiaLog">
				<!-- v-if="getLogout" -->
				<Logout @sendLogout="getLogout" />
			</div>
    </div>
			<ChangePassword :dialogShow="dialogShow" :title="passTitle" @closeDialog="closeDialog" />
			<!-- 退出动作 -->
    <el-dialog v-model="centerDialogVisible" width="322px" center :show-close="false" top="22vh" :modal-append-to-body="false" class="dia-logout">
      <span class="diaLog-span" style="text-align:center;">确认退出系统?</span>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="logoutDia" class="btn-sty">取 消</el-button>
          <el-button type="primary" @click="clearToken" style="padding: 10px 20px;">确 定</el-button>
        </span>
      </template>
    </el-dialog>
	</div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, onBeforeUnmount } from 'vue'
import { useRouter } from 'vue-router'
import { useMainStore } from '@/store'
import Logout from './Logout.vue'
import ChangePassword from './ChangePassword.vue'

const mainStore = useMainStore()
const router = useRouter()

// 头像路径与用户欢迎语均来自 store 的 userInfo
const getSrc = computed(() => {
  return mainStore.userInfo.avatar
})

const newContent = computed(() => {
  return `${mainStore.userInfo.userName}，欢迎您登录短信平台系统`
})

const toggleLogout = ref(false)
const dialogShow = ref(false)
const centerDialogVisible = ref(false)
const passTitle = ref('修改密码')

onMounted(() => {
  // 组件挂载时的初始化逻辑（原 mounted 为空）
})

onBeforeUnmount(() => {
  // 组件卸载时的清理逻辑（原 beforeDestroy 为空）
})

// Logout 下拉项回调：修改密码 / 退出登录
function getLogout (data: any) {
  // TODO
  if (data === '修改密码') {
    dialogShow.value = true
  } else if (data === '退出登录') {
    centerDialogVisible.value = true
  }
}

function closeDialog () {
  // TODO
  dialogShow.value = false
}

function logoutDia () {
  centerDialogVisible.value = false
  mainStore.setToken('')
}

function clearToken () {
  // TODO
  mainStore.setLogout(false)
  router.push('/login')
}
</script>

<style lang="scss" scoped>
  .user-content {
		text-align: center;
    img {
			display: inline-block;
			width: 36px;
			height: 36px;
			text-align: center;
			vertical-align: middle;
			border-radius: 50%;
			cursor: pointer;
		}
		h3 {
			font-size: 14px;
			color: #fff;
			margin: 10px 0 0 0;
			font-weight: 400;
		}
  }

	.modalDiaLog {
		display: none;
	}
	.user-content:hover {
		.modalDiaLog {
			display: block;
		}
	}

	:deep(.el-dialog) {
		border-radius: 10px;
	}

	.diaLog-span {
		display: block;
		width: 100%;
		font-size: 20px;
		font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Semibold;
		font-weight: 600;
		text-align: center;
		color: #333333;
		line-height: 28px;
	}
	.dialog-footer {
		.btn-sty {
			margin-right: 30px;
			margin-bottom: 30px;
			padding: 10px 20px;
		}
	}

	.dia-logout {
		// 弹框按钮样式迭代
		// 朴素按钮样式迭代
		// hover
		:deep(.el-button:first-child:hover) {
			color: rgba(11,178,144,1);
			border-color: rgba(11,178,144,1);
		}
		:deep(.el-button:first-child:focus) {
			color: rgba(11,178,144,1);
			border-color: rgba(11,178,144,1);
		}
	}
</style>
