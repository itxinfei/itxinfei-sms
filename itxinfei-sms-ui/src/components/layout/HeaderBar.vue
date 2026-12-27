<template>
  <div class="layout-header">
    <slot name="icon" >
      <Fold class="collapse-btn" :class="mainStore.isCollapse ? 'rote90' : ''" @click="toggleClick" />
    </slot>
    <slot></slot>
  </div>
</template>

<script setup lang="ts">
import { useMainStore } from '@/store'
import { Fold } from '@element-plus/icons-vue'

const mainStore = useMainStore()

const emit = defineEmits<{
  (e: 'toggleClick'): void
}>()

function toggleClick () {
  emit('toggleClick')
}
</script>

<style lang="scss">
  .layout-header {
    min-height: 57px;
    width: 100%;
    background: var(--brand);
    display: flex;
    align-items: center;
    padding: 0 var(--space-5);
    justify-content: space-between;
    box-sizing: border-box;
    box-shadow: var(--shadow-float);
    color: var(--text-inverse);
    .collapse-btn {
      cursor: pointer;
      transition: all 1s ease;
      font-size: var(--font-base);
    }
    .rote90 {
      transition: all 1s ease;
      transform: rotateZ(-90deg);
    }
  }
</style>
