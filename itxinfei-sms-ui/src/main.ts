/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：应用入口（Vue3：createApp + pinia + element-plus 全量注册）
 */
import { createApp } from 'vue'
import { createPinia } from 'pinia'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
// Element Plus 品牌 token 桥（--el-* 变量 → 项目 token）
import './theme/lib-bridge.css'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'
import App from './App.vue'
import router from './router'
import Vcomp from '@/components/common'
import api from '@/api'
import Cookies from 'js-cookie'

const app = createApp(App)
const pinia = createPinia()

app.use(pinia)
app.use(ElementPlus)
// 原 Vue.use(mcommon)：mcommon 仅 Vue2 兼容，m-form 由项目内 MForm 组件替代
app.use(Vcomp)

// 保留 $api 注入方式：46 个页面大量使用 this.$api，原样兼容最小化改动
app.config.globalProperties.$api = api

app.use(router)

router.beforeEach((to, _from, next) => {
  NProgress.start()
  if (Cookies.get('sessionToken')) {
    next()
  } else {
    if (!to.meta.notNeedAuth) next('/login')
    else next()
  }
})
router.afterEach(() => {
  NProgress.done()
})

app.mount('#app')
