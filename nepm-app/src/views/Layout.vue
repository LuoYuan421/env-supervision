<template>
  <el-container class="layout">
    <!-- 侧边栏 -->
    <el-aside width="220px" class="aside">
      <div class="logo">NEPS 管理端</div>
      <el-menu
        :default-active="activeMenu"
        router
        background-color="#304156"
        text-color="#bfcbd9"
        active-text-color="#409eff"
      >
        <el-menu-item index="/index/welcome">
          <el-icon><HomeFilled /></el-icon>
          <span>首页</span>
        </el-menu-item>
        <el-menu-item index="/index/feedbackList">
          <el-icon><List /></el-icon>
          <span>反馈列表</span>
        </el-menu-item>

        <!-- 统计数据管理菜单组 -->
        <el-sub-menu index="statis">
          <template #title>
            <el-icon><DataAnalysis /></el-icon>
            <span>统计数据管理</span>
          </template>
          <el-menu-item index="/index/provinceItemTotalStatis">省分组检查统计</el-menu-item>
          <el-menu-item index="/index/aqiDistributeTotalStatis">AQI 指数分布统计</el-menu-item>
          <el-menu-item index="/index/aqiTrendTotalStatis">AQI 指数趋势统计</el-menu-item>
          <el-menu-item index="/index/otherTotalStatis">其它数据统计</el-menu-item>
        </el-sub-menu>
      </el-menu>
    </el-aside>

    <!-- 右侧主体 -->
    <el-container>
      <!-- 顶栏 -->
      <el-header class="header">
        <span>东软环保公众监督系统 - 管理员端</span>
        <el-button type="primary" plain @click="logout">退出登录</el-button>
      </el-header>

      <!-- 内容区 -->
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { removeSessionStorage } from '../common.js'
import { HomeFilled, List, DataAnalysis } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()

const activeMenu = computed(() => route.path)

const logout = () => {
  removeSessionStorage('admins')
  router.push('/login')
}
</script>

<style scoped>
.layout {
  height: 100vh;
}
.aside {
  background-color: #304156;
  overflow-y: auto;
}
.logo {
  height: 60px;
  line-height: 60px;
  text-align: center;
  color: #fff;
  font-size: 18px;
  font-weight: 700;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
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
.main {
  background-color: #f0f2f5;
}
</style>
