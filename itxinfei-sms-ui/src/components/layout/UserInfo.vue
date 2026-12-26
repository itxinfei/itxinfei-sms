<template>
	<div class="user-info">
		<div class="user-content">
			<img :src="getSrc" alt="用户头像" />
			<h3>{{ mainStore.userInfo.userName }}</h3>
			<div class="modalDiaLog">
				<Logout @sendLogout="getLogout" />
			</div>
    </div>
		<ChangePassword :dialogShow="dialogShow" :title="passTitle" @closeDialog="closeDialog" />
		<!-- 退出动作 -->
    <el-dialog v-model="centerDialogVisible" width="322px" center :show-close="false" top="22vh" :modal-append-to-body="false" class="dia-logout">
      <span class="diaLog-span">确认退出系统?</span>
      <template #footer>
        <div class="footer-btn">
          <el-button @click="logoutDia" class="btn-sty">取 消</el-button>
          <el-button type="primary" @click="clearToken" class="btn-sty">确 定</el-button>
        </div>
      </template>
    </el-dialog>
	</div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { useMainStore } from '@/store'
import Logout from './Logout.vue'
import ChangePassword from './ChangePassword.vue'

const mainStore = useMainStore()
const router = useRouter()

// 头像路径来自 store 的 userInfo
const getSrc = computed(() => {
  return mainStore.userInfo.avatar
})

const dialogShow = ref(false)
const centerDialogVisible = ref(false)
const passTitle = ref('修改密码')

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
			vertical-align: middle;
			border-radius: 50%;
			cursor: pointer;
		}
		h3 {
			font-size: var(--font-base);
			color: var(--text-inverse);
			margin: var(--space-3) 0 0 0;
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
		border-radius: var(--radius-sm);
	}

	.diaLog-span {
		display: block;
		width: 100%;
		font-size: var(--font-xl);
		font-family: var(--font-sans);
		font-weight: 600;
		text-align: center;
		color: var(--text-title);
		line-height: 28px;
	}

	.footer-btn {
		display: flex;
		justify-content: center;
		gap: var(--space-5);

		// 朴素按钮的 hover / focus：交给 Element Plus 按钮变量
		--el-button-hover-text-color: var(--brand);
		--el-button-hover-border-color: var(--brand);
		--el-button-active-text-color: var(--brand);
		--el-button-active-border-color: var(--brand);

		.btn-sty {
			padding: var(--space-3) var(--space-5);
		}
	}
</style>
