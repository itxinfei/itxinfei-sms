<p align="center"><img src="docs/brand/banner.png" alt="心飞短信 · ITXINFEI SMS" width="100%"/></p>

<!-- 项目标题与徽章 -->

<a href="https://gitee.com/itxinfei/itxinfei-sms/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-sms/badge/star.svg?theme=gvp" alt="star"></a>

> 官网：<https://itxinfei-sms.pages.dev/> ｜ 演示：<https://itxinfei-sms.pages.dev/demo/>（访问码 itxinfei） ｜ 仓库：<https://gitee.com/itxinfei/itxinfei-sms> · <https://github.com/itxinfei/itxinfei-sms>
<div align="center">

  # 💬 心飞短信平台
  **企业级短信统一管理解决方案**
  *实现短信服务高效对接、智能通道管理、多业务场景适配*

  <!-- 技术栈滚动徽章 -->
  <div style="white-space: nowrap; overflow-x: auto; padding: 10px 0;">
    <img alt="后端框架" src="https://img.shields.io/badge/后端-Spring%20Cloud%20+%20MyBatis--Plus-orange">
    <img alt="数据库" src="https://img.shields.io/badge/数据库-MySQL%20+%20Redis-blueviolet">
    <img alt="中间件" src="https://img.shields.io/badge/中间件-RabbitMQ%20+%20Nacos-yellowgreen">
    <img alt="部署环境" src="https://img.shields.io/badge/部署-Docker%20+%20Sentinel-lightgrey">
  </div>

  <p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

  <p align="center"><sub>演示站为静态 mock 数据，不对接真实短信通道；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），运营后台 / 业务方控制台 / 发送监控大屏三端演示账号均为 <code>admin / 123456</code> 已预填，登录页直接点「登录」即可。完整后端需按「本地启动」部署。GitHub Pages 为备用镜像。</sub></p>
</div>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-sms/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-sms/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-sms/demo/console/"><b>📊 业务方控制台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-sms/demo/screen/"><b>📺 监控大屏演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-sms.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/console/"><b>📊 业务方控制台演示</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/screen/"><b>📺 监控大屏演示</b></a>
</p>

---

## 🌐 在线体验
👉 推荐使用Chrome浏览器访问，测试账号：`admin/123456`

![功能结构图](assets/功能结构图-1605840544382.png)

---

## 📌 项目概述  

### 1.1 痛点与背景挑战
随着企业短信业务规模扩大，传统方案面临以下痛点：
- **对接复杂**：多个服务需重复接入短信通道
- **稳定性差**：通道异常时无法自动切换
- **统计困难**：缺乏集中式发送数据统计分析

### 1.2 解决方案  
心飞短信平台通过三大核心能力解决企业痛点：

✅ **统一接入**：提供标准化SDK/API  
✅ **智能路由**：支持动态通道选举机制  
✅ **全链路监控**：从发送到接收的全流程追踪

![整体架构图](assets/1605854246868.png)

### 1.3 架构设计  
#### 技术架构全景  
![技术架构全景图](assets/2020-08-05_5f2a6b10f361d.png)

#### 核心服务拆分  
| 服务模块       | 端口  | 核心功能                     |
|----------------|-------|------------------------------|
| itxinfei-sms-manage  | 8770  | 后台管理服务（签名/模板管理）|
| itxinfei-sms-api     | 8771  | 短信接收服务（API网关）      |
| itxinfei-sms-tools   | -     | 公共基础库（响应体/分页/异常/校验） |
| itxinfei-sms-server  | 8772  | 短信发送服务（通道调度）     |

## 关键数字

以下数字来自仓库源码与 README，可核对（结构/版本统计，非压测数据）：

- **4** 个服务/模块：manage、api、server、tools
- 服务端口：管理端 **8770**、接收端 **8771**、发送端 **8772**
- 技术栈：**Spring Boot 4.0.10 / JDK 25**，Spring Cloud Alibaba

## 本地启动

1. 准备 MySQL、Redis、RabbitMQ、Nacos，并按各服务 `application*.yml` 配置连接地址。
2. 初始化短信相关数据库表（见 `assets` 下的表结构图与项目 SQL）。
3. 根目录执行 `mvn clean install` 构建全部模块。
4. 先启动 Nacos 与 RabbitMQ，再按 manage（8770）、api（8771）、server（8772）顺序启动各服务；或用仓库提供的 Docker 配置部署。

> 说明：这是多服务工程，无单键启动脚本，需按依赖顺序逐个启动。

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="运营后台 · 工作台" width="100%">
</div>

<p align="center"><sub>运营后台 · 工作台</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="运营后台 · 发送记录" width="100%">
</div>

<p align="center"><sub>运营后台 · 发送记录</sub></p>

<div align="center">
<img src="docs/screenshots/demo-console-01.png" alt="业务方控制台 · 发送概览" width="100%">
</div>

<p align="center"><sub>业务方控制台 · 发送概览</sub></p>

<div align="center">
<img src="docs/screenshots/demo-console-02.png" alt="业务方控制台 · 模板与通道" width="100%">
</div>

<p align="center"><sub>业务方控制台 · 模板与通道</sub></p>

## 边界与限制

- 在线演示为 mock 数据；真实短信发送需要短信通道账号与密钥，仓库不含任何真实凭据。
- 未附压测报告与性能数字；上文数字是结构与版本统计，不是性能数据。
- `assets/` 下的图片含功能结构图、表结构图与短信样式截图，不是后台系统 UI 截图，故未计入界面截图。
- 项目用于学习与二次开发参考，未做生产级安全审计。

---
### 🔗 项目链接 & 社区支持  
![微信公众号二维码](wechat-qr.jpg)  
🚀 项目地址：[https://gitee.com/itxinfei/itxinfei-sms](https://gitee.com/itxinfei/itxinfei-sms)  
👥 QQ交流群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0&jump_from=webapi&authKey=QHSRnxQvu+h5S3AXGn/DSHrVPiFQAYEk6bSlCE1lS276SFjQAUagV4FG7bHf0OSM)  
📧 邮箱支持：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)

## License

本项目基于 Apache-2.0 开源协议发布，详见 [LICENSE](LICENSE)。

## 联系

心飞系列项目之一，持续维护与迭代；有问题欢迎直接交流：

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)

## 商业交付方案

本仓源码以 Apache-2.0 协议开源，可自由修改与商用，不收授权费。若需要在此基础上部署上线、按你的业务改造，或由我方承担交付，请先看方案：

- [在线查看方案](docs/paid/商业交付方案-sms.md)　|　[下载 Word 版](docs/paid/商业交付方案-sms.docx)
- 咨询与报价：itxinfei@gmail.com
