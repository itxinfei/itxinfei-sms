<template>
  <div class="ChangePassword">
    <el-dialog :title="title" v-model="dialogModel" :before-close="closeDialog" :close-on-click-modal="false" :show-close="true" width="660px" top="22vh" :modal-append-to-body="false" class="dia-changpass">
      <m-form :formData="formData" :columns="formColumns" ref="mformRef" />
      <template #footer>
        <div class="footer-btn">
          <el-button @click="closeDialog" class="btn-sty">取消</el-button>
          <el-button type="primary" class="btn-sty" @click="updatePassWord">确认</el-button>
        </div>
      </template>
    </el-dialog>
    <!-- 修改成功弹框 -->
    <ChangePassSuccInfo title="" :dialogChangeShow="dialogChangeShow" @closeChangeDialog="closeChangeDialog" class="edit-success">
      <span class="succ-text">{{ changeSuccContent }}</span>
    </ChangePassSuccInfo>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed } from 'vue'
import { useMainStore } from '@/store'
import ChangePassSuccInfo from './ChangePassSuccInfo.vue'

const props = defineProps<{
  title: string
  dialogShow: boolean
}>()

const emit = defineEmits<{
  (e: 'closeDialog'): void
}>()

// el-dialog v-model 不能直接绑 prop，computed 中转
const dialogModel = computed({
  get: () => props.dialogShow,
  set: () => emit('closeDialog')
})

const mainStore = useMainStore()

// 密码表单数据
const formData = reactive({
  oldPaw: '',
  newPaw: '',
  confirmNewPaw: ''
})

const changeSuccContent = ref('修改成功')
const dialogChangeShow = ref(false)

// m-form 组件实例（validate/resetFields/validateField 直接取组件实例调用）
const mformRef = ref<any>(null)

// 表单列定义：旧密码 / 新密码 / 确认密码
const formColumns = computed(() => [
  {
    label: '旧密码：',
    prop: 'oldPaw',
    span: 22,
    el: 'input',
    type: 'password',
    'auto-complete': 'off',
    placeholder: '限制输入6-12位',
    rules: {
      required: true,
      trigger: 'blur',
      validator: (rule: any, value: string, callback: Function) => {
        if (value === '') {
          callback(new Error('请输入旧密码'))
        } else {
          if (formData.confirmNewPaw) {
            mformRef.value.validateField('confirmNewPaw')
          }
          callback()
        }
      }
    }
  },
  {
    label: '新密码：',
    prop: 'newPaw',
    span: 22,
    el: 'input',
    type: 'password',
    placeholder: '限制输入6-12位',
    rules: {
      required: true,
      trigger: 'blur',
      validator: (rule: any, value: string, callback: Function) => {
        if (value === '') {
          callback(new Error('请输入新密码'))
        } else {
          if (formData.confirmNewPaw !== '') {
            mformRef.value.validateField('confirmNewPaw')
          }
          callback()
        }
      }
    }
  },
  {
    label: '确认密码：',
    prop: 'confirmNewPaw',
    span: 22,
    el: 'input',
    type: 'password',
    placeholder: '限制输入6-12位',
    rules: {
      required: true,
      trigger: 'blur',
      validator: (rule: any, value: string, callback: Function) => {
        if (value === '') {
          callback(new Error('请再次输入密码'))
        } else if (value !== formData.newPaw) {
          callback(new Error('两次输入密码不一致!'))
        } else if (value === formData.oldPaw) {
          callback(new Error('新密码与旧密码不能一致!'))
        } else {
          callback()
        }
      }
    }
  }
])

function closeDialog () {
  resetForm()
  emit('closeDialog')
  mainStore.setLogout(false)
}

function closeChangeDialog () {
  dialogChangeShow.value = false
}

function resetForm () {
  mformRef.value.resetFields()
}

function updatePassWord () {
  mformRef.value.validate().then((value: boolean) => {
    if (value) {
      // TODO
      dialogChangeShow.value = true
      emit('closeDialog')
      mainStore.setLogout(false)
      resetForm()
    }
  })
}
</script>

<style lang="scss" scoped>
  .ChangePassword {
    :deep(.el-dialog) {
      border-radius: var(--radius-sm);
    }
    :deep(.el-dialog__title) {
      font-size: var(--font-lg);
      font-family: var(--font-sans);
      font-weight: 600;
      text-align: left;
      color: var(--text-title);
      line-height: 22px;
    }

    // 文本域高度：组件内元素只能穿透改，去掉原先的 !important
    :deep(.el-textarea__inner) {
      height: 134px;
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

    .succ-text {
      font-size: var(--font-xl);
      color: var(--text-title);
      font-weight: 400;
    }
  }
</style>
