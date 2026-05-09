<template>
  <div class="app">
    <header class="header">
      <h1>家具信息管理系统</h1>
    </header>
    <main class="container">
      <FurnitureManager />
    </main>
  </div>
</template>

<script setup>
import FurnitureManager from './components/FurnitureManager.vue'
</script>

<style scoped>
.app {
  width: 100%;
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}
</style>
