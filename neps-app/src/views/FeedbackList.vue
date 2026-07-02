<template>
  <div class="wrapper">
    <div class="header-box">
      <header>
        <i class="el-icon-arrow-left" @click="goBack"></i>
        <p>历史反馈</p>
        <i class="el-icon-menu" @click="toSelectAqi"></i>
      </header>
    </div>

    <!-- 反馈列表 -->
    <div class="list" v-if="feedbackList.length > 0">
      <div
        class="card"
        v-for="item in feedbackList"
        :key="item.afId"
        @click="viewDetail(item)"
      >
        <div class="card-top">
          <span class="date">{{ item.afDate || item.afTime }}</span>
          <span
            class="state"
            :class="{
              pending: item.state === 0,
              processing: item.state === 1,
              done: item.state === 2
            }"
          >
            {{ stateMap[item.state] || '未知' }}
          </span>
        </div>
        <div class="card-body">
          <p class="content">{{ item.information || '无反馈内容' }}</p>
          <p class="grade" v-if="item.estimatedGrade">
            预估等级：{{ gradeMap[item.estimatedGrade] || item.estimatedGrade }}
          </p>
        </div>
      </div>
    </div>

    <!-- 空状态 -->
    <div class="empty" v-else>
      <p>暂无反馈记录</p>
      <el-button type="primary" @click="toSelectAqi">去提交反馈</el-button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'
import { getSessionStorage } from '../utils/storage'

const router = useRouter()

const feedbackList = ref([])

const stateMap = { 0: '待处理', 1: '处理中', 2: '已处理' }
const gradeMap = { 1: '优', 2: '良', 3: '轻度污染', 4: '中度污染', 5: '重度污染', 6: '严重污染' }

const loadList = async () => {
  const supervisor = getSessionStorage('supervisor')
  if (!supervisor) return

  const telId = supervisor.phone || supervisor.telId
  try {
    const response = await axios.get('/aqiFeedback/listAqiFeedbackByTelId', { params: { telId } })
    feedbackList.value = response.data || []
  } catch (error) {
    console.log(error)
  }
}

const viewDetail = (item) => {
  alert(JSON.stringify(item, null, 2))
}

const goBack = () => router.back()
const toSelectAqi = () => router.push('/selectAqi')

onMounted(loadList)
</script>

<style scoped>
.wrapper { min-height: 100vh; background: #f5f7fa; }

header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 12px 16px;
  background: #409eff;
  color: #fff;
  font-size: 18px;
  font-weight: 600;
}
header i { font-size: 22px; cursor: pointer; }

.list { padding: 16px; }

.card {
  background: #fff;
  border-radius: 8px;
  padding: 14px;
  margin-bottom: 12px;
  box-shadow: 0 1px 4px rgba(0,0,0,0.08);
  cursor: pointer;
}

.card-top {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px;
}

.date { font-size: 13px; color: #999; }

.state {
  font-size: 12px;
  padding: 2px 8px;
  border-radius: 4px;
}
.state.pending { background: #fff3e0; color: #e65100; }
.state.processing { background: #e3f2fd; color: #1565c0; }
.state.done { background: #e8f5e9; color: #2e7d32; }

.content { font-size: 14px; color: #333; margin-bottom: 4px; }
.grade { font-size: 12px; color: #666; }

.empty {
  text-align: center;
  padding-top: 100px;
  color: #999;
}
.empty p { margin-bottom: 16px; font-size: 16px; }
</style>
