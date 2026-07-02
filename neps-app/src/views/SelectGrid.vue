<template>
  <div class="select-grid-container">
    <div class="page-header">
      <h2>选择所属网格</h2>
      <p>请选择您要负责的网格区域，确认后进入系统</p>
    </div>

    <!-- 省份选择 -->
    <div class="section">
      <h3 class="section-title">选择省份</h3>
      <el-select
        v-model="selectedProvince"
        placeholder="请选择省份"
        size="large"
        style="width: 100%"
        @change="onProvinceChange"
      >
        <el-option
          v-for="item in provinceList"
          :key="item.provinceId"
          :label="item.provinceName"
          :value="item.provinceId"
        />
      </el-select>
    </div>

    <!-- 城市选择 -->
    <div class="section" v-if="selectedProvince">
      <h3 class="section-title">选择城市</h3>
      <div class="grid-list">
        <div
          v-for="item in cityList"
          :key="item.cityId"
          class="grid-card"
          :class="{ active: selectedCity === item.cityId }"
          @click="selectedCity = item.cityId"
        >
          <div class="grid-card-name">{{ item.cityName }}</div>
        </div>
      </div>
      <div v-if="cityList.length === 0" class="empty-tip">
        该省份暂无城市数据
      </div>
    </div>

    <!-- 底部按钮 -->
    <div class="footer">
      <el-button
        type="primary"
        size="large"
        class="confirm-btn"
        :disabled="!selectedProvince || !selectedCity"
        @click="confirmGrid"
      >
        确认进入系统
      </el-button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios'
import { getSessionStorage, setSessionStorage } from '../utils/storage'

const router = useRouter()

const provinceList = ref([])
const cityList = ref([])
const selectedProvince = ref(null)
const selectedCity = ref(null)

// 检查是否已登录
onMounted(() => {
  const supervisor = getSessionStorage('supervisor')
  if (!supervisor) {
    ElMessage.warning('请先登录！')
    router.push('/login')
    return
  }
  loadProvinces()
})

const loadProvinces = async () => {
  try {
    const response = await axios.get('/gridProvince/listAll')
    provinceList.value = response.data || []
  } catch (error) {
    console.log(error)
    ElMessage.error('获取省份数据失败！')
  }
}

const onProvinceChange = async (provinceId) => {
  selectedCity.value = null
  try {
    const response = await axios.get('/gridCity/listByProvinceId', {
      params: { provinceId }
    })
    cityList.value = response.data || []
  } catch (error) {
    console.log(error)
    ElMessage.error('获取城市数据失败！')
  }
}

const confirmGrid = () => {
  setSessionStorage('selectedGrid', {
    provinceId: selectedProvince.value,
    cityId: selectedCity.value
  })
  ElMessage.success('网格选择成功！')
  router.push({
    path: '/selectAqi',
    query: {
      provinceId: selectedProvince.value,
      cityId: selectedCity.value
    }
  })
}
</script>

<style scoped>
.select-grid-container {
  min-height: 100vh;
  background: #f5f7fa;
  padding: 40px 20px;
  max-width: 600px;
  margin: 0 auto;
}

.page-header {
  text-align: center;
  margin-bottom: 40px;
}

.page-header h2 {
  font-size: 24px;
  color: #333;
  margin-bottom: 8px;
}

.page-header p {
  font-size: 14px;
  color: #999;
}

.section {
  margin-bottom: 32px;
}

.section-title {
  font-size: 16px;
  color: #333;
  margin-bottom: 12px;
  padding-left: 4px;
  border-left: 3px solid #409eff;
  padding-left: 10px;
}

.grid-list {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
}

.grid-card {
  background: #fff;
  border: 2px solid #e8e8e8;
  border-radius: 8px;
  padding: 20px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s;
}

.grid-card:hover {
  border-color: #409eff;
  box-shadow: 0 2px 8px rgba(64, 158, 255, 0.2);
}

.grid-card.active {
  border-color: #409eff;
  background: #ecf5ff;
}

.grid-card-name {
  font-size: 16px;
  color: #333;
  font-weight: 500;
}

.empty-tip {
  text-align: center;
  color: #999;
  padding: 20px;
}

.footer {
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  padding: 16px 20px;
  background: #fff;
  box-shadow: 0 -2px 8px rgba(0, 0, 0, 0.08);
}

.confirm-btn {
  width: 100%;
}
</style>
