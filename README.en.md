<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI SMS" width="100%"/></p>

<h1 align="center">ITXINFEI SMS · Enterprise SMS Unified Management Platform</h1>

<p align="center">
  <b>Standardized SDK/API unified access, dynamic channel election and failover, end-to-end tracking from send to receipt</b><br/>
  6 Maven modules, 179 Java files, 53 frontend pages, 3 demo portals; Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0 + JDK 25
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-sms/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-sms/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-sms/demo/console/"><b>📊 Business Console Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-sms/demo/screen/"><b>📺 Monitoring Screen Demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-sms.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/console/"><b>📊 Business Console Demo</b></a> ·
  <a href="https://itxinfei-sms.pages.dev/demo/screen/"><b>📺 Monitoring Screen Demo</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-sms" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-sms" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-sms/releases">Releases</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-sms/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-sms/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-sms/members"><img src="https://gitee.com/itxinfei/itxinfei-sms/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img alt="JDK" src="https://img.shields.io/badge/JDK-25-brightgreen">
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-4.0.10-blueviolet">
  <img alt="Spring Cloud" src="https://img.shields.io/badge/Spring%20Cloud-2025.1.5-orange">
  <img alt="Spring Cloud Alibaba" src="https://img.shields.io/badge/Spring%20Cloud%20Alibaba-2025.1.0.0-red">
  <img alt="MyBatis Plus" src="https://img.shields.io/badge/MyBatis%20Plus-3.5.18.1-green">
  <img alt="License" src="https://img.shields.io/badge/license-Apache--2.0-blue">
</p>

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>The demos are static mock data and do not connect to real SMS channels. Entry code <code>itxinfei</code> (identical on Cloudflare and GitHub Pages); the admin / business-console / monitoring-screen portals all use <code>admin / 123456</code>, prefilled — just click login. A full backend deployment follows "Local startup". GitHub Pages is the backup mirror.</sub></p>

---

An enterprise SMS platform that centralises short-message delivery. As message volume grows, the usual approach runs into three problems: every service integrates the carriers again on its own, channels cannot fail over automatically, and there is no central view of delivery statistics.

ITXINFEI SMS answers with three capabilities:

- **Unified access** — one standard SDK/API for every caller
- **Smart routing** — dynamic channel election and failover
- **End-to-end monitoring** — trace a message from send to receipt

## Project overview

### Pain points and background

As enterprise SMS business scales, traditional approaches face:

- **Complex integration**: multiple services repeatedly integrate SMS channels
- **Poor stability**: channels cannot switch automatically on failure
- **Difficult statistics**: lack of centralised send-data analysis

### Solution

The platform solves these with three core capabilities:

- ✅ **Unified access**: standardised SDK/API
- ✅ **Smart routing**: dynamic channel election mechanism
- ✅ **Full-link monitoring**: end-to-end tracking from send to receipt

### Architecture design

#### Core service split

| Service module | Port | Core function |
|----------------|------|---------------|
| `itxinfei-sms-manage` | 8770 | Admin management (signatures / templates) |
| `itxinfei-sms-api` | 8771 | SMS receiving service (API gateway) |
| `itxinfei-sms-tools` | - | Common base library (response / paging / exceptions / validation) |
| `itxinfei-sms-server` | 8772 | SMS sending service (channel scheduling) |

The repository also contains `itxinfei-sms-entity` (entities) and `itxinfei-sms-sdk` (client SDK), for six Maven modules in total.

## Key numbers

The figures below come from the repository source and README; they are structure/version statistics, not load-test data:

- **6 Maven modules**: api, entity, manage, sdk, server, tools
- **Runnable services**: manage (8770), api (8771), server (8772); tools/entity/sdk are libraries
- **179 Java files**, **53 Vue pages** in `itxinfei-sms-ui`
- **Spring Boot 4.0.10 / JDK 25 / Spring Cloud Alibaba 2025.1.0.0**, MyBatis-Plus 3.5.18.1

## Local startup

1. Prepare MySQL, Redis, RabbitMQ and Nacos, and configure connection addresses in each service's `application*.yml`.
2. Initialise SMS database tables (see the table-structure diagrams under `assets/` and the project SQL).
3. Run `mvn clean install` at the root to build all modules.
4. Start Nacos and RabbitMQ first, then start manage (8770), api (8771) and server (8772) in order; or use the provided Docker configuration.

> This is a multi-service project with no one-click startup script; start services in dependency order.

## Interface screenshots

> The following are real screenshots of the repo's bundled online demo (`docs/demo/`, static mock data, no real backend), captured with Chrome on 2026-12-15 without retouching.

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="Admin console · Workbench" width="100%">
</div>

<p align="center"><sub>Admin console · Workbench</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="Admin console · Send records" width="100%">
</div>

<p align="center"><sub>Admin console · Send records</sub></p>

<div align="center">
<img src="docs/screenshots/demo-console-01.png" alt="Business console · Send overview" width="100%">
</div>

<p align="center"><sub>Business console · Send overview</sub></p>

<div align="center">
<img src="docs/screenshots/demo-console-02.png" alt="Business console · Templates and channels" width="100%">
</div>

<p align="center"><sub>Business console · Templates and channels</sub></p>

## Boundaries and limitations

- The online demo uses mock data; real SMS sending requires SMS-channel accounts and keys, and the repository contains no real credentials.
- No load-test report or performance figures are attached; the numbers above are structure and version statistics, not performance data.
- Images under `assets/` are function-structure, table-structure and SMS-style screenshots, not backend UI screenshots, so they are not counted as interface screenshots.
- The project is for learning and secondary-development reference, with no production-grade security audit.

## License

Released under the Apache License 2.0; see [LICENSE](LICENSE).

## Contact

One of the ITXINFEI series projects, continuously maintained and iterated:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)
