<template>
  <el-card>
    <h2>省分组检查统计</h2>
    <el-table :data="tableData" border stripe style="margin-top: 20px">
      <el-table-column prop="name" label="省份" />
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
  axios.get('/statistics/countByProvince').then(res => { tableData.value = res.data || [] }).catch(e => console.log(e))
})
</script>
