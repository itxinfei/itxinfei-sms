/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-sms
 * 描述：API 集合（Vue2 时代用 @createApi 属性装饰器，TS6 装饰器语义变化，
 *       改为 createApiMethod 普通函数显式赋值，方法清单与 URL 完全保留）
 */
import ajax, { createApiMethod, Method } from '@/api/ajax'
import { baseUrl, fileUrl } from '@/config.json'

export class Api {
  request: Method = ajax

  login: Method
  getStatisticsTrend: Method
  getStatisticsCount: Method
  getStatisticsTop10: Method
  getStatisticsCountForConfig: Method
  getStatisticsRateForConfig: Method
  getStatisticsMarketingTrend: Method
  getSignaturePage: Method
  addSignature: Method
  editSignature: Method
  deleteSignature: Method
  getTemplate: Method
  addTemplate: Method
  editTemplate: Method
  deleteTemplate: Method
  getConfigPage: Method
  addConfig: Method
  editConfig: Method
  deleteConfig: Method
  postConfigLevel: Method
  getDetailsConfig: Method
  getSignatureCustomPage: Method
  getTemplateCustomPage: Method
  editConfigOther: Method
  getPlatformPage: Method
  addPlatform: Method
  editPlatform: Method
  deletePlatform: Method
  getPlatform: Method
  getLogReceivePage: Method
  getLogSendPage: Method
  getMarketingPage: Method
  addMarketing: Method
  editMarketing: Method
  getTemplateParamFields: Method
  postTemplateBuild: Method
  getSignatureSelect: Method
  getTemplateSelect: Method
  deleteMarketing: Method
  examineMarketingAudit: Method
  getStatisticsCountPage: Method
  getStatisticsMarketingCountPage: Method
  editMarketingReSend: Method
  getLogSendLogPage: Method
  getBlacklistPage: Method
  addBlacklist: Method
  editBlacklist: Method
  deleteBlacklist: Method
  uploadFile1: Method
  uploadFile: Method

