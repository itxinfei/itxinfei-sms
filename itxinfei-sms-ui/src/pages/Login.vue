<template>
	<div class="login-wrap">
		<div class="continer">
			<div class="ms-logo"></div>
			<div class="ms-login">
				<!-- 登录框 -->
				<div class="login-frame">
					<div class="ms-title">
						<img src="@/assets/Login/title.png" alt="" />
					</div>
					<m-form :formData="ruleForm" :columns="formColumns" ref="ruleFormRef" @keyup.enter="submitForm" size="default" />
					<el-button
            class="login-btn"
            size="default"
            type="danger"
            @click="submitForm"
						:disabled="ruleForm.loginName !== '' && ruleForm.password !== '' ? false : true"
          >登<span class="btn-text">录</span></el-button>
				</div>
			</div>
		</div>
	</div>
</template>

<script setup lang="ts">
import { ref, reactive, computed } from 'vue'
import { useRouter } from 'vue-router'
import { useMainStore } from '@/store'

const mainStore = useMainStore()
const router = useRouter()

const ruleFormRef = ref<any>(null)

const ruleForm = reactive({
  loginName: '13800000000',
  password: '123456'
})

const formColumns = computed(() => {
  return [
    {
      prop: 'loginName',
      el: 'input',
      labelWidth: '0px',
      span: 22,
      offset: 1,
      placeholder: '请输入手机号',
      prefixIcon: 'iconfont icon-shouji',
      rules: {
        required: true,
        trigger: 'blur',
        validator: (rule: any, value: string, callback: Function) => {
          if (value === '') {
            callback(new Error('请输入手机号'))
          } else {
            const reg = /^[1][3,4,5,7,8][0-9]{9}$/
            if (!reg.test(value)) {
              callback(new Error('手机号格式数据有误'))
            } else {
              callback()
            }
          }
        }
      }
    },
    {
      prop: 'password',
      el: 'input',
      type: 'password',
      labelWidth: '0px',
      span: 22,
      offset: 1,
      placeholder: '请输入密码',
      prefixIcon: 'iconfont icon-suo',
      showPassword: true,
      rules: {
        required: true,
        message: '请输入密码',
        trigger: 'blur'
      }
    },
    {
      prop: 'btn',
      labelWidth: '0px',
      span: 24
    }
  ]
})

function submitForm () {
  ruleFormRef.value?.validate().then((res: any) => {
    if (ruleForm.loginName === '13800000000' && ruleForm.password === '123456') {
      mainStore.login()
      router.push('/')
    }
  })
}
</script>

<style lang="scss" scoped>
	.login-wrap {
		position: relative;
		width: 100%;
		height: 100%;
		display: flex;
		background: url(@/assets/Login/background.png);
		background-size: cover;
		justify-content: center;
		align-items: center;
		.continer {
			width: 1600px;
			height: 773px;
			border-radius: var(--radius-sm);
			box-shadow: var(--shadow-float);
			z-index: 1;
			display: flex;
			.ms-logo {
				width: 952px;
				height: 773px;
				background: url(@/assets/Login/person.jpg);
				background-size: cover;
				justify-content: center;
			}
			.ms-login {
				border-radius: var(--radius-md);
				flex: 1;
				display: flex;
				justify-content: center;
				align-items: center;
				background-color: var(--surface-card);
				.login-frame {
					text-align: center;
					width: 450px;
					height: 384px;
					.ms-title {
						margin-top: var(--space-4);
						margin-bottom: var(--space-6);
						img {
							width: 170px;
							height: 55px;
						}
					}
				}
			}
		}

		:deep(.el-input--medium .el-input__inner) {
			height: 50px;
			line-height: 50px;
		}
		:deep(.el-button) {
			width: 90%;
			// 登录按钮胶囊形，特殊形状圆角有意保留非档值
			border-radius: 12px;
			padding: var(--space-5);
			box-sizing: border-box;
			font-size: var(--font-lg);
			background: var(--brand);
			border-color: var(--brand);
		}
		.btn-text {
			margin-left: var(--space-3);
		}

		:deep(.el-input--medium .el-input__icon) {
			line-height: 50px;
		}
	}
</style>
