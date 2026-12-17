// common 组件全局注册（Vue3：Vue.use(Vcomp) → app.use(Vcomp) install(app)）
import type { App } from 'vue'
import Tabs from './Tabs.vue'
import UploadBtn from './UploadBtn.vue'
import ToastDialog from './ToastDialog.vue'
import MForm from './MForm'
import MTable from './MTable'

// 模板里的 kebab-case 标签名与组件 name 一一对应
const components: Record<string, any> = {
  Tabs,
  UploadBtn,
  ToastDialog,
  MForm,
  MTable
}

const install = (app: App) => {
  if (install.installed) return
  app.component('Tabs', Tabs)
  app.component('UploadBtn', UploadBtn)
  app.component('ToastDialog', ToastDialog)
  app.component('m-form', MForm)
  app.component('m-table', MTable)
  install.installed = true
}

install.installed = false

export default { install, ...components }
