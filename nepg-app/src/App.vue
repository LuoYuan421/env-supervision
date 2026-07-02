<template>
  <router-view />
</template>

<script setup>
import axios from 'axios'
import { provide } from 'vue'

axios.defaults.baseURL = 'http://localhost:8080'
provide('axios', axios)
</script>

<style>
* { margin: 0; padding: 0; box-sizing: border-box; }
html, body, #app { height: 100%; font-family: 'Microsoft YaHei', sans-serif; background: #f5f7fa; }
</style>
