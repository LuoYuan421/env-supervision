<template>
  <div class="dashboard">
    <!-- 顶部标题 -->
    <header class="header">
      <h1>东软环保公众监督系统 · 数据大屏</h1>
      <div class="time">{{ currentTime }}</div>
    </header>

    <!-- 四个统计卡片 -->
    <div class="cards">
      <div class="card">
        <div class="card-icon" style="background: rgba(64,158,255,0.2);">
          <span style="color: #409eff; font-size: 24px;">&#128203;</span>
        </div>
        <h3>反馈总数</h3>
        <p class="num">{{ stats.totalFeedback }}</p>
      </div>
      <div class="card">
        <div class="card-icon" style="background: rgba(103,194,58,0.2);">
          <span style="color: #67c23a; font-size: 24px;">&#128100;</span>
        </div>
        <h3>网格员总数</h3>
        <p class="num">{{ stats.totalMember }}</p>
      </div>
      <div class="card">
        <div class="card-icon" style="background: rgba(230,162,60,0.2);">
          <span style="color: #e6a23c; font-size: 24px;">&#127793;</span>
        </div>
        <h3>良好率</h3>
        <p class="num">{{ stats.goodRate }}<span class="unit">%</span></p>
      </div>
      <div class="card">
        <div class="card-icon" style="background: rgba(144,105,255,0.2);">
          <span style="color: #9069ff; font-size: 24px;">&#127981;</span>
        </div>
        <h3>省覆盖率</h3>
        <p class="num">{{ stats.provinceCoverage }}<span class="unit">%</span></p>
      </div>
    </div>

    <!-- 图表区域 -->
    <div class="charts">
      <div class="chart-box" ref="provinceChart"></div>
      <div class="chart-box" ref="gradeChart"></div>
      <div class="chart-box" ref="trendChart"></div>
      <div class="chart-box" ref="stateChart"></div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import * as echarts from 'echarts'
import axios from 'axios'

// 使用相对路径，配合 vite proxy 或 nginx 反向代理
const API = ''

const currentTime = ref('')
let timer = null
let charts = []

// 图表容器
const provinceChart = ref(null)
const gradeChart = ref(null)
const trendChart = ref(null)
const stateChart = ref(null)

const stats = ref({ totalFeedback: 0, totalMember: 0, goodRate: 0, provinceCoverage: 0 })

const updateTime = () => {
  const d = new Date()
  currentTime.value = d.toLocaleString('zh-CN')
}

// 统一图表 resize 处理
const handleResize = () => {
  charts.forEach(chart => chart && chart.resize())
}

// 渲染省分布图（柱状图）
const renderProvinceChart = (data) => {
  const chart = echarts.init(provinceChart.value)
  charts.push(chart)
  chart.setOption({
    title: { text: '各省反馈分布', textStyle: { color: '#fff', fontSize: 14 }, left: 10, top: 10 },
    tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
    grid: { left: 50, right: 20, bottom: 40, top: 50 },
    xAxis: { type: 'category', data: data.map(i => i.name), axisLabel: { color: '#aaa', rotate: data.length > 6 ? 30 : 0 }, axisLine: { lineStyle: { color: '#333' } } },
    yAxis: { type: 'value', axisLabel: { color: '#aaa' }, splitLine: { lineStyle: { color: 'rgba(255,255,255,0.06)' } } },
    series: [{
      type: 'bar', data: data.map(i => i.value), barWidth: '50%',
      itemStyle: { color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [{ offset: 0, color: '#409eff' }, { offset: 1, color: '#2a6fb5' }]), borderRadius: [4, 4, 0, 0] }
    }]
  })
}

// 渲染AQI等级分布图（饼图）
const renderGradeChart = (data) => {
  const chart = echarts.init(gradeChart.value)
  charts.push(chart)
  chart.setOption({
    title: { text: 'AQI等级分布', textStyle: { color: '#fff', fontSize: 14 }, left: 10, top: 10 },
    tooltip: { trigger: 'item', formatter: '{b}: {c} ({d}%)' },
    legend: { bottom: 10, textStyle: { color: '#aaa', fontSize: 12 }, itemGap: 8 },
    color: ['#00e400', '#ffff00', '#ff7e00', '#ff0000', '#99004c', '#7e0023'],
    series: [{
      type: 'pie', radius: ['35%', '55%'], center: ['50%', '50%'],
      data: data.map(i => ({ name: i.name, value: i.value })),
      label: { color: '#ccc', fontSize: 12 },
      emphasis: { itemStyle: { shadowBlur: 10, shadowOffsetX: 0, shadowColor: 'rgba(0,0,0,0.5)' } }
    }]
  })
}

