/**
 * 模拟数据 — 不依赖后端也能测试页面
 *
 * 使用说明：
 * 1. 把 mockMode 改成 true 就启用模拟模式
 * 2. 模拟账号：13800138001 / 123456
 */
const mockMode = false

// 模拟用户数据
const mockUsers = [
  { id: 1, name: '张三', phone: '13800138001' },
  { id: 2, name: '李四', phone: '13800138002' }
]

// 模拟网格数据
const mockProvinces = [
  { provinceId: 1, provinceName: '辽宁省', provinceCode: 'LN' },
  { provinceId: 2, provinceName: '山东省', provinceCode: 'SD' }
]

const mockCities = {
  1: [
    { cityId: 1, provinceId: 1, cityName: '大连市', cityCode: 'DL' },
    { cityId: 2, provinceId: 1, cityName: '沈阳市', cityCode: 'SY' }
  ],
  2: [
    { cityId: 3, provinceId: 2, cityName: '济南市', cityCode: 'JN' },
    { cityId: 4, provinceId: 2, cityName: '青岛市', cityCode: 'QD' }
  ]
}

// ==== 模拟 API 函数 ====

export function mockLogin(phone, password) {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      const user = mockUsers.find(u => u.phone === phone && u.password === password)
      if (user) {
        resolve({ data: { ...user } })
      } else {
        resolve({ data: '' })
      }
    }, 500) // 模拟网络延迟
  })
}

export function mockRegister(supervisor) {
  return new Promise((resolve) => {
    setTimeout(() => {
      mockUsers.push({
        id: mockUsers.length + 1,
        name: supervisor.name,
        phone: supervisor.phone,
        password: supervisor.password
      })
      resolve({ data: 1 })
    }, 500)
  })
}

export function mockGetProvinces() {
  return new Promise((resolve) => {
    setTimeout(() => resolve({ data: mockProvinces }), 300)
  })
}

export function mockGetCities(provinceId) {
  return new Promise((resolve) => {
    setTimeout(() => resolve({ data: mockCities[provinceId] || [] }), 300)
  })
}

// 模拟AQI数据（6级）
const mockAqiList = [
  { aqiId: 1, chineseExplain: '优', aqiExplain: 'Good', color: '#00e400', healthImpact: '空气质量令人满意' },
  { aqiId: 2, chineseExplain: '良', aqiExplain: 'Fair', color: '#ffff00', healthImpact: '空气质量可接受' },
  { aqiId: 3, chineseExplain: '轻度污染', aqiExplain: 'Unhealthy for Sensitive Groups', color: '#ff7e00', healthImpact: '敏感人群症状有轻度加剧' },
  { aqiId: 4, chineseExplain: '中度污染', aqiExplain: 'Unhealthy', color: '#ff0000', healthImpact: '健康人群出现症状' },
  { aqiId: 5, chineseExplain: '重度污染', aqiExplain: 'Very Unhealthy', color: '#99004c', healthImpact: '健康人群症状明显加剧' },
  { aqiId: 6, chineseExplain: '严重污染', aqiExplain: 'Hazardous', color: '#7e0023', healthImpact: '避免户外活动' }
]

// 模拟反馈数据
let mockFeedbackStore = [
  { afId: 1, telId: '13800138001', provinceId: 1, cityId: 1, estimatedGrade: 1, information: '今天天气不错，空气很好', afDate: '2026-06-01', afTime: '10:30:00', state: 2 },
  { afId: 2, telId: '13800138001', provinceId: 1, cityId: 2, estimatedGrade: 2, information: '有点雾霾', afDate: '2026-06-05', afTime: '14:20:00', state: 1 },
  { afId: 3, telId: '13800138002', provinceId: 2, cityId: 3, estimatedGrade: 1, information: '空气清新', afDate: '2026-06-08', afTime: '09:00:00', state: 0 },
]

export function mockGetAqiList() {
  return new Promise((resolve) => {
    setTimeout(() => resolve({ data: mockAqiList }), 300)
  })
}

export function mockSaveFeedback(param) {
  return new Promise((resolve) => {
    console.log('模拟保存反馈：', param)
    mockFeedbackStore.push({
      afId: mockFeedbackStore.length + 1,
      ...param
    })
    setTimeout(() => resolve({ data: 1 }), 500)
  })
}

export function mockGetFeedbackList(telId) {
  return new Promise((resolve) => {
    const list = mockFeedbackStore.filter(item => item.telId === telId).reverse()
    setTimeout(() => resolve({ data: list }), 300)
  })
}

export { mockMode }
