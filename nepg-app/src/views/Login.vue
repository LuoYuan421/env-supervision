<template>
  <div class="login-container">
    <div class="login-card">
      <h2>网格员登录</h2>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="0">
        <el-form-item prop="phone">
          <el-input v-model="form.phone" placeholder="请输入手机号" size="large" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="form.password" type="password" placeholder="请输入密码" size="large" show-password />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" size="large" class="login-btn" @click="login">登 录</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios'
import { setSessionStorage } from '../common'

const router = useRouter()
const formRef = ref(null)
const form = reactive({ phone: '', password: '' })
const rules = {
  phone: [{ required: true, message: '手机号不能为空！', trigger: 'blur' }],
  password: [{ required: true, message: '密码不能为空！', trigger: 'blur' }]
}

const login = async () => {
  if (!formRef.value) return
  try { await formRef.value.validate() } catch { return }

  try {
    const res = await axios.post('/gridMember/getGridMemberByPhoneAndPassword', form)
    if (res.data) {
      setSessionStorage('gridMember', res.data)
      ElMessage.success('登录成功！')
      router.push('/taskList')
    } else {
      ElMessage.error('手机号或密码错误！')
    }
  } catch (e) {
    console.log(e)
    ElMessage.error('登录失败！')
  }
}
</script>

<style scoped>
.login-container { height: 100vh; display: flex; justify-content: center; align-items: center; background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%); }
.login-card { width: 400px; padding: 40px; background: #fff; border-radius: 12px; box-shadow: 0 8px 32px rgba(0,0,0,0.15); }
.login-card h2 { text-align: center; margin-bottom: 30px; color: #333; }
.login-btn { width: 100%; }
</style>
