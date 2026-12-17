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
                <i class='menuicon iconfont' :class="obj.icon||'el-icon-menu'"> &nbsp;</i>
                <span >{{obj.title}}</span>
              </div>
            </template>
          <el-menu-item-group>
            <template v-for='item in obj.children' :key='String(item.id)'>
              <el-submenu :index="String(item.id)" v-if='item.children&&item.children.length'>
                  <template #title>
                    <div @click="goto(obj)">
                      <i class='menuicon iconfont' :class="item.icon" v-if="item.icon">&nbsp;</i>
                      <span >{{obj.title}}</span>
                    </div>
                  </template>
                <el-menu-item  @click="goto(child)" :index="String(child.id)" v-for="child in item.children" :key='String(child.id)'>
                  <i class='menuicon iconfont' :class="child.icon" v-if="child.icon">&nbsp;</i>
                  <span>{{child.title}}</span>
                </el-menu-item>
              </el-submenu>
              <el-menu-item   @click="goto(item)"  :index="String(item.id)" :key='String(item.id)' v-else>
                <template #title>
                  <i class='menuicon iconfont' :class="item.icon" v-if="item.icon">&nbsp;</i>
                  <span>{{item.title}}</span>
                </template>
              </el-menu-item>
          </template>
        </el-menu-item-group>
      </el-submenu>
      <el-menu-item @click="goto(obj)"   :index="String(obj.id)" v-else :key="String(obj.id)">
        <template #title>
          <i class='menuicon iconfont' :class="obj.icon||'el-icon-menu'">&nbsp;</i>
          <span>{{obj.title}}</span>
        </template>
      </el-menu-item>
    </template>
    <!-- <el-menu-item class="go-auth" index="权限系统">
      <i class="el-icon-s-promotion" style="color: #fff;"></i>
      <el-tooltip content="点击前往权限系统" placement="top" effect="light">
        <el-link href="http://68.79.7.219:8080/#/login" target="_blank" class="link-a" :underline="false">权限系统</el-link>
      </el-tooltip>
    </el-menu-item> -->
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

function getClick () {
  // TODO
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
    // position: relative;
    // background: url(../../assets/2.png) no-repeat;
    // background-size: contain;
    // height: 100%;
  // z-index: 9;
	}
  .logoTitle {
    margin-top:27px;
    margin-bottom:34px;
    img {
      width:61px;
      height:73px;
      text-align:center;
      margin-left:50px;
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
    background-color: #f5f5f5;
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


  .go-auth {
    width: 100%;
    position: absolute;
    bottom: -10%;
    left: -7px;
    margin-left: 6px;
    .link-a {
      color: #fff;
      margin-right: 60px;
    }
  }
</style>
