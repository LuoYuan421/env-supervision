<template>
  <div class="login-container">
    <div class="login-card">
      <h2 class="login-title">NEPS 公众监督员</h2>
      <p class="login-subtitle">登录</p>

      <el-form ref="formRef" :model="supervisorForm" :rules="rules" label-width="0">
        <el-form-item prop="phone">
          <el-input
            v-model="supervisorForm.phone"
            placeholder="请输入手机号"
            size="large"
            :prefix-icon="'iphone'"
          />
        </el-form-item>

        <el-form-item prop="password">
          <el-input
            v-model="supervisorForm.password"
            type="password"
            placeholder="请输入密码"
            size="large"
            show-password
            :prefix-icon="'lock'"
          />
        </el-form-item>

        <el-form-item>
          <el-button
            type="primary"
            size="large"
            class="login-btn"
            @click="login"
          >
            登 录
          </el-button>
        </el-form-item>
      </el-form>

      <div class="register-link">
        还没有账号？
        <el-link type="primary" @click="goRegister">立即注册</el-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { login as loginApi } from '../api/supervisor'
import { setSessionStorage } from '../utils/storage'

const router = useRouter()
const formRef = ref(null)

const supervisorForm = reactive({
  phone: '',
  password: ''
})

const rules = {
  phone: [{ required: true, message: '手机号不能为空！', trigger: 'blur' }],
  password: [{ required: true, message: '密码不能为空！', trigger: 'blur' }]
}

const login = async () => {
  if (!formRef.value) return

  try {
    await formRef.value.validate()
  } catch {
    return
  }

  try {
    const response = await loginApi(supervisorForm.phone, supervisorForm.password)
    if (response.data && response.data !== '') {
      setSessionStorage('supervisor', response.data)
      ElMessage.success('登录成功！')
      router.push('/selectGrid')
    } else {
      ElMessage.error('手机号或密码错误！')
    }
  } catch (error) {
    console.log(error)
    ElMessage.error('登录失败！请检查后端服务是否启动')
  }
}

const goRegister = () => {
  router.push('/register')
}
</script>

<style scoped>
.login-container {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.login-card {
  width: 400px;
  padding: 40px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.15);
}

.login-title {
  text-align: center;
  font-size: 24px;
  color: #333;
  margin-bottom: 4px;
}

.login-subtitle {
  text-align: center;
  font-size: 14px;
  color: #999;
  margin-bottom: 30px;
}

.login-btn {
  width: 100%;
}

.register-link {
  text-align: center;
  margin-top: 16px;
  font-size: 14px;
  color: #666;
}
</style>
