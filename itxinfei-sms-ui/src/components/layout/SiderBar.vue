<template>
  <div class="sider-bar" :class="[ !isCollapse ? 'scole-bar': 'bar' ]">
    <el-menu :default-active="String(route.meta.id)" :collapse="isCollapse" unique-opened>
      <div class="logoTitle">
        <img src="@/assets/title_logo.png" alt="" @click='goto()' />
      </div>
      <template v-for="obj in menuList" :key="String(obj.id)">
        <el-submenu :index="String(obj.id)" v-if='obj.children&&obj.children.length'>
            <template #title>
              <div @click="goto(obj)">
                <component :is="menuIcon(obj.icon)" class="menuicon" />
                <span >{{obj.title}}</span>
              </div>
            </template>
          <el-menu-item-group>
            <template v-for='item in obj.children' :key='String(item.id)'>
              <el-submenu :index="String(item.id)" v-if='item.children&&item.children.length'>
                  <template #title>
                    <div @click="goto(obj)">
                      <component :is="menuIcon(item.icon)" class="menuicon" v-if="item.icon" />
                      <span >{{obj.title}}</span>
                    </div>
                  </template>
                <el-menu-item  @click="goto(child)" :index="String(child.id)" v-for="child in item.children" :key='String(child.id)'>
                  <component :is="menuIcon(child.icon)" class="menuicon" v-if="child.icon" />
                  <span>{{child.title}}</span>
                </el-menu-item>
              </el-submenu>
              <el-menu-item   @click="goto(item)"  :index="String(item.id)" :key='String(item.id)' v-else>
                <template #title>
                  <component :is="menuIcon(item.icon)" class="menuicon" v-if="item.icon" />
                  <span>{{item.title}}</span>
                </template>
              </el-menu-item>
          </template>
        </el-menu-item-group>
      </el-submenu>
      <el-menu-item @click="goto(obj)"   :index="String(obj.id)" v-else :key="String(obj.id)">
        <template #title>
          <component :is="menuIcon(obj.icon)" class="menuicon" />
          <span>{{obj.title}}</span>
        </template>
      </el-menu-item>
    </template>
  </el-menu>
  <div class="user-info">
    <UserInfo />
  </div>

  <!-- 月牙部分 -->
  <div class="menu-space"></div>
</div>
</template>

<script setup lang="ts">
import { useRoute, useRouter } from 'vue-router'
import UserInfo from './UserInfo.vue'
import { menuIcon } from '@/router/layzLoading'

defineProps<{
  isCollapse: boolean
  menuList: any[]
}>()

const route = useRoute()
const router = useRouter()

// 菜单点击跳转：无参数回到首页，component 存在时拼上 / 前缀路由
function goto (routeItem?: any) {
  if (!routeItem) {
    router.push('/')
    return
  }
  if (routeItem.component) {
    if (!routeItem.path.startsWith('/')) routeItem.path = '/' + routeItem.path
    router.push(routeItem.path)
  }
}
</script>

<style lang="scss" scoped>
  .sider-bar {
    position: relative;
    min-height: 900px;
	}
	.scole-bar {
		transition: all 1s ease-in;
    min-width: 200px;
    width: 200px;
	}
  .logoTitle {
    margin-top: var(--space-6);
    margin-bottom: var(--space-6);
    img {
      display: block;
      width: 61px;
      height: 73px;
      text-align: center;
      margin: 0 auto;
      cursor: pointer;
    }
  }
	.bar {
		transition: all 1s ease-in;
	}
  .user-info {
    position: absolute;
    bottom: 30px;
    left: 0;
    width: 85%;
  }
  .menu-space {
    width: 30px;
    height: 100%;
    background-color: var(--fill-hover);
    position: absolute;
    right: 0;
    top: 0;
    z-index: 10;
    border-top-left-radius: 40px;
    border-bottom-left-radius: 40px;
  }

  .el-menu-item, .el-submenu__title {
    height: 34px;
    line-height: 34px;
    position: relative;
    box-sizing: border-box;
    white-space: nowrap;
    list-style: none;
  }
</style>
