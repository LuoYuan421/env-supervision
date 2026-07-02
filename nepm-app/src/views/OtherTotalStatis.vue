<template>
  <div>
    <el-breadcrumb style="margin-bottom: 16px">
      <el-breadcrumb-item>统计数据管理</el-breadcrumb-item>
      <el-breadcrumb-item>其它数据统计</el-breadcrumb-item>
    </el-breadcrumb>

    <el-descriptions
      class="margin-top"
      title="其它数据统计"
      :column="1"
      border
      style="margin-top: 20px; width: 50%"
    >
      <el-descriptions-item label="空气质量检测总数量">
        {{ aqiCount }}
      </el-descriptions-item>
      <el-descriptions-item label="空气质量检测良好数量">
        {{ aqiGoodCount }}
      </el-descriptions-item>
      <el-descriptions-item label="省网格覆盖率">
        {{ provinceCoverage }}%
      </el-descriptions-item>
      <el-descriptions-item label="大城市网格覆盖率">
        {{ cityCoverage }}%
      </el-descriptions-item>
    </el-descriptions>
  </div>
</template>

<script setup>
import { inject, ref, onMounted } from 'vue'
const axios = inject('axios')
const aqiCount = ref(0)
const aqiGoodCount = ref(0)
const provinceCoverage = ref(0)
const cityCoverage = ref(0)

onMounted(() => {
  axios.post('/statistics/getAqiCount').then(res => { aqiCount.value = res.data }).catch(e => console.log(e))
  axios.post('/statistics/getAqiGoodCount').then(res => { aqiGoodCount.value = res.data }).catch(e => console.log(e))
  axios.post('/statistics/getProvinceCoverage').then(res => { provinceCoverage.value = res.data }).catch(e => console.log(e))
  axios.post('/statistics/getCityCoverage').then(res => { cityCoverage.value = res.data }).catch(e => console.log(e))
})
</script>
