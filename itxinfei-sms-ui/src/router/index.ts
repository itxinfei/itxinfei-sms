import { createRouter, createWebHistory } from 'vue-router'
import Cookies from 'js-cookie'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'

// Vue Router 3 → 5：new VueRouter → createRouter + createWebHistory
const routes = [
  {
    path: '/login',
    component: () => import('@/pages/Login.vue'),
    meta: { notNeedAuth: true }
  },
  {
    path: '/403',
    component: () => import('@/pages/error/403.vue'),
    meta: { notNeedAuth: true }
  },
  {
    path: '/404',
    component: () => import('@/pages/error/404.vue'),
    meta: { notNeedAuth: true }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// push 报错不中断导航（原 Vue Router 3 里 prototype.push 的 catch 兜底）
router.push = ((originalPush: any) =>
  function push (this: any, location: any) {
    return originalPush.call(this, location).catch((err: any) => err)
  })(router.push) as any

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

export default router
