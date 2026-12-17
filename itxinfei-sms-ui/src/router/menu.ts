// mainMenu 结构不变：动态菜单由 store.menuListForMessage 往 children 注入后重新注册
export const mainMenu = [
  {
    path: '/',
    component: () => import('@/pages/Main.vue'),
    children: [
      {
        path: '/',
        component: () => import('@/pages/Index.vue'),
        meta: {
          title: '概况',
          id: '概况'
        }
      },
      // 历史记录
      {
        path: '/messageService/ChannelDeploy',
        component: () => import('@/pages/messageService/ChannelDeploy.vue'),
        meta: {
          title: '历史记录',
          id: '历史记录'
        }
      }
    ]
  },
  {
    path: '*',
    redirect: '/404'
  }
]
