/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：axios 配置扩展（hideLoading/showMsg/errorMsg 为本项目 ajax.ts 的自定义字段）
 */
import 'axios'

declare module 'axios' {
  interface InternalAxiosRequestConfig {
    hideLoading?: () => void
    showMsg?: boolean | string
    errorMsg?: string
  }
  interface AxiosRequestConfig {
    hideLoading?: () => void
    showMsg?: boolean | string
    errorMsg?: string
  }
}
