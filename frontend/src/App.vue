<template>
  <el-container class="app-shell">
    <el-header class="app-header">Spring Can Frontend</el-header>
    <el-main class="app-main">
      <router-view />
    </el-main>
  </el-container>
</template>

<script setup>
</script>

<style scoped>
.app-shell {
  min-height: 100vh;
}

.app-header {
  display: flex;
  align-items: center;
  font-size: 18px;
  font-weight: 600;
}

.app-main {
  padding: 24px;
}
</style>
