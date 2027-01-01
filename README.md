<p align="center"><img src="docs/brand/banner.png" alt="心飞短信 · ITXINFEI SMS" width="100%"/></p>

<h1 align="center">心飞短信</h1>

<p align="center">
  <b>统一短信接入与通道调度的微服务后端，配套运营后台 / 业务方控制台 / 发送监控大屏三端静态演示</b><br/>
  6 个 Maven 模块（api 接入 / manage 管理 / server 发送调度 / entity 实体 / tools 工具 / sdk 客户端）+ 1 个 Vue3 管理前端，Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0，Nacos 注册配置 + OpenFeign + MyBatis-Plus
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei-sms.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/console/"><b>📊 业务方控制台演示</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/screen/"><b>📺 监控大屏演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-sms.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/console/"><b>📊 业务方控制台演示</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/screen/"><b>📺 监控大屏演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-sms" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-sms" target="_blank">GitHub</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-sms/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-sms/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-sms/members"><img src="https://gitee.com/itxinfei/itxinfei-sms/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-25-2563eb?style=flat-square" alt="Java 25"/>
  <img src="https://img.shields.io/badge/Spring%20Boot-4.0.10-2563eb?style=flat-square" alt="Spring Boot 4.0.10"/>
  <img src="https://img.shields.io/badge/Spring%20Cloud-2025.1.5-2563eb?style=flat-square" alt="Spring Cloud 2025.1.5"/>
  <img src="https://img.shields.io/badge/SCA-2025.1.0.0-2563eb?style=flat-square" alt="Spring Cloud Alibaba 2025.1.0.0"/>
  <img src="https://img.shields.io/badge/License-Apache--2.0-2563eb?style=flat-square" alt="License Apache-2.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不对接真实短信通道；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），运营后台 / 业务方控制台 / 发送监控大屏三端演示账号均为 <code>admin / 123456</code> 已预填，登录页直接点「登录」即可。完整后端需按「启动」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

企业短信平台要同时面对多业务方接入、多通道发送、签名模板审核与发送统计。如果每个业务服务各自对接短信厂商，通道切换、限流和对账都会重复造轮子。这套工程把接入、发送调度和后台管理拆成独立服务，业务方通过 SDK / API 接一次即可。

| 你关心的事 | 心飞短信怎么处理 |
| --- | --- |
| 多个业务服务重复接入短信通道 | `itxinfei-sms-sdk` + `itxinfei-sms-api` 统一接入，业务方只调标准发送接口 |
| 通道异常时无法自动切换、发送状态不可追 | `itxinfei-sms-server` 承担发送与通道路由，通道抽象与切换逻辑集中在发送服务 |
| 签名、模板、黑名单、业务方配置分散管理 | `itxinfei-sms-manage` 后台管理服务，提供签名 / 模板 / 通道 / 黑名单 / 统计等 8 个 Controller |
| 发送量与到达情况缺乏集中统计 | manage 侧 `StatisticsController`、`LogController` 承载发送记录与统计查询 |
| 想先看后台与大屏界面，又不想起后端 | `docs/demo/` 三端静态 mock（运营后台 / 业务方控制台 / 监控大屏），访问码 `itxinfei` |
| 技术栈老旧、升级包袱重 | 根 POM 继承 Spring Boot 4.0.10 + JDK 25，Spring Cloud 2025.1.5 + SCA 2025.1.0.0 |

---

## 三条主线

```text
发送主线    业务方 → sms-sdk / sms-api（SmsSendController）→ sms-server 通道路由 → 阿里云短信等通道 → 发送记录落 MySQL / Redis

管理主线    运营后台（itxinfei-sms-ui）→ sms-manage（签名 / 模板 / 通道 / 黑名单 / 统计 / 日志）→ MySQL，配置经 Nacos 下发

演示主线    docs/demo 运营后台 / 业务方控制台 / 监控大屏 → 访问码 itxinfei → 纯前端 mock，不连 8770 / 8771 / 8772
```

