import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { mainMenu } from '@/router/menu'
import router from '@/router'
import Cookies from 'js-cookie'
import { formatMenus, getRouters } from '@/router/layzLoading'
// 别名避免与本 store 的 menuList ref 同名遮蔽（原写法会调用到 ref 导致运行时报错）
import { menuList as fetchMenuList } from '@/api/menuList'
import api from '@/api'

// 原 Vuex store 的 Pinia 化迁移：state 字段全部平铺为 ref，
// mutations → 直接对 ref 赋值，actions → 普通函数，getters → computed
export const useMainStore = defineStore('main', () => {
  const loading = ref(false)
  const windowSize = ref<{ width: number; height: number } | null>(null)
  // 会话令牌存 Cookie（后端 SessionHolder 读取该 Cookie 或 Authorization 请求头）
  const TOKEN_COOKIE = 'sessionToken'
  const token = ref<string | undefined>(Cookies.get(TOKEN_COOKIE))
  const isCollapse = ref(false)
  const menuList = ref<any[]>([])
  const mainMenuRef = ref(mainMenu)
  const initRoute = ref<null | any>(sessionStorage.initRoute ? JSON.parse(sessionStorage.initRoute) : null)
  const systemInfo = ref<{
    systemId: string
    sysName: string
    layzLoading: Function
  } | null>(null)
  const userInfo = ref<{} | any>({
    avatar: 'https://timgsa.baidu.com/timg?image&quality=80&size=b9999_10000&sec=1597897293647&di=af96aadb216731fb3aef30fdb2714ea8&imgtype=0&src=http%3A%2F%2Fc-ssl.duitang.com%2Fuploads%2Fitem%2F201910%2F23%2F20191023165146_VdXQi.thumb.400_0.jpeg',
    userName: 'Jackie Chan'
  })
  const toggleLogout = ref(false)

  const breadcrumbList = computed(() => {
    const arr: any[] = []
    const route = router.currentRoute.value
    menuList.value.some(function isHas(obj: any) {
      if (obj.id === route.meta?.id) {
        arr.unshift(obj)
        return true
      } else if (obj.children && obj.children.length && obj.children.some(isHas)) {
        arr.unshift(obj)
        return true
      } else {
        return false
      }
    })
    return arr
  })

  const setMenuList = (list: any[]) => {
    menuList.value = list
  }
  const setLoading = (v: boolean) => {
    loading.value = v
  }
  const setToken = (t: string | undefined) => {
    token.value = t
    if (t) {
      Cookies.set(TOKEN_COOKIE, t)
    } else {
      Cookies.remove(TOKEN_COOKIE)
    }
  }
  const setIsCollapse = (v: boolean) => {
    isCollapse.value = v
  }
  const setSize = (size: { width: number; height: number } | null) => {
    if (size && size.width) {
      isCollapse.value = size.width < 768
    }
    windowSize.value = size
  }
  const setIntRoute = (r: any = null) => {
    if (r) sessionStorage.setItem('initRoute', JSON.stringify(r))
    else sessionStorage.removeItem('initRoute')
    initRoute.value = r
  }
  const setLogout = (v: boolean) => {
    toggleLogout.value = v
  }

  // 原 store.actions.menuListForMessage
  const menuListForMessage = async (): Promise<void> => {
    const res: any = await fetchMenuList()
    if (res && res.length) {
      const arr: any[] = formatMenus(res)
      setMenuList(arr)
      const routes = getRouters(arr)
      const root = mainMenuRef.value[0] as any
      if (root.children) {
        root.children.push(...routes)
        router.removeRoute(root.path)
        router.addRoute(root)
      }
      // 通配兜底：mainMenu 里的 '*' 从未被注册，未匹配路径此前无 404 可去
      if (!router.getRoutes().some((r: any) => r.path === '/:pathMatch(.*)*')) {
        router.addRoute({ path: '/:pathMatch(.*)*', redirect: '/404' })
      }
      // 必须先等首次导航结束再读当前位置：App.vue onMounted 拉菜单时 currentRoute
      // 仍是 START_LOCATION（matched 为空），否则会把 /403、/404 等深链误弹回首页
      await router.isReady()
      const cur = router.currentRoute.value
      // 真实路由匹配判定：排除末尾的 404 通配，避免未知路径被误判为「已匹配」
      const hasRealMatch = (path: string) =>
        router.resolve(path).matched.some((r: any) => r.path !== '/:pathMatch(.*)*')
      // 不再无条件跳首页：整页刷新 / 深度链接（含 /403、/404、/login）留在原路径，
      // 登录后的跳转由 Login.vue 的 submitForm 负责
      if (initRoute.value) {
        router.replace(initRoute.value).catch(() => {})
      } else if (!hasRealMatch(cur.path)) {
        // 无任何路由可匹配（未知路径）：去 404，而不是弹回首页
        router.replace('/404').catch(() => {})
      } else if (cur.matched.length === 0) {
        // 首次导航早于动态菜单注入完成，重新解析一次即可落到首页等动态路由
        router.replace(cur.fullPath).catch(() => {})
      }
      setIntRoute()
    } else {
      throw new Error('没有权限访问')
    }
  }

  // 登录：调用真实接口换取会话令牌，成功后加载动态菜单
  const login = async (loginName: string, password: string) => {
    const res: any = await api.login({ loginName, password })
    setToken(res?.token)
    await menuListForMessage()
  }

  // 登出：清理本地会话并回到登录页
  const logout = () => {
    setLogout(false)
    setToken(undefined)
    router.push('/login').catch(() => {})
  }

  return {
    loading,
    windowSize,
    token,
    isCollapse,
    menuList,
    initRoute,
    systemInfo,
    userInfo,
    toggleLogout,
    breadcrumbList,
    setMenuList,
    setLoading,
    setToken,
    setIsCollapse,
    setSize,
    setIntRoute,
    setLogout,
    menuListForMessage,
    login,
    logout,
    api
  }
})
