// 历史菜单数据里的 icon 是 iconfont 类名，但全仓没有 iconfont 字体（styles/font.scss 为空且从未引用），
// 全部渲染成空白。统一映射为 Element Plus 内置 SVG 图标组件，未登记的类名回落 Menu。
import { HomeFilled, Message, Setting, DataLine, Menu } from '@element-plus/icons-vue'

const MENU_ICON_MAP: Record<string, any> = {
  'icon-shouye': HomeFilled,
  'icon-zhuye-copy': HomeFilled,
  'icon-duanxinfuwu': Message,
  'icon-yewutongji': DataLine,
  'icon-xitong': Setting
}

// 幂等：已经是组件（经 formatMenus 处理过）直接返回，字符串才查表
export const menuIcon = (name: any): any => {
  if (typeof name === 'string') return MENU_ICON_MAP[name] || Menu
  return name || Menu
}

export const formatMenus = (arr: any[]) => {
  return arr.map(function f (obj: any) {
    return {
      path: obj.menuUrl,
      component: obj.component,
      icon: menuIcon(obj.icon),
      title: obj.menuName,
      children: obj.childMenuInfos ? obj.childMenuInfos.map(f) : [],
      isRoute: obj.isRoute,
      id: obj.menuId
    }
  })
}

export const getRouters = (menu = [] as any): any[] => {
  const routers: any[] = []
  menu.forEach(function getr (obj: any) {
    obj.meta = {
      title: obj.menuName,
      id: obj.id
    }
    if (obj.component && Number(obj.isRoute) === 1) {
      // Vite 下动态 import 必须静态分析：import.meta.glob 预扫 pages 目录，
      // 组件名（component 字段）直接查表，缺失时返回 404 占位
      obj.component = lazyLoad(obj.component)
      routers.push(obj)
    }
    if (obj.children) obj.children.forEach(getr)
  })
  return routers
}

// Vue2 时代是 `() => import(`@/pages/${path}.vue`)`，Vite 不支持运行时变量，
// 改为 import.meta.glob 预收集全部页面组件后按名查表
const modules = import.meta.glob('@/pages/**/*.vue')

const lazyLoad = (name: string) => {
  const key = `/src/pages/${name.replace(/^\/?/, '')}.vue`
  const loader = modules[key]
  if (!loader) {
    // 组件缺失时给占位路由，避免 addRoute 抛错整个应用起不来
    return () => import('@/pages/error/404.vue')
  }
  return loader as () => Promise<any>
}
