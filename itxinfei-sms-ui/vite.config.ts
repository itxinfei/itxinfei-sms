import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { fileURLToPath, URL } from 'node:url'
import http from 'node:http'

// vue-cli 时代的 utils/devServer.js 代理规则迁移至此：
// /development /test /preissue /production → http://161.189.19.206:8770
// /localhttp/*：开发态辅助转发（原 devServer.js before() 里的 app.all 实现），
// 仅当 ajax.ts 里 baseURL 配置成 http 开头时才会走到，默认 config.json 为空串不触发。
function localhttpMiddleware (req: any, res: any, next: () => void) {
  const target = req.headers.localhttp
  if (!target) return next()
  const url = target.replace(/(localhost|127\.0\.0\.1|0\.0\.0\.0)/, req.headers.host)
  const options: any = {
    hostname: url.replace(/^https?:\/\//, '').split('/')[0],
    port: url.match(/:(\d+)/)?.[1] || 80,
    path: url.replace(/^https?:\/\/[^/]+/, ''),
    method: req.method,
    headers: { ...req.headers, host: req.headers.host }
  }
  const proxyReq = http.request(options, (proxyRes: any) => {
    res.writeHead(proxyRes.statusCode, proxyRes.headers)
    proxyRes.pipe(res)
  })
  proxyReq.on('error', next)
  req.pipe(proxyReq)
}

// configureServer 是插件钩子而非 server 配置项（原 server.configureServer 会被 Vite 忽略）
const localhttpPlugin = {
  name: 'localhttp-middleware',
  configureServer (server) {
    return () => {
      server.middlewares.use(localhttpMiddleware)
    }
  }
}

export default defineConfig({
  plugins: [vue(), localhttpPlugin],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    }
  },
  server: {
    port: 8080,
    proxy: {
      '/development': {
        target: 'http://localhost:8770',
        changeOrigin: true,
        cookieDomainRewrite: { '*': '' },
        rewrite: (p) => p.replace(/^\/development/, '')
      },
      '/test': {
        target: 'http://161.189.19.206:8770',
        changeOrigin: true,
        cookieDomainRewrite: { '*': '' },
        rewrite: (p) => p.replace(/^\/test/, '')
      },
      '/preissue': {
        target: 'http://161.189.19.206:8770',
        changeOrigin: true,
        cookieDomainRewrite: { '*': '' },
        rewrite: (p) => p.replace(/^\/preissue/, '')
      },
      '/production': {
        target: 'http://161.189.19.206:8770',
        changeOrigin: true,
        cookieDomainRewrite: { '*': '' },
        rewrite: (p) => p.replace(/^\/production/, '')
      }
    }
  },
  build: {
    outDir: 'dist',
    sourcemap: false
  }
})