  constructor () {
    this.login = createApiMethod({ url: baseUrl + '/user/login', method: 'post' })

    /**
     * 统计部分-发送量趋势
     */
    this.getStatisticsTrend = createApiMethod({ url: baseUrl + '/statistics/trend', method: 'get' })

    /**
     * 统计部分-发送量统计
     */
    this.getStatisticsCount = createApiMethod({ url: baseUrl + '/statistics/count', method: 'get' })

    /**
     * 统计部分-应用发送数量TOP10
     */
    this.getStatisticsTop10 = createApiMethod({ url: baseUrl + '/statistics/top10', method: 'get' })

    /**
     * 统计部分-各通道成功量（条）
     */
    this.getStatisticsCountForConfig = createApiMethod({ url: baseUrl + '/statistics/countForConfig', method: 'get' })

    /**
     * 统计部分-各通道送达率
     */
    this.getStatisticsRateForConfig = createApiMethod({ url: baseUrl + '/statistics/rateForConfig', method: 'get' })

    /**
     * 统计部分-营销短信发送量趋势
     */
    this.getStatisticsMarketingTrend = createApiMethod({ url: baseUrl + '/statistics/marketingTrend', method: 'get' })

    /**
     * 短信服务-签名管理-card列表页获取
     */
    this.getSignaturePage = createApiMethod({ url: baseUrl + '/signature/page', method: 'get' })

    /**
     * 短信服务-签名管理-添加签名
     */
    this.addSignature = createApiMethod({ url: baseUrl + '/signature', method: 'post' })

    /**
     * 短信服务-签名管理-修改签名
     */
    this.editSignature = createApiMethod({ url: baseUrl + '/signature', method: 'put' })

    /**
     * 短信服务-签名管理-删除签名
     */
    this.deleteSignature = createApiMethod({ url: baseUrl + '/signature', method: 'delete' })

    /**
     * 短信服务-模板管理-card列表页
     */
    this.getTemplate = createApiMethod({ url: baseUrl + '/template/page', method: 'get' })

    /**
     * 短信服务-模板管理-添加模板
     */
    this.addTemplate = createApiMethod({ url: baseUrl + '/template', method: 'post' })

    /**
     * 短信服务-模板管理-修改模板
     */
    this.editTemplate = createApiMethod({ url: baseUrl + '/template', method: 'put' })

    /**
     * 短信服务-模板管理-删除模板
     */
    this.deleteTemplate = createApiMethod({ url: baseUrl + '/template', method: 'delete' })

    /**
     * 短信服务-通道管理-card列表获取
     */
    this.getConfigPage = createApiMethod({ url: baseUrl + '/config/page', method: 'get' })

    /**
     * 短信服务-通道管理-添加通道
     */
    this.addConfig = createApiMethod({ url: baseUrl + '/config', method: 'post' })

    /**
     * 短信服务-通道管理-修改通道
     */
    this.editConfig = createApiMethod({ url: baseUrl + '/config', method: 'put' })

    /**
     * 短信服务-通道管理-删除通道
     */
    this.deleteConfig = createApiMethod({ url: baseUrl + '/config', method: 'delete' })

    /**
     * 短信服务-通道管理-card列表页排序
     */
    this.postConfigLevel = createApiMethod({ url: baseUrl + '/config/level', method: 'post' })

    /**
     * 短信服务-通道管理-信息详情接口
     */
    this.getDetailsConfig = createApiMethod({ url: baseUrl + '/config', method: 'get' })

    /**
     * 短信服务-通道管理-通道配置-关联签名-card列表页获取
     */
    this.getSignatureCustomPage = createApiMethod({ url: baseUrl + '/signature/customPage', method: 'get' })

    /**
     * 短信服务-通道管理-通道配置-关联模板-card列表页获取
     */
    this.getTemplateCustomPage = createApiMethod({ url: baseUrl + '/template/customPage', method: 'get' })

    /**
     * 短信服务-通道管理-通道配置-修改其他配置接口
     */
    this.editConfigOther = createApiMethod({ url: baseUrl + '/config/other', method: 'put' })

    /**
     * 短信服务-应用管理-card列表页获取
     */
    this.getPlatformPage = createApiMethod({ url: baseUrl + '/platform/page', method: 'get' })

    /**
     * 短信服务-应用管理-添加应用
     */
    this.addPlatform = createApiMethod({ url: baseUrl + '/platform', method: 'post' })

    /**
     * 短信服务-应用管理-修改应用
     */
    this.editPlatform = createApiMethod({ url: baseUrl + '/platform', method: 'put' })

    /**
     * 短信服务-应用管理-删除应用
     */
    this.deletePlatform = createApiMethod({ url: baseUrl + '/platform', method: 'delete' })

    /**
     * 短信服务-应用管理-详情信息
     */
    this.getPlatform = createApiMethod({ url: baseUrl + '/platform', method: 'get' })

    /**
     * 短信服务-服务日志-接收日志
     */
    this.getLogReceivePage = createApiMethod({ url: baseUrl + '/log/receivePage', method: 'get' })

    /**
     * 短信服务-服务日志-发送日志
     */
    this.getLogSendPage = createApiMethod({ url: baseUrl + '/log/sendPage', method: 'get' })

    /**
     * 营销短信-列表页获取
     */
    this.getMarketingPage = createApiMethod({ url: baseUrl + '/marketing/page', method: 'get' })

    /**
     * 营销短信-新建短信
     */
    this.addMarketing = createApiMethod({ url: baseUrl + '/marketing', method: 'post' })

    /**
     * 营销短息-修改短信
     */
    this.editMarketing = createApiMethod({ url: baseUrl + '/marketing', method: 'put' })

    /**
     * 营销短信-弹框获取变量1的接口
     */
    this.getTemplateParamFields = createApiMethod({ url: baseUrl + '/template/paramFields', method: 'get' })

    /**
     * 营销短信-构建模板内容
     */
    this.postTemplateBuild = createApiMethod({ url: baseUrl + '/template/build', method: 'post' })

    /**
     * 短信服务-签名管理-card列表页获取（下拉选项格式化）
     */
    this.getSignatureSelect = createApiMethod(
      { url: baseUrl + '/signature/page', method: 'get' },
      (res: any) => res.records.map((obj: any) => ({ label: obj.name, value: obj.code }))
    )

    /**
     * 短信服务-模板管理-card列表页（下拉选项格式化）
     */
    this.getTemplateSelect = createApiMethod(
      { url: baseUrl + '/template/page', method: 'get' },
      (res: any) => res.records.map((obj: any) => ({ label: obj.name, value: obj.code }))
    )

    /**
     * 营销短信-删除短信
     */
    this.deleteMarketing = createApiMethod({ url: baseUrl + '/marketing', method: 'delete' })

    /**
     * 营销短信-审核短信
     */
    this.examineMarketingAudit = createApiMethod({ url: baseUrl + '/marketing/audit', method: 'put' })

    /**
     * 业务统计-发送量统计-列表页接口获取
     */
    this.getStatisticsCountPage = createApiMethod({ url: baseUrl + '/statistics/count/page', method: 'get' })

    /**
     * 业务统计-营销短信统计-列表页接口获取
     */
    this.getStatisticsMarketingCountPage = createApiMethod({ url: baseUrl + '/statistics/marketingCount/page', method: 'get' })

    /**
     * 业务统计-营销短信统计-短信重新发送接口
     */
    this.editMarketingReSend = createApiMethod({ url: baseUrl + '/marketing/reSend', method: 'put' })

    /**
     * 业务统计-发送记录列表页获取
     */
    this.getLogSendLogPage = createApiMethod({ url: baseUrl + '/log/sendLogPage', method: 'get' })

    /**
     * 系统管理-黑名单列表-列表页获取
     */
    this.getBlacklistPage = createApiMethod({ url: baseUrl + '/blacklist/page', method: 'get' })

    /**
     * 系统管理-黑明单列表-新增保存
     */
    this.addBlacklist = createApiMethod({ url: baseUrl + '/blacklist', method: 'post' })

    /**
     * 系统管理-黑名单列表-修改
     */
    this.editBlacklist = createApiMethod({ url: baseUrl + '/blacklist', method: 'put' })

    /**
     * 系统管理-黑名单列表-删除黑名单
     */
    this.deleteBlacklist = createApiMethod({ url: baseUrl + '/blacklist', method: 'delete' })

    /**
     * 上传文件-营销短信
     */
    this.uploadFile1 = ({ fileItem, onProgress = null }, showMsg) => {
      const data = new FormData()
      data.append('file', fileItem)
      return ajax({
        url: fileUrl + '/marketing/upload',
        data,
        method: 'post',
        showMsg,
        headers: { 'Content-Type': 'multipart/form-data' },
        onUploadProgress: onProgress
      })
    }

    /**
     * 上传文件-黑名单
     */
    this.uploadFile = ({ fileItem, onProgress = null }, showMsg) => {
      const data = new FormData()
      data.append('file', fileItem)
      return ajax({
        url: fileUrl + '/blacklist/upload',
        data,
        method: 'post',
        showMsg,
        headers: { 'Content-Type': 'multipart/form-data' },
        onUploadProgress: onProgress
      })
    }
  }
}

export default new Api()
