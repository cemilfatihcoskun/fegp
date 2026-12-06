import react from '@vitejs/plugin-react'
import { defineConfig, loadEnv } from 'vite'

export default defineConfig(({ mode }) => {
  const env = loadEnv(mode, process.cwd(), 'BACKEND_')
  const proxy = {
    '/api': {
      target: process.env.BACKEND_URL ?? env.BACKEND_URL ?? 'http://localhost:8080',
      changeOrigin: true,
    },
  }

  return { plugins: [react()], server: { proxy }, preview: { proxy } }
})