以上是模块职责与调用关系的梳理。通道自动切换、Nacos 配置、阿里云短信下发等运行时行为未在完整中间件环境验证，见文末[边界](#边界)。

---

## 关键数字

| 指标 | 结果 | 口径 |
| --- | --- | --- |
| Maven 模块 | **6 个** | 根 `pom.xml` 聚合 entity / tools / server / api / manage / sdk（2026-12-19 实测） |
| 可启动服务 | **3 个** | api（`SmsApiApplication`）、manage（`SmsManageApplication`）、server（`SmsServerApplication`） |
| Java 源文件 | **179 个** | 不含 `target/`，2026-12-19 实测 |
| Controller | **10 个** | manage 8 个（签名 / 模板 / 通道 / 黑名单 / 统计 / 日志 / 配置 / 平台）、api 与 server 各 1 个发送 Controller、tools 基类 1 个 |
| Mapper 接口 | **11 个** | 分布在 manage / server 等持久层模块 |
| 前端工程 | **1 个** | `itxinfei-sms-ui`（包名 `itxinfei-sms-admin`，Vue3 + Vite + TS + Element Plus + Pinia + ECharts） |
| 在线演示端 | **3 个** | 运营后台 / 业务方控制台 / 监控大屏，均为静态 mock |
| 技术基线 | **Boot 4.0.10 / JDK 25** | Spring Cloud 2025.1.5 · SCA 2025.1.0.0 · MyBatis-Plus 3.5.18.1，根 `pom.xml` 实测 |
| 构建验证 | **compile 通过** | 2026-12-19 本机 `mvn -DskipTests compile` EXIT=0 |

<sub>数字来自仓库源码结构、配置文件与本机构建统计，不是性能压测数据；演示站只证明界面，不证明后端。</sub>

---

## 为什么选它

| 差异点 | 做到什么 |
| --- | --- |
| **接入 / 发送 / 管理三分离** | api 面向业务方接收发送请求，server 负责通道调度与实际下发，manage 负责后台配置与统计，职责清晰、可独立扩容 |
| **统一 SDK 接入** | `itxinfei-sms-sdk` 提供客户端封装，业务服务不必各自对接厂商 SDK |
| **后台管理能力完整** | 签名、模板、通道平台、黑名单、发送日志、统计、系统配置等 Controller 齐备，manage 还引入 EasyPOI 支持 Excel 导入导出 |
| **注册配置一体化** | 三个服务均接入 Nacos 注册发现与配置中心（`bootstrap.yml` 共享 `common.yml / redis.yml / mysql.yml`），OpenFeign 互调 |
| **多存储与通道抽象** | MySQL + MyBatis-Plus + Druid 持久化，Redis 缓存，server 集成阿里云短信 SDK，通道层可扩展 |
| **配套可运行管理前端** | `itxinfei-sms-ui` 是 Vue3 + Vite + TypeScript 工程，含 dev / build / typecheck / 样式门禁脚本，不是纯静态原型 |
| **附带三端可点演示** | `docs/demo/` 静态站覆盖运营后台、业务方控制台、监控大屏，不起后端就能看界面与交互原型 |

<details>
<summary>展开：模块职责与启动类明细</summary>

### 六个 Maven 模块

| 模块 | 职责 | 启动类 / 说明 |
| --- | --- | --- |
| `itxinfei-sms-api` | 短信接收服务（业务方 API 网关），`SmsSendController` | `SmsApiApplication`，含 spring-boot-maven-plugin |
| `itxinfei-sms-manage` | 后台管理服务：签名 / 模板 / 通道 / 黑名单 / 统计 / 日志 / 配置 / 平台 | `SmsManageApplication`，含 EasyPOI、spring-boot-maven-plugin |
| `itxinfei-sms-server` | 短信发送服务：通道调度与实际下发，集成阿里云短信 SDK | `SmsServerApplication`，含 spring-boot-maven-plugin |
| `itxinfei-sms-entity` | 实体、DTO 与数据模型 | 无启动类 |
| `itxinfei-sms-tools` | 公共基础库：响应体、分页、异常、校验、`BaseController` | 无启动类 |
| `itxinfei-sms-sdk` | 面向业务方的短信客户端 SDK | 无启动类 |

### 前端工程

- `itxinfei-sms-ui/`：包名 `itxinfei-sms-admin`，Vue 3 + Vite + TypeScript + Element Plus + Pinia + Vue Router + ECharts + Axios；`npm run dev` 启动（Vite 端口 8080），`npm run build` 先 `vue-tsc --noEmit` 再打包，`npm run typecheck` 单独做类型检查。

</details>

---

## 界面

> ⚠️ 以下为仓库自带静态演示站 `docs/demo/` 的 **mock 截图**（2026-12-15 用 Chrome 实拍），数据全为前端假数据，**不对接真实短信通道、非 192.168.20.88 运行环境**；真实发送记录与通道状态需服务部署后替换。监控大屏暂无截图。

<table>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-01.png" alt="运营后台工作台" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 工作台</b> · 发送量与通道概览（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-02.png" alt="运营后台发送记录" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 发送记录</b> · 短信流水与状态（mock）</sub>
</td>
</tr>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-console-01.png" alt="业务方控制台发送概览" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>业务方控制台 · 发送概览</b> · 业务方视角统计（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-console-02.png" alt="业务方控制台模板与通道" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>业务方控制台 · 模板与通道</b> · 模板配置（mock）</sub>
</td>
</tr>
</table>

完整可点界面见[在线演示](https://itxinfei-sms.pages.dev/demo/)。

---

## 架构

```text
接入层   业务方服务 / itxinfei-sms-sdk · itxinfei-sms-api（SmsSendController）
服务层   itxinfei-sms-server（发送与通道路由，阿里云短信 SDK）· itxinfei-sms-manage（签名/模板/通道/黑名单/统计/日志）
治理层   Spring Cloud Alibaba Nacos（注册发现 + 配置中心）· OpenFeign
数据层   itxinfei-sms-entity · itxinfei-sms-tools + MySQL（MyBatis-Plus/Druid）· Redis
前端     itxinfei-sms-ui（Vue3 + Vite + Element Plus，开发态代理到 manage）
```

<p align="center"><img src="docs/sms-architecture.svg" alt="心飞短信分层架构" width="92%"/></p>

<details>
<summary>展开：配置现状与端口口径</summary>

- 三个服务的 `bootstrap.yml` 均接入 Nacos（`spring.cloud.nacos.config` + `discovery`），共享 `common.yml`、`redis.yml`、`mysql.yml`（server 共享 `common.yml`、`mysql.yml`）；本地 `bootstrap-dev.yml` 为空文件，**端口与数据源等运行配置由 Nacos 配置中心下发**，本地代码未写死 `server.port`。
- 旧版文档标注的管理 / 接入 / 发送端口 **8770 / 8771 / 8772** 来自历史部署约定；当前仓库以 Nacos 配置为准，首次部署请在 Nacos 中核对各服务 `server.port` 与 `context-path`。
- `itxinfei-sms-ui/vite.config.ts` 开发服务器端口 8080，`/development` 代理到 `http://localhost:8770`，`/test`、`/preissue`、`/production` 代理到旧测试服务器 `161.189.19.206:8770`（历史地址，部署时替换为实际 manage 地址）。
- 仓库根目录 `assets/` 下保留 2019 年的功能结构图、整体架构图与表结构图（PNG），是早期设计资料，不是当前系统 UI 截图。

</details>

---

## 技术栈

| 层 | 选型 |
| --- | --- |
| 后端 | JDK 25 · Spring Boot **4.0.10** · Spring Cloud 2025.1.5 · Spring Cloud Alibaba 2025.1.0.0 |
| 持久 | MyBatis-Plus 3.5.18.1（spring-boot4-starter）· Druid 1.2.28 · MySQL 驱动（版本由 Boot BOM 管理） |
| 数据 | MySQL 业务库 · Redis（spring-data-redis + commons-pool2） |
| 治理 | Nacos 注册发现 + 配置中心 · OpenFeign · Spring Cloud Context |
| 短信 | 阿里云短信 SDK（`aliyun-java-sdk-core`，server 模块） |
| 工具 | fastjson · Guava · EasyPOI（manage，Excel 导入导出）· Lombok · AspectJ |
| 前端 | Vue 3 · Vite · TypeScript · Element Plus · Pinia · Vue Router · ECharts · Axios（`itxinfei-sms-ui`，Node 24.16.0） |
| 构建与 CI | Maven 多模块（根 POM 聚合 6 模块，三服务含 spring-boot-maven-plugin）；`.github/workflows/` 仅有官网 Pages 部署 workflow，后端编译需本地执行 |

<sub>版本取自根 `pom.xml` 与各模块 `pom.xml` 实测（2026-12-19）；Nacos、MySQL、Redis 等运行版本以部署手册与 Nacos 配置为准。</sub>

---

## 启动

**前置中间件**：JDK 25、Maven 3.9+、Node 24.16.0（前端）、MySQL、Redis、Nacos（注册 + 配置中心）；真实短信发送还需阿里云短信账号与签名 / 模板凭据。

**第 1 步：构建后端。**

```bash
git clone https://gitee.com/itxinfei/itxinfei-sms.git
cd itxinfei-sms
mvn -DskipTests clean install
```

根 POM 聚合 6 个 Maven 模块；2026-12-19 本机 `mvn -DskipTests compile` 通过。三个可启动服务均配置了 `spring-boot-maven-plugin`，可分别打包后运行。

**第 2 步：准备 Nacos 配置与数据库。**

- 在 Nacos 中创建命名空间与 `common.yml`、`redis.yml`、`mysql.yml`（server 为 `common.yml`、`mysql.yml`），配置 MySQL、Redis、Nacos 地址与短信通道参数；各服务 `bootstrap.yml` 通过 Maven 占位符（`@pom.nacos.ip@`、`@pom.nacos.port@`、`@pom.nacos.namespace@`、`@pom.profile.name@`）注入，构建时由 profile 替换。
- 业务表**未附带 `.sql` 建表脚本**（全仓仅 `docs/sql/sys_user.sql` 一份，为管理端登录鉴权所需），其余表结构可参考 `assets/` 下早期表结构图与实体 / Mapper 自行建表。

**第 3 步：按依赖顺序启动服务。**

```bash
# 先启动 Nacos、MySQL、Redis，再依次启动：
mvn -pl itxinfei-sms-manage -am spring-boot:run   # 后台管理服务（历史端口 8770，以 Nacos 配置为准）
mvn -pl itxinfei-sms-api    -am spring-boot:run   # 短信接入服务（历史端口 8771）
mvn -pl itxinfei-sms-server -am spring-boot:run  # 发送调度服务（历史端口 8772）
```

> 端口与 `context-path` 以 Nacos 下发配置为准；若 Nacos 中未配置 `server.port`，需在本地 `application.yml` 或 Nacos 配置中补齐。

**第 4 步：启动管理前端（可选）。**

```bash
cd itxinfei-sms-ui
npm install
npm run dev        # Vite 开发服务器，默认 8080；/development 代理到 manage(8770)
npm run build      # vue-tsc 类型检查 + vite 打包到 dist/
```

**配置替换提醒：**

- `itxinfei-sms-ui/vite.config.ts` 中 `/test`、`/preissue`、`/production` 代理指向历史测试服务器 `161.189.19.206:8770`，部署 / 联调时替换为实际 manage 地址。
- Nacos、MySQL、Redis、阿里云短信 AccessKey 等敏感配置走配置中心或环境变量，不要把真实密钥提交进仓库；开发默认口令不得用于生产。

**只想看界面、不起后端：** 直接访问[在线演示](https://itxinfei-sms.pages.dev/demo/)，入口访问码 `itxinfei`（Cloudflare 与 GitHub Pages 一致）；登录页账号密码已预填、仅作示意，直接点「登录」即可（静态演示不校验密码），所有写操作只在前端模拟。真实后端启动前需先执行 `docs/sql/sys_user.sql` 建表，用自动初始化的 `admin` 账号登录（见「系统管理服务」一节说明）。

> 以上启动步骤依据 `pom.xml`、`bootstrap.yml`、`vite.config.ts` 与启动类整理；Nacos 配置中心、通道切换与阿里云短信下发未在完整中间件环境跑通，首次启动请以各服务日志为准。

---

## 文档与资源

| 内容 | 位置 |
| --- | --- |
| 在线演示（运营后台 / 业务方控制台 / 监控大屏） | [`docs/demo/`](docs/demo/)（部署产物见官网 `/demo/`） |
| 分层架构图 | [`docs/sms-architecture.svg`](docs/sms-architecture.svg) |
| 早期功能 / 架构 / 表结构资料图 | [`assets/`](assets/)（2019 年设计资料，非当前 UI 截图） |
| 官网静态产物（Astro 构建） | [`docs/index.html`](docs/index.html)（源码在 Astro 母版工程，勿手改构建产物） |
| 商业交付方案 | [`docs/paid/商业交付方案-sms.md`](docs/paid/商业交付方案-sms.md)　|　[Word 版](docs/paid/商业交付方案-sms.docx) |
| 贡献指南 | [`CONTRIBUTING.md`](CONTRIBUTING.md) |
| 开源协议 | [`LICENSE`](LICENSE)（Apache-2.0） |
| 公众号二维码 | [`wechat-qr.jpg`](wechat-qr.jpg) |

---

## 边界

诚实说清楚，免得你踩坑：

- **演示站是静态 mock，不是可运行后端**：`docs/demo/` 三端数据全为前端假数据，不连 api / manage / server，不能验证短信发送、通道切换、签名审核与统计口径。
- **建库 SQL 仅一份**：`docs/sql/sys_user.sql`（管理端登录账号，鉴权必需，不含业务数据）；其余 MySQL 表结构需按实体、Mapper 与 `assets/` 早期表结构图自行整理；Nacos 配置中心的 `common.yml / redis.yml / mysql.yml` 也需自行准备。
- **端口与运行配置依赖 Nacos**：本地 `bootstrap-dev.yml` 为空，`server.port`、数据源、Redis、短信凭据均由 Nacos 下发；旧文档的 8770 / 8771 / 8772 是历史约定，部署以 Nacos 实际配置为准。
- **通道自动切换未在完整环境验证**：代码含通道抽象与阿里云短信 SDK 集成，但多通道选举、故障自动切换、发送重试与对账的运行时效果未在真实短信通道与完整中间件环境跑通。
- **前端代理含历史测试地址**：`itxinfei-sms-ui/vite.config.ts` 的 `/test`、`/preissue`、`/production` 指向 `161.189.19.206:8770`，联调前需替换；前端 `dist/` 为历史构建产物，源码改动后需重新 `npm run build`。
- **无容器编排文件**：仓库未提供 Dockerfile 或 docker-compose（2026-12-19 实测），旧版 README 中「Docker 配置部署」的说法已不适用。
- **无压测报告与安全审计**：关键数字是源码结构与本机编译统计，不是性能或生产数据；项目用于学习与二次开发参考，接真实短信通道前请自行完成容量、安全、密钥与备份评估。
- **历史资料保留**：`assets/` 下为早期设计截图，部分命名与当前模块结构不一致，仅作参考。

---

## 开源版与商业交付

> 本仓商业交付方案（模块划分、价格、工期、验收口径与常见问题）：[在线查看方案](docs/paid/商业交付方案-sms.md)　|　[下载 Word 版](docs/paid/商业交付方案-sms.docx)

Apache-2.0 开源，源码自由使用，这部分不收费。上面边界那节是实话：开源版提供微服务骨架、管理前端与静态演示，真实短信通道、建库脚本、Nacos 配置与高可用部署需要补齐。

| 项目 | 开源版（本仓库） | 商业交付 |
| --- | --- | --- |
| 短信通道 | 通道抽象 + 阿里云 SDK 接入代码 | 多通道接入、故障自动切换、限流重试与到达率对账跑通 |
| 前端 | Vue3 管理工程源码 + 三端静态 mock | 运营后台 / 业务方控制台 / 监控大屏按品牌与业务流程交付 |
| 数据库 | 无建库 SQL | 全量 DDL、初始化数据、索引与慢查询基线 |
| 配置与部署 | 依赖 Nacos 配置中心，无容器编排 | Nacos / MySQL / Redis / 三服务一键部署与配置模板 |
| 集成验证 | 以代码与配置为准 | 真实发送、签名模板审核、统计报表逐项验证并出记录 |
| 业务改造 | 自己改 | 签名模板流程、计费套餐、多租户与权限按实际重做 |

常见合作方式：私有化部署、按业务流程定制、按年维护。

报价按模块算，不按仓库算。咨询写明「短信 商业咨询」，说清日发送量、通道与上线时间，我按这个出方案与报价。

## 授权与联系

本项目基于 [Apache License 2.0](LICENSE) 开源，可免费使用、修改与分发，详见 [LICENSE](LICENSE)。

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞（回复 `itxinfei-sms` 获取演示入口与资料）

<div align="center">
  <img src="wechat-qr.jpg" alt="心飞为你飞 公众号二维码" width="160"/>
</div>

- Gitee：[gitee.com/itxinfei/itxinfei-sms](https://gitee.com/itxinfei/itxinfei-sms)
- GitHub：[github.com/itxinfei/itxinfei-sms](https://github.com/itxinfei/itxinfei-sms)

---

## FAQ

**演示里的发送记录和监控大屏是真的吗？**
不是。`docs/demo/` 是纯前端静态 mock，数据写死在页面里，不连 api / manage / server，只用于展示界面与交互原型。

**三个后端服务分别做什么？**
`itxinfei-sms-api` 面向业务方接收发送请求，`itxinfei-sms-server` 负责通道路由与实际下发，`itxinfei-sms-manage` 负责签名、模板、通道、黑名单、统计等后台管理；entity / tools / sdk 是共享模块与客户端。

**为什么本地启动看不到端口？**
三个服务的 `server.port` 由 Nacos 配置中心下发，本地 `bootstrap-dev.yml` 为空。请先启动 Nacos 并准备 `common.yml / redis.yml / mysql.yml`，或在本地配置中补齐端口与数据源。

**演示环境怎么进？**
入口 `https://itxinfei-sms.pages.dev/demo/`（Cloudflare 与 GitHub Pages 同一访问码 `itxinfei`）；登录页账号密码已预填、仅作示意，直接点「登录」即可，全部数据是 mock，不连后端。GitHub Pages 为备用镜像。

---

## 参与贡献

Issue 与 PR 都欢迎，方向先在 Issue 里聊清楚再动手。主分支统一为 `master`（不使用 `main`）；提交信息遵循 Conventional Commits（`type(scope): 中文简述`）；PR 前在仓库根目录执行 `mvn -DskipTests clean package`，前端改动在 `itxinfei-sms-ui` 执行 `npm run build`。详见 [`CONTRIBUTING.md`](CONTRIBUTING.md)。

---

<p align="center"><sub>心飞短信 · JDK 25 · Spring Boot 4.0.10 · Spring Cloud 2025.1.5 · Apache-2.0</sub></p>