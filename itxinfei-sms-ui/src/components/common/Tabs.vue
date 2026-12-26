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
  background-color: var(--surface-card);
  margin-bottom: var(--space-5);
  border-radius: var(--radius-sm);
  box-sizing: border-box;

  ul {
    display: flex;
    align-items: center;
    height: 48px;
    margin: 0;
    margin-left: var(--space-6);
    padding: 0;
    list-style: none;

    li {
      position: relative;
      margin-left: var(--space-6);
      font-size: var(--font-lg);
      color: var(--text-caption);
      cursor: pointer;

      &:first-child {
        margin-left: 0;
      }
    }
  }

  .active {
    color: var(--text-title);

    span {
      position: absolute;
      left: 50%;
      bottom: 2%;
      transform: translateX(-50%);
      display: block;
      width: 20px;
      height: 2px;
      background-color: var(--brand);
      text-align: center;
    }
  }
}
</style>
