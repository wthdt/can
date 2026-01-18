<template>
  <el-card>
    <template #header>
      <div class="card-header">
        <span>Hello World</span>
        <el-button type="primary" @click="fetchGreeting">Call API</el-button>
      </div>
    </template>
    <p>{{ message }}</p>
  </el-card>
</template>

<script setup>
import { ref } from "vue";
import { get } from "../api/api";

const message = ref("Welcome to the Vue 3 + Vite SPA.");

const fetchGreeting = async () => {
  const data = await get("/api/greeting");
  message.value = data ?? "No response from API.";
};
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 16px;
}
</style>
