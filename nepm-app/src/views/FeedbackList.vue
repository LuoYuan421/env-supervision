<template>
  <el-card>
    <template #header>
      <div class="card-header">
        <span>公众监督反馈列表</span>
      </div>
    </template>

    <!-- 搜索条件 -->
    <el-form :model="searchForm" inline>
      <el-form-item label="省份">
        <el-select v-model="searchForm.provinceId" placeholder="请选择" clearable @change="loadCityList">
          <el-option v-for="p in provinceList" :key="p.provinceId" :label="p.provinceName" :value="p.provinceId" />
        </el-select>
      </el-form-item>
      <el-form-item label="城市">
        <el-select v-model="searchForm.cityId" placeholder="请选择" clearable>
          <el-option v-for="c in cityList" :key="c.cityId" :label="c.cityName" :value="c.cityId" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态">
        <el-select v-model="searchForm.state" placeholder="请选择" clearable>
          <el-option label="待处理" :value="0" />
          <el-option label="处理中" :value="1" />
          <el-option label="已处理" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="search">查询</el-button>
      </el-form-item>
    </el-form>

    <!-- 表格 -->
    <el-table :data="tableData" border stripe v-loading="loading">
      <el-table-column prop="afId" label="编号" width="60" />
      <el-table-column prop="telId" label="联系电话" width="130" />
      <el-table-column prop="information" label="反馈描述" min-width="200" show-overflow-tooltip />
      <el-table-column prop="estimatedGrade" label="预估等级" width="80">
        <template #default="{ row }">
          <el-tag size="small">{{ gradeMap[row.estimatedGrade] || row.estimatedGrade }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="afDate" label="日期" width="100" />
      <el-table-column prop="state" label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="stateTag(row.state)" size="small">{{ stateMap[row.state] }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="viewDetail(row)">详情</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <el-pagination
      v-model:current-page="pageNum"
      v-model:page-size="pageSize"
      :page-sizes="[5, 10, 20]"
      :total="total"
      layout="total, sizes, prev, pager, next"
      style="margin-top: 20px; justify-content: flex-end"
      @size-change="loadData"
      @current-change="loadData"
    />
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { inject } from 'vue'

const router = useRouter()
const axios = inject('axios')

const gradeMap = { 1: '优', 2: '良', 3: '轻度污染', 4: '中度污染', 5: '重度污染', 6: '严重污染' }
const stateMap = { 0: '待处理', 1: '处理中', 2: '已处理' }
const stateTag = (s) => ({ 0: 'warning', 1: 'primary', 2: 'success' })[s]

const tableData = ref([])
const loading = ref(false)
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)

const searchForm = ref({ provinceId: null, cityId: null, state: null })
const provinceList = ref([])
const cityList = ref([])

const loadProvinceList = async () => {
  try {
    const res = await axios.get('/gridProvince/listAll')
    provinceList.value = res.data || []
  } catch (e) { console.log(e) }
}

const loadCityList = async () => {
  searchForm.value.cityId = null
  if (!searchForm.value.provinceId) { cityList.value = []; return }
  try {
    const res = await axios.get('/gridCity/listByProvinceId', { params: { provinceId: searchForm.value.provinceId } })
    cityList.value = res.data || []
  } catch (e) { console.log(e) }
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await axios.post('/aqiFeedback/listAqiFeedbackPage', {
      ...searchForm.value,
      pageNum: pageNum.value,
      maxPageNum: pageSize.value
    })
    tableData.value = res.data.list || []
    total.value = res.data.totalRow || 0
  } catch (e) { console.log(e) }
  finally { loading.value = false }
}

const search = () => {
  pageNum.value = 1
  loadData()
}

const viewDetail = (row) => {
  router.push({ path: '/index/dataDetails', query: { afId: row.afId } })
}

onMounted(() => {
  loadProvinceList()
  loadData()
})
</script>

<style scoped>
.card-header { font-size: 16px; font-weight: 600; }
</style>
