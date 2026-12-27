<template>
  <div class="Logout">
    <ul class="logout-ul" >
      <li @click.stop="changePassWord">
        <img src="@/assets/Logout/password.png" alt="" />
        <span>修改密码</span>
      </li>
      <li @click.stop="goLogin">
        <img src="@/assets/Logout/logout.png" alt="" />
        <span>退出登录</span>
      </li>
      <li>
        <Lock class="perm-icon" />
        <el-link href="http://68.79.7.219:8080/#/login" target="_blank" class="link-a" :underline="false">权限系统</el-link>
      </li>
    </ul>
  </div>
</template>

<script setup lang="ts">
import { Lock } from '@element-plus/icons-vue'

const emit = defineEmits<{
  (e: 'sendLogout', data: string): void
}>()

// 修改密码、下拉项动作统一通过 sendLogout 事件上抛
function changePassWord () {
  // TODO
  emit('sendLogout', '修改密码')
}

function goLogin () {
  // TODO
  emit('sendLogout', '退出登录')
}
</script>

<style lang="scss" scoped>
  .Logout {
    position: absolute;
    right: -50px;
    top: -80px;
    z-index: 100;
    width: 104px;
    height: 115px;
    background-color: var(--surface-card);
    border-radius: var(--radius-sm);
    .logout-ul {
      margin: 0;
      padding: 0;
      list-style: none;
      height: 60px;
      margin-top: var(--space-3);
      li {
        box-sizing: border-box;
        line-height: 30px;
        cursor: pointer;
        width: 100%;
        height: 30px;
        text-align: center;
        img {
          display: inline-block;
          line-height: 42px;
          vertical-align: middle;
          width: 14px;
          height: 14px;
        }
        span {
          height: 30px;
          line-height: 30px;
          display: inline-block;
          margin-left: var(--space-2);
          font-size: var(--font-xs);
          font-family: var(--font-sans);
          font-weight: 400;
          color: var(--text-body);
        }
        .perm-icon {
          color: var(--brand);
        }
        .link-a {
          color: var(--text-body);
          font-size: var(--font-xs);
          margin-left: var(--space-2);
        }
      }
      li:hover {
        background: var(--brand-tint);
        // 下拉项悬停为胶囊形，特殊形状圆角有意保留非档值
        border-radius: 20px;
      }
    }
  }
</style>
