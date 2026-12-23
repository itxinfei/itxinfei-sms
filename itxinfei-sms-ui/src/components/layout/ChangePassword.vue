<template>
  <div class="ChangePassword">
    <el-dialog :title="title" v-model="dialogModel" :before-close="closeDialog" :close-on-click-modal="false" :show-close="true" width="660px" top="22vh" :modal-append-to-body="false" class="dia-changpass">
      <m-form :formData="formData" :columns="formColumns" ref="mformRef" />
      <template #footer>
        <div style="text-align:center;">
          <el-button @click="closeDialog" style="margin-right:30px;padding: 10px 20px;">取消</el-button>
          <el-button type="primary" style="margin-bottom:20px;padding: 10px 20px;" @click="updatePassWord">确认</el-button>
        </div>
      </template>
    </el-dialog>
    <!-- 修改成功弹框 -->
    <ChangePassSuccInfo title="" :dialogChangeShow="dialogChangeShow" @closeChangeDialog="closeChangeDialog" class="edit-success">
      <span style="font-size: 20px;color: #333333;font-weight: 400;">{{ changeSuccContent }}</span>
    </ChangePassSuccInfo>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed } from 'vue'
import { useMainStore } from '@/store'
import ChangePassSuccInfo from './ChangePassSuccInfo.vue'

defineProps<{
  title: string
  dialogShow: boolean
}>()

const emit = defineEmits<{
  (e: 'closeDialog'): void
}>()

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
    prop: '确认密码',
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
      border-radius: 10px;
    }
    :deep(.el-dialog__title) {
      font-size: 16px;
      font-family: 'Noto Sans SC', PingFangSC, PingFangSC-Semibold;
      font-weight: 600;
      text-align: left;
      color: #333333;
      line-height: 22px;
    }
    :deep(.el-textarea__inner) {
      height: 134px!important;
    }
    :deep(.el-input__inner:focus) {
      border-color: rgba(11,178,144,1);
    }
    :deep(.el-textarea__inner:focus) {
      border-color: rgba(11,178,144,1);
    }

    :deep(.el-radio-group) {
      width: 100%;
    }
    // 单选框部分
    :deep(.el-radio__input.is-checked .el-radio__inner) {
      border-color: rgba(11,178,144,1);
      background: rgba(11,178,144,1);
    }
    :deep(.el-radio__input.is-checked+.el-radio__label) {
      color: rgba(11,178,144,1);
    }



    .dia-changpass {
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


  }
</style>
