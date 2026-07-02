<template>
  <div class="wrapper">
    <header>
      <i class="el-icon-arrow-left" @click="goBack" style="font-size: 20px; cursor: pointer;"></i>
      <h2>任务详情</h2>
      <span></span>
    </header>

    <el-card style="margin: 16px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="反馈编号">{{ detail.afId }}</el-descriptions-item>
        <el-descriptions-item label="联系电话">{{ detail.telId }}</el-descriptions-item>
        <el-descriptions-item label="反馈信息">{{ detail.information }}</el-descriptions-item>
        <el-descriptions-item label="预估等级">{{ detail.estimatedGrade }}</el-descriptions-item>
        <el-descriptions-item label="反馈日期">{{ detail.afDate }} {{ detail.afTime }}</el-descriptions-item>
      </el-descriptions>
    </el-card>

    <el-card style="margin: 16px">
      <template #header><span>实测数据提交</span></template>

      <el-form :model="form" label-width="100px">
        <el-form-item label="SO2 值">
          <el-input-number v-model="form.so2" :min="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="CO 值">
          <el-input-number v-model="form.co" :min="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="SPM 值">
          <el-input-number v-model="form.spm" :min="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="实测等级">
          <el-select v-model="form.actualGrade" placeholder="请选择" style="width: 100%">
            <el-option label="优" :value="1" />
            <el-option label="良" :value="2" />
            <el-option label="轻度污染" :value="3" />
            <el-option label="中度污染" :value="4" />
            <el-option label="重度污染" :value="5" />
            <el-option label="严重污染" :value="6" />
          </el-select>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" :rows="3" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitData" size="large" style="width: 100%">提交实测数据</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios'

const route = useRoute()
const router = useRouter()
const detail = ref({})

const form = reactive({
  so2: 0,
  co: 0,
  spm: 0,
  actualGrade: null,
  remark: ''
})

onMounted(async () => {
  try {
    const res = await axios.get('/aqiFeedback/getAqiFeedbackById', { params: { afId: Number(route.query.afId) } })
    const data = res.data || {}
    detail.value = {
      afId: data.afId,
      telId: data.telId,
      information: data.information,
      estimatedGrade: data.estimatedGrade,
      afDate: data.afDate,
      afTime: data.afTime,
      state: data.state
    }
  } catch (e) { console.log(e) }
})

const submitData = async () => {
  if (!form.actualGrade) {
    ElMessage.warning('请选择实测等级')
    return
  }
  try {
    await axios.post('/aqiFeedback/updateActualData', {
      afId: detail.value.afId,
      actualSo2: form.so2,
      actualCo: form.co,
      actualSpm: form.spm,
      actualGrade: form.actualGrade,
      state: 2
    })
    ElMessage.success('实测数据提交成功！')
    router.push('/taskList')
  } catch (e) {
    console.log(e)
    ElMessage.error('提交失败')
  }
}

const goBack = () => router.back()
</script>

<style scoped>
.wrapper { min-height: 100vh; background: #f5f7fa; }
header { display: flex; align-items: center; gap: 12px; padding: 16px; background: #43e97b; color: #fff; }
header h2 { font-size: 18px; }
</style>
