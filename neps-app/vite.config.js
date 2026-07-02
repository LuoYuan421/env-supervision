import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  server: {
    port: 3000,
    proxy: {
      '/supervisor': {
        target: 'http://localhost:8080',
        changeOrigin: true
      },
      '/gridProvince': {
        target: 'http://localhost:8080',
        changeOrigin: true
      },
      '/gridCity': {
        target: 'http://localhost:8080',
        changeOrigin: true
      },
      '/aqi': {
        target: 'http://localhost:8080',
        changeOrigin: true
      },
      '/aqiFeedback': {
        target: 'http://localhost:8080',
        changeOrigin: true
      },
      '/gridMember': {
        target: 'http://localhost:8080',
        changeOrigin: true
      },
      '/admins': {
        target: 'http://localhost:8080',
        changeOrigin: true
      },
      '/statistics': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  }
})