// 渲染趋势图（面积折线图）
const renderTrendChart = (data) => {
  const chart = echarts.init(trendChart.value)
  charts.push(chart)
  chart.setOption({
    title: { text: '每日反馈趋势', textStyle: { color: '#fff', fontSize: 14 }, left: 10, top: 10 },
    tooltip: { trigger: 'axis' },
    grid: { left: 50, right: 20, bottom: 60, top: 50 },
    xAxis: { type: 'category', data: data.map(i => i.name), axisLabel: { color: '#aaa', rotate: 30 }, axisLine: { lineStyle: { color: '#333' } } },
    yAxis: { type: 'value', axisLabel: { color: '#aaa' }, splitLine: { lineStyle: { color: 'rgba(255,255,255,0.06)' } } },
    series: [{
      type: 'line', data: data.map(i => i.value), smooth: true,
      lineStyle: { color: '#67c23a', width: 2 },
      areaStyle: { color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [{ offset: 0, color: 'rgba(103,194,58,0.4)' }, { offset: 1, color: 'rgba(103,194,58,0.02)' }]) },
      itemStyle: { color: '#67c23a' }
    }]
  })
}

// 渲染状态分布图（饼图）
const renderStateChart = (data) => {
  const chart = echarts.init(stateChart.value)
  charts.push(chart)
  const map = { 0: '待处理', 1: '处理中', 2: '已处理' }
  chart.setOption({
    title: { text: '反馈状态分布', textStyle: { color: '#fff', fontSize: 14 }, left: 10, top: 10 },
    tooltip: { trigger: 'item', formatter: '{b}: {c} ({d}%)' },
    legend: { bottom: 10, textStyle: { color: '#aaa', fontSize: 12 }, itemGap: 8 },
    color: ['#e6a23c', '#409eff', '#67c23a'],
    series: [{
      type: 'pie', radius: ['35%', '55%'], center: ['50%', '50%'],
      data: data.map(i => ({ name: map[i.name] || i.name, value: i.value })),
      label: { color: '#ccc', fontSize: 12 },
      emphasis: { itemStyle: { shadowBlur: 10, shadowOffsetX: 0, shadowColor: 'rgba(0,0,0,0.5)' } }
    }]
  })
}

onMounted(async () => {
  updateTime()
  timer = setInterval(updateTime, 1000)
  window.addEventListener('resize', handleResize)

  try {
    // 并行请求所有统计数据
    const [totalF, totalM, goodRateRes, provinceCoverageRes, provinceData, gradeData, trendData, stateData] = await Promise.all([
      axios.get(`${API}/statistics/totalFeedback`),
      axios.get(`${API}/statistics/totalMember`),
      axios.get(`${API}/statistics/getAqiGoodCount`),
      axios.get(`${API}/statistics/getProvinceCoverage`),
      axios.get(`${API}/statistics/countByProvince`),
      axios.get(`${API}/statistics/countByEstimatedGrade`),
      axios.get(`${API}/statistics/countByDate`),
      axios.get(`${API}/statistics/countByState`),
    ])

    stats.value = {
      totalFeedback: totalF.data,
      totalMember: totalM.data,
      goodRate: goodRateRes.data,
      provinceCoverage: provinceCoverageRes.data
    }

    if (provinceData.data?.length) renderProvinceChart(provinceData.data)
    if (gradeData.data?.length) renderGradeChart(gradeData.data)
    if (trendData.data?.length) renderTrendChart(trendData.data)
    if (stateData.data?.length) renderStateChart(stateData.data)
  } catch (e) {
    console.error('大屏数据加载失败:', e)
  }
})

onUnmounted(() => {
  clearInterval(timer)
  window.removeEventListener('resize', handleResize)
  charts.forEach(chart => chart && chart.dispose())
})
</script>

<style>
* { margin: 0; padding: 0; box-sizing: border-box; }
html, body, #app { height: 100%; font-family: 'Microsoft YaHei', sans-serif; }
.dashboard { min-height: 100vh; background: linear-gradient(135deg, #0a1628 0%, #0d1f3c 50%, #0a1628 100%); padding: 20px; color: #fff; }
.header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px; padding-bottom: 16px; border-bottom: 1px solid rgba(255,255,255,0.08); }
.header h1 { font-size: 26px; background: linear-gradient(90deg, #409eff, #67c23a); -webkit-background-clip: text; -webkit-text-fill-color: transparent; letter-spacing: 2px; }
.time { font-size: 16px; color: #aaa; }

.cards { display: grid; grid-template-columns: repeat(4, 1fr); gap: 16px; margin-bottom: 24px; }
.card {
  background: rgba(255,255,255,0.05); border-radius: 12px; padding: 24px 20px; text-align: center;
  border: 1px solid rgba(255,255,255,0.08); transition: transform 0.3s, box-shadow 0.3s;
}
.card:hover { transform: translateY(-4px); box-shadow: 0 8px 24px rgba(0,0,0,0.3); }
.card-icon { width: 48px; height: 48px; border-radius: 50%; display: flex; align-items: center; justify-content: center; margin: 0 auto 12px; }
.card h3 { font-size: 14px; color: #aaa; margin-bottom: 8px; }
.card .num { font-size: 36px; font-weight: 700; color: #409eff; }
.card .unit { font-size: 16px; font-weight: 400; color: #aaa; margin-left: 2px; }

.charts { display: grid; grid-template-columns: repeat(2, 1fr); gap: 16px; }
.chart-box {
  height: 340px; background: rgba(255,255,255,0.03); border-radius: 12px; padding: 12px;
  border: 1px solid rgba(255,255,255,0.06); transition: border-color 0.3s;
}
.chart-box:hover { border-color: rgba(64,158,255,0.3); }
</style>
