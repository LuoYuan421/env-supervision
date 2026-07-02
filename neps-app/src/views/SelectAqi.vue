<template>
  <div class="wrapper">
    <div class="header-box">
      <header>
        <i class="el-icon-arrow-left" @click="goBack"></i>
        <p>选择 AQI</p>
        <i class="el-icon-menu" @click="toSelectGrid"></i>
      </header>
      <div class="top-ban"></div>
    </div>

    <!-- AQI等级表格 -->
    <table border="1">
      <tr v-for="aqi in aqiArr" :key="aqi.aqiId">
        <td>{{ aqi.chineseExplain }}</td>
        <td>{{ aqi.aqiExplain }}</td>
        <td>{{ aqi.healthImpact }}</td>
      </tr>
    </table>

    <!-- 预估等级选择 -->
    <div class="aqi-box">
      <h4>请预估当前空气质量指数等级：</h4>
      <ul>
        <li v-for="aqi in aqiArr" :key="aqi.aqiId" @click="aqiId = aqi.aqiId" :class="{ active: aqiId === aqi.aqiId }">
          <div :style="{ backgroundColor: aqi.color }">
            {{ aqi.chineseExplain }}
          </div>
          <input v-model="aqiId" type="radio" :value="aqi.aqiId" />
        </li>
      </ul>

      <h4>请填写反馈信息：</h4>
      <textarea
        v-model="information"
        placeholder="请填写反馈信息"
      ></textarea>

      <div class="btn" @click="add">提交</div>
    </div>
  </div>
</template>

<script setup>
import { ref, inject, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getCurDate, getCurTime, getSessionStorage } from '../utils/common'

const router = useRouter()
const route = useRoute()
const axios = inject('axios')

const aqiArr = ref([])
const aqiId = ref('')
const information = ref('')
const supervisor = getSessionStorage('supervisor')

// 初始化AQI等级列表数据
const init = async () => {
  try {
    const response = await axios.get('aqi/listAqiAll')
    aqiArr.value = response.data || []
    if (aqiArr.value.length > 0) {
      aqiId.value = aqiArr.value[0].aqiId
    }
  } catch (error) {
    console.log(error)
    alert('AQI 等级加载失败，请检查后端服务。')
  }
}

const add = async () => {
  if (information.value.trim() === '') {
    alert('反馈信息不能为空！')
    return
  }
  if (supervisor == null) {
    alert('登录状态已失效，请重新登录！')
    router.push('/login')
    return
  }
  if (!route.query.provinceId || !route.query.cityId) {
    alert('缺少省市地址信息，请重新选择！')
    router.push('/selectGrid')
    return
  }

  const param = {
    telId: supervisor.phone || supervisor.telId,
    provinceId: Number(route.query.provinceId),
    cityId: Number(route.query.cityId),
    address: route.query.address || '',
    information: information.value,
    estimatedGrade: Number(aqiId.value),
    afDate: getCurDate(),
    afTime: getCurTime(),
    state: 0
  }

  try {
    const response = await axios.post('aqiFeedback/saveAqiFeedback', param)
    if (response.data == 1) {
      alert('反馈提交成功！')
      router.push('/feedbackList')
    } else {
      alert('反馈提交失败！')
    }
  } catch (error) {
    console.log(error)
    alert('反馈提交失败，请检查后端服务。')
  }
}

const goBack = () => {
  router.back()
}

const toSelectGrid = () => {
  router.push('/selectGrid')
}

// 页面加载时初始化
onMounted(() => {
  if (!supervisor) {
    alert('请先登录！')
    router.push('/login')
    return
  }
  init()
})
</script>

<style scoped>
.wrapper {
  min-height: 100vh;
  background: #f5f7fa;
}

.header-box {
  position: sticky;
  top: 0;
  z-index: 100;
}

header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 12px 16px;
  background: #409eff;
  color: #fff;
  font-size: 16px;
}

header p {
  font-size: 18px;
  font-weight: 600;
}

header i {
  font-size: 22px;
  cursor: pointer;
  padding: 4px;
}

.top-ban {
  height: 4px;
  background: linear-gradient(to right, #409eff, #66b1ff);
}

table {
  width: 90%;
  margin: 30px auto 0;
  border-collapse: collapse;
  border-color: #e4e6e9;
  font-size: 14px;
  color: #444;
  font-weight: 700;
}

table tr td {
  box-sizing: border-box;
  padding: 8px;
  background-color: #f5f7fa;
}

table tr td:first-child {
  width: 60px;
  text-align: center;
}

table tr td:last-child {
  background-color: #fff;
  font-weight: 300;
  font-size: 13px;
}

.aqi-box {
  width: 90%;
  margin: 0 auto;
}

.aqi-box h4 {
  color: #444;
  margin: 24px 0 10px;
  font-size: 15px;
}

.aqi-box ul {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  list-style: none;
  padding: 0;
}

.aqi-box ul li {
  display: flex;
  align-items: center;
  margin-right: 12px;
  margin-bottom: 10px;
}

.aqi-box ul li div {
  box-sizing: border-box;
  padding: 4px 12px;
  font-size: 13px;
  font-weight: 700;
  border-radius: 6px;
  color: #fff;
  min-width: 40px;
  text-align: center;
}

.aqi-box ul li input {
  margin-left: 6px;
}

.aqi-box textarea {
  width: 100%;
  height: 100px;
  border: solid 1px #999;
  border-radius: 8px;
  box-sizing: border-box;
  padding: 10px;
  outline: none;
  font-size: 14px;
  resize: none;
}

.aqi-box textarea:focus {
  border-color: #409eff;
}

.btn {
  width: 80%;
  margin: 30px auto 50px;
  padding: 14px 0;
  background: #409eff;
  color: #fff;
  text-align: center;
  font-size: 16px;
  border-radius: 8px;
  cursor: pointer;
}

.btn:hover {
  background: #66b1ff;
}

.btn:active {
  background: #3a8ee6;
}
</style>
