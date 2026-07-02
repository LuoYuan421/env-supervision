<template>
  <el-container class="layout">
    <el-header class="header">
      <span>东软环保公众监督系统 - 管理员端</span>
      <el-button type="primary" plain @click="logout">退出登录</el-button>
    </el-header>
    <el-main>
      <el-card>
        <h2>系统管理员首页</h2>
        <p>下节课实现后台首页布局。</p>
      </el-card>
    </el-main>
  </el-container>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { removeSessionStorage } from '../common.js'

const router = useRouter()

const logout = () => {
  removeSessionStorage('admins')
  router.push('/login')
}
</script>

<style scoped>
.layout {
  min-height: 100%;
}
.header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background-color: #fff;
  border-bottom: 1px solid #dcdfe6;
  color: #303133;
  font-size: 18px;
  font-weight: 700;
}
</style>
