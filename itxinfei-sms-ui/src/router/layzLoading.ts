export const formatMenus = (arr: any[]) => {
  return arr.map(function f (obj: any) {
    return {
      path: obj.menuUrl,
      component: obj.component,
      icon: obj.icon,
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
