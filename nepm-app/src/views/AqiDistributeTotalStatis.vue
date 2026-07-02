<template>
  <el-card>
    <h2>AQI 指数分布统计</h2>
    <el-table :data="tableData" border stripe style="margin-top: 20px">
      <el-table-column prop="name" label="AQI等级" />
      <el-table-column prop="value" label="反馈数量" />
    </el-table>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { inject } from 'vue'
const axios = inject('axios')
const tableData = ref([])
onMounted(() => {
  axios.get('/statistics/countByEstimatedGrade').then(res => { tableData.value = res.data || [] }).catch(e => console.log(e))
})
</script>
