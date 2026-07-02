<template>
  <el-card>
    <template #header>
      <div class="card-header">
        <span>公众监督数据详情</span>
        <el-button type="primary" @click="back">返回</el-button>
      </div>
    </template>

    <el-descriptions :column="1" border style="margin-top: 10px">
      <el-descriptions-item label="公众监督反馈信息编号">
        {{ feedback.afId }}
      </el-descriptions-item>
      <el-descriptions-item label="反馈者信息">
        <el-tag size="small" v-if="feedback.supervisor">{{ feedback.supervisor.name }}</el-tag>
        <el-tag size="small" v-if="feedback.supervisor">{{ feedback.supervisor.phone }}</el-tag>
      </el-descriptions-item>
      <el-descriptions-item label="反馈者联系电话">
        {{ feedback.telId }}
      </el-descriptions-item>
      <el-descriptions-item label="反馈信息所在地址">
        <el-tag size="small">{{ feedback.gridProvince?.provinceName }}</el-tag>
        <el-tag size="small">{{ feedback.gridCity?.cityName }}</el-tag>
        <el-tag size="small" v-if="feedback.address">{{ feedback.address }}</el-tag>
      </el-descriptions-item>
      <el-descriptions-item label="反馈信息描述">
        {{ feedback.information }}
      </el-descriptions-item>
      <el-descriptions-item label="预估等级">
        <el-tag size="small" v-if="feedback.aqi">{{ feedback.aqi.chineseExplain }}级</el-tag>
        <el-tag size="small" v-if="feedback.aqi">{{ feedback.aqi.aqiExplain }}</el-tag>
      </el-descriptions-item>
      <el-descriptions-item label="反馈日期时间">
        <el-tag size="small">{{ feedback.afDate }}</el-tag>
        <el-tag size="small">{{ feedback.afTime }}</el-tag>
      </el-descriptions-item>
    </el-descriptions>

    <!-- 已指派网格员提示 -->
    <el-alert
      v-if="feedback.state === 1 && feedback.gridMember?.name"
      :title="'已指派网格员：' + feedback.gridMember.name + '（电话：' + feedback.gridMember.phone + '）'"
      type="success"
      center
      show-icon
      style="margin-top: 20px"
    />

    <!-- 指派网格员区域 -->
    <div class="assign" v-if="feedback.state === 0">
      <span style="font-weight: 600">指派网格员：</span>
      <el-select v-model="selectedMemberId" placeholder="请选择网格员" style="width: 200px">
        <el-option v-for="m in memberList" :key="m.memberId" :label="m.name + ' - ' + (m.phone || '')" :value="m.memberId" />
      </el-select>
      <el-button type="success" @click="assignMember">确认指派</el-button>
    </div>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { inject } from 'vue'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()
const axios = inject('axios')

const feedback = ref({
  supervisor: {},
  gridProvince: {},
  gridCity: {},
  aqi: {},
  gridMember: {}
})
const memberList = ref([])
const selectedMemberId = ref(null)

const init = async () => {
  try {
    const res = await axios.get('/aqiFeedback/getAqiFeedbackById', { params: { afId: Number(route.query.afId) } })
    const data = res.data || {}
    console.log('详情数据：', data)
    feedback.value = {
      supervisor: data.supervisor || {},
      gridProvince: data.gridProvince || {},
      gridCity: data.gridCity || {},
      aqi: data.aqi || {},
      gridMember: data.gridMember || {},
      afId: data.afId,
      telId: data.telId,
      provinceId: data.provinceId,
      cityId: data.cityId,
      address: data.address,
      information: data.information,
      estimatedGrade: data.estimatedGrade,
      afDate: data.afDate,
      afTime: data.afTime,
      state: Number(data.state),
      memberId: data.memberId
    }
    console.log('处理后state：', feedback.value.state, typeof feedback.value.state)
    if (data.cityId) {
      const memberRes = await axios.get('/gridMember/listByCityId', { params: { cityId: data.cityId } })
      memberList.value = memberRes.data || []
    }
  } catch (e) {
    console.log('详情加载失败：', e)
    ElMessage.error('加载详情失败：' + e.message)
  }
}

const assignMember = async () => {
  if (!selectedMemberId.value) return
  try {
    const res = await axios.post('/aqiFeedback/assignMember', {
      afId: feedback.value.afId,
      memberId: selectedMemberId.value,
      state: 1
    })
    if (res.data > 0) {
      ElMessage.success('指派成功！')
      init()
    }
  } catch (e) { console.log(e) }
}

const back = () => router.go(-1)

onMounted(init)
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.assign {
  margin-top: 20px;
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}
</style>
