import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  server: {
    port: 3001,
    proxy: {
      '/gridMember': { target: 'http://localhost:8080', changeOrigin: true },
      '/aqiFeedback': { target: 'http://localhost:8080', changeOrigin: true }
    }
  }
})
