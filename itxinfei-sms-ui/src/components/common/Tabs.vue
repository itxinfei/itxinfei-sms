<template>
  <div class="Tabs">
    <ul>
      <li class="li-tab" v-for="(item, index) in tabsParam" :key="index" @click="toggleTabs(index)" :class="{ active: index === nowIndex }">
        {{ item }}
        <span></span>
      </li>
    </ul>
  </div>
</template>

<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：顶部 Tab 组件（原 vue-property-decorator 类组件 → script setup）
 */
import { ref } from 'vue'

const props = withDefaults(defineProps<{
  tabsParam: string[]
  type?: string
}>(), {
  type: ''
})

const emit = defineEmits<{
  (e: 'toggleTabs', index: number): void
}>()

const nowIndex = ref(props.type === '营销' ? 1 : 0)

const toggleTabs = (index: number) => {
  nowIndex.value = index
  emit('toggleTabs', index)
}
</script>

<style lang="scss" scoped>
.Tabs {
  width: 100%;
  height: 48px;
  line-height: 48px;
  background-color: #fff;
  margin-bottom: 20px;
  border-radius: 10px;
  box-sizing: border-box;
  ul {
    height: 18px;
    line-height: 48px;
    padding: 0;
    display: flex;
    text-align: center;
    margin: 0;
    margin-left: 28px;
    li {
      position: relative;
      font-size: 16px;
      cursor: pointer;
      display: inline-block;
      text-align: center;
      color: #999999;
      margin-bottom: -20px;
      margin-left: 40px;
    }
    li:first-child {
      margin-left: 0;
    }
    li:last-child {
      margin-left: 40px;
    }
  }
  .active {
    color: #333333;
    border-radius: 1px;
    span {
      position: absolute;
      left: 50%;
      bottom: 2%;
      transform: translateX(-50%);
      display: block;
      width: 20px;
      height: 2px;
      background-color: rgba(11,178,144,1);
      text-align: center;
    }
  }
}
</style>
