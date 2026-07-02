<template>
  <div class="wrapper">
    <header>
      <h2>待处理任务</h2>
      <el-button text @click="logout">退出</el-button>
    </header>

    <div class="list" v-if="list.length > 0">
      <div class="card" v-for="item in list" :key="item.afId" @click="viewDetail(item)">
        <div class="card-top">
          <span class="id">#{{ item.afId }}</span>
          <el-tag :type="stateTag(item.state)" size="small">{{ stateMap[item.state] }}</el-tag>
        </div>
        <p class="info">{{ item.information || '无描述' }}</p>
        <p class="date">{{ item.afDate }} {{ item.afTime }}</p>
      </div>
    </div>

    <div class="empty" v-else>
      <p>暂无待处理任务</p>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'
import { getSessionStorage, removeSessionStorage } from '../common'

const router = useRouter()
const list = ref([])

const stateMap = { 0: '待处理', 1: '处理中', 2: '已处理' }
const stateTag = (s) => ({ 0: 'warning', 1: 'primary', 2: 'success' })[s]

onMounted(async () => {
  const member = getSessionStorage('gridMember')
  if (!member) { router.push('/login'); return }

  try {
    const res = await axios.get('/aqiFeedback/listByMemberId', { params: { memberId: member.memberId } })
    list.value = (res.data || []).filter(i => i.state === 0 || i.state === 1)
  } catch (e) { console.log(e) }
})

const viewDetail = (item) => {
  router.push({ path: '/taskDetail', query: { afId: item.afId } })
}

const logout = () => {
  removeSessionStorage('gridMember')
  router.push('/login')
}
</script>

<style scoped>
.wrapper { min-height: 100vh; background: #f5f7fa; }
header { display: flex; justify-content: space-between; align-items: center; padding: 16px; background: #43e97b; color: #fff; }
header h2 { font-size: 18px; }
header button { color: #fff !important; }
.list { padding: 16px; }
.card { background: #fff; border-radius: 8px; padding: 14px; margin-bottom: 12px; box-shadow: 0 1px 4px rgba(0,0,0,0.08); cursor: pointer; }
.card-top { display: flex; justify-content: space-between; margin-bottom: 8px; }
.id { font-weight: 600; color: #333; }
.info { font-size: 14px; color: #666; margin-bottom: 4px; }
.date { font-size: 12px; color: #999; }
.empty { text-align: center; padding-top: 100px; color: #999; }
</style>
