import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      '/state': 'http://localhost:8080',
      '/move': 'http://localhost:8080',
      '/newgame': 'http://localhost:8080',
    },
  },
})