# 心飞短信 · 设计规范（DESIGN.md）

本文件是 `itxinfei-sms-ui` 的唯一视觉真源。页面只用下面的 token 与组件约定，禁止裸色值、裸间距、裸字号。

## 技术前提

Vue 3.5 + TypeScript + Vite + Pinia + Element Plus 2.14。`src/theme/lib-bridge.css`（在 `main.ts` 引入）把项目 token 映射到 Element Plus 的 `--el-*` 变量，组件优先用组件自身的 `type` / CSS 变量，不再逐页写覆盖类。`src/styles/element-ui.scss`、`common.scss` 是 Vue2 时代遗留的覆盖层，只维护不新增。

## 令牌真源（重要）

token 唯一真源是 **`src/styles/tokens.css`**，由 `src/styles/index.scss` 顶部 `@import` 生效；`theme/lib-bridge.css` 用同一批 token 驱动 `--el-*`。页面只准引用 `var(--*)`，禁止裸色值、裸间距、裸字号。

| token | 值 | 用途 |
|---|---|---|
| `--brand` | `#1F9F85` | 主按钮、选中态、侧栏底（定档品牌色） |
| `--brand-hover` / `--brand-active` | `#17836D` | hover / active，主色加深约 12% |
| `--brand-tint` | `rgba(31,159,133,.12)` | 浅底、light-8/9 |
| `--state-success` / `--state-warning` / `--state-danger` | `#67C23A` / `#E6A23C` / `#F56C6C` | 发送成功、余额不足、发送失败/驳回 |
| `--text-title` / `--text-body` / `--text-caption` | `#303133` / `#606266` / `#909399` | 标题、表格正文、说明与时间戳 |
| `--surface-page` / `--surface-card` | `#f9f9f9` / `#ffffff` | 页面底、卡片底 |
| `--line` / `--line-strong` / `--fill-hover` | `#EBEEF5` / `#DCDFE6` / `#F5F7FA` | 表格行线、卡片描边、悬浮底 |
| `--space-1..--space-6` | `4 / 8 / 12 / 16 / 24 / 32` | 全部间距 |
| `--radius-xs` / `--radius-sm` / `--radius-md` | `2px / 4px / 6px` | 标签 / 输入框与弹窗 / 按钮 |
| `--font-xs` / `--font-sm` / `--font-base` / `--font-lg` / `--font-xl` | `12 / 13 / 14 / 16 / 20` | 辅助 / 紧凑 / 正文 / 区块标题 / 汇总数值 |
| `--font-2xl` / `--font-3xl` / `--font-display` | `28 / 32 / 250` | 统计大数字 / 超大数字 / 错误页特大数字 |
| `--font-sans` | Noto Sans SC 字族 | 全栈字体 |
| `--shadow-card` / `--shadow-float` | 中性灰两层 | 常驻卡片 or 浮层，二选一 |
| `--chart-axis` / `--chart-muted` | `#909399` / `#DAE8FF` | 图表坐标轴文字、总量柱浅底 |
| `--chart-1 .. --chart-6` | `#1F9F85 / #5771DE / #E6A23C / #F56C6C / #909399 / #67C23A` | 图表系列分色（饼图 / 多系列顺序固定） |

历史值 `#0bb290`、`#1890ff`、`#409EFF` 均为待收敛值，新代码不得再出现。

## 间距 / 圆角 / 字号

- 间距只用 4 / 8 / 12 / 16 / 24 / 32；卡片内边距 24，区块之间 32。
- 圆角：按钮 6（现有 `.button` 已是 6，沿用），输入框 4，标签 2，弹窗 4。**不再新增圆角档位。**
- 字号：12 辅助 / 13 紧凑 / 14 正文 / 16 区块标题 / 20 汇总数值。
- 控件高度：现网 `.button` 与 `el-input--small` 均为 36，规范沿用 36；不要在同页混用 32 与 36。

## 组件约定

- **表格**：统一 `el-table` + `el-pagination`；短信记录表的手机号列脱敏显示，操作列不默认固定。
- **状态**：发送状态用 `el-tag` 的 success / warning / danger 三档，文案全站唯一（"发送成功""发送失败""待发送"）。
- **弹窗**：统一 `el-dialog`，宽度 640（签名/模板编辑）/ 900（发送明细）。
- **五态齐全**：空态、加载态、错误态、超长模板内容（`show-overflow-tooltip`）、超多数据（分页）。

## 布局

- 页面骨架在 `src/pages`（本仓不用 `views`）：业务统计 `businessStatist`、营销短信 `marketSMS`、消息服务 `messageService`、系统管理 `systemManage`、错误页 `error`。
- 断点：`>=1280` 侧栏常显；`<1280` 允许折叠。

## 禁则

- 新页面不得再写新的 `#xxxxxx` 色值，一律引用上面定档值或 Element 组件 `type`。
- 不用 `!important`；不新增 `/deep/`、`>>>` 穿透。
- 卡片不同时用 `box-shadow` 与 `1px` 描边。
- 不用渐变文字、毛玻璃、emoji 图标、左侧彩色竖条。

## 清理进度

- **批 sms-ui-1（2026-12-26）**：token 层激活——`tokens.css` 从 `src/tokens.css` 迁入 `src/styles/` 并由 `index.scss` 引入，品牌值按本文件定档；`lib-bridge.css` 的主色阶改为由 `--brand` 派生。同批清 `systemManage/BlacklistManage.vue` + `components/systemManage/BlacklistManageDialog.vue` 一屏（内联 style 改 class、裸值改 var()、删 !important、删 Element Plus 已能用变量表达的 `:deep()`）。
- **批 sms-ui-2（2026-12-26）**：清「模板管理」一屏（`pages/messageService/TemplateManage.vue` + `components/messageService/TemplateDialog.vue`）：卡片网格、空态、分页、删除弹窗与表单弹窗全部 token 化；卡片内边距改用 `--el-card-padding`、按钮配色改用 `--el-button-*` 变量；删掉失效的 `.el-button-primary`（紫底）死样式与冗余 checkbox/radio 穿透。基线 620→522，audit 得分 39→46。
- **批 sms-ui-3（2026-12-26）**：清「签名管理」一屏（`pages/messageService/SignManage.vue` + `components/messageService/MessageListDialog.vue`）：与模板页同构的卡片/空态/分页/弹窗全部 token 化；删 `.el-button-primary` 死样式、checkbox 悬停穿透、`:deep(.el-card__body)`，文本域高度去掉 `!important`。基线 522→472，audit 得分 46→49。存量其余页面按「一次一屏」继续。
- **批 sms-ui-4（2026-12-26）**：清「申请管理」一屏（`pages/messageService/ApplyManage.vue` + `components/messageService/ApplyDialog.vue`）：删空 class 与内联 margin、switch 改 class、卡片网格与查询区改 flex gap、`--el-card-padding:0`、按钮配色改用 `--el-button-*` 变量、媒体查询与空态/分页 token 化；删 `.title-logo` / `.active` 死样式与 `:deep(.el-card__body)`，文本域高度去掉 `!important`。基线 472→426，audit 得分 49→52。
- **批 sms-ui-5（2026-12-26）**：清「通道管理」一屏（`pages/messageService/PassagewayManage.vue` + `components/messageService/PassageWayDialog.vue`）：删空 class、内联 margin / padding、`.title-logo` 与空 `.no-move` 死样式；拖拽区与开关改 class，卡片网格 `--el-card-padding:0`、卡片底色/圆角与层级图 token 化，停用态底色用 `--brand-tint`，查询区与弹窗 footer 改 flex gap，按钮配色改用 `--el-button-*` 变量；删 focus / radio / 按钮 hover 穿透与 `:deep(.el-card__body)`，文本域高度去掉 `!important`。基线 426→380，audit 得分 52→54。
- **批 sms-ui-6（2026-12-26）**：清「关系绑定」两屏（`components/messageService/RelationSign.vue` + `RelationTemplate.vue`，二者同构）：删空 class 与内联 margin、查询区改 flex gap；卡片网格 `--el-card-padding:0`、卡片底色/圆角与编号省略号 token 化；删 `.checkbox-style` 死样式与三段 U+2013 破折号写错的 `.el-button–primary` 死样式（选择器从未生效）、`:deep(.el-card__body)`。基线 380→320，audit 得分 54→56。
- **批 sms-ui-7（2026-12-26）**：清「营销短信 · 全部/新建」一屏（`components/marketSMS/WholeSMS.vue` + `WholeSMSDialog.vue`）：删内联 margin / padding、`.active` / `.activeFile` / `.render-style` 死样式；上传区与文件名列表 class 化并 token 化，弹窗 footer 改 flex gap，按钮配色改用 `--el-button-*` 变量，滚动条与失败详情标题 token 化；删 input/textarea focus、radio 选中/悬停、日期框激活、按钮 hover 穿透与 `:deep(.el-dialog__footer)` 冗余居中，文本域高度去掉 `!important`。基线 320→275，audit 得分 56→**60**（首次达到及格线，深探违规 142→131，坏字体 18→13）。
- **批 sms-ui-8（2026-12-26）**：清「营销短信」剩余三个同构 tab 页（`components/marketSMS/AdoptWholeSMS.vue` / `RefuseWholeSMS.vue` / `UnderReviewWholeSMS.vue`）：与已清的 `WholeSMS.vue` 逐字同构，仅操作列不同（查看+删除 / +修改 / +通过+拒绝），按同一手法统一改写（页面动作区改 flex gap、按钮去内联、footer 改 `.footer-btn`、删 `.active` / `.activeFile` 死样式、`:deep(.el-dialog)` 圆角与 `diaLog-span` token 化）。基线 275→230，audit 得分 60→**64**（深探违规 131→119，坏字体 13→10），营销短信目录整体收口。
- **批 sms-ui-9（2026-12-26）**：清公共组件组（`components/layout/ChangePassword.vue`、`components/messageService/signOrTemRelate/SignOrTemRelateDialog.vue`、`components/layout/BreadcrumBar.vue`）：两个弹窗的 footer 内联居中 / 按钮内联尺寸改 `.footer-btn` / `.btn-sty`，朴素按钮 hover / focus 改用 `--el-button-*` 变量；`:deep(.el-dialog)` 圆角与标题 token 化，文本域高度去掉 `!important`，删 input/textarea focus、radio 选中 / 悬停 / label、`.el-select` focus 与按钮 hover 等冗余穿透；修改成功提示 span 的内联字号 / 颜色改 class token。面包屑把根元素内联 margin 与图标内联字号移入 `.breadcrumb-bar` / `.i-icon`，并去掉 `.i-icon` 的两处 `!important`。基线 230→207，audit 得分 64→**67**（深探违规 119→104，坏字体 10→8）。
- **批 sms-ui-10（2026-12-26）**：清 `layout/` 剩余五个组件（`HeaderBar.vue` / `UserInfo.vue` / `SiderBar.vue` / `Logout.vue` / `ChangePassSuccInfo.vue`）：顶栏底色由历史深蓝 `#355ebe` 统一到 `--brand`，内边距 / 投影 / 文字色 / 图标字号（去掉 `!important`）全部 token 化；UserInfo 删掉未使用的 `toggleLogout` / `newContent` 与空的生命周期钩子，退出确认弹窗的 `diaLog-span` 内联与 `.dialog-footer` 旧按钮间距改 `.footer-btn` + `--el-button-*`；SiderBar 删掉已注释的「权限系统」菜单块与配套的 `.go-auth` 死样式，月牙底色改 `--fill-hover`，logo 图改为水平居中（`margin: 0 auto`）；Logout 把内联的权限图标颜色改 class token、悬停底色改 `--brand-tint`，删掉本组件用不到的 `:deep(.el-dialog)` / `.diaLog-span` / `.dialog-footer` 死样式；ChangePassSuccInfo 把成功图标的长串内联尺寸改 `.succ-img` 并居中，去掉两处 `!important`，删掉无用的 `:deep(.el-message-box)` 与空 `.change`。基线 207→158，audit 得分 67→**70**（深探违规 104→100，坏字体 8→4）。视觉变化三处需过目：顶栏配色、侧栏 logo 位置、修改密码成功小窗图标位置。
- **批 sms-ui-11（2026-12-26）**：清「业务统计」三页（`pages/businessStatist/MarketSMSStatist.vue` / `SendingNum.vue` / `SendRecord.vue`）：面包屑内联间距、操作列 `height:40px` 内联、搜索按钮 `h()` 里的 margin 内联全部移出；统计数字三色改为语义 token（总数 `--text-title`、成功 `--brand`、失败 `--state-danger`），表格描边改 `--line` + `--radius-sm`，操作列改 flex gap，日期框激活穿透与输入聚焦穿透全删；删空的 `.send-num`。同批修复批 7/8 引入的作用域回归：`m-form` 的 `columns.render` 由子组件渲染，返回的 vnode 拿不到父组件 `data-v`，此前 8 个页面的 `.search-actions` 类选择器根本没生效（搜索按钮丢失间距），统一改为 `:deep(.search-actions)` 并加注说明。基线 158→146，audit 得分 70→**71**（深探 100→105 为修复所致的净增，内联 14→10）。
- **批 sms-ui-12（2026-12-26）**：清首页仪表盘九个组件（`components/home/`：`ApplicateNum` / `MarketSMSTotal` / `SuccessAndRate` / `TitleIndex` / `TotalTraffic` / `SuccessAndRateCom/LineChart` / `PieChart` / `TotalTrafficCom/BarChartAndLineChart` / `TotalTrend`）：图表容器统一 `style="height:100%"` 内联改 `.chart-container`；卡片底色 / 圆角 / 投影、卡片标题字号字体颜色与内边距全部 token 化；统计数字三色收敛为 `--text-title` / `--brand` / `--state-danger`；日期胶囊框边框与图标色改 `--line-strong`，删掉 input hover / focus 与 range focus 穿透；`SuccessAndRate` 与 `TitleIndex` 里的注释死样式删除，`TotalTrend` 三段重复卡片样式合并选择器。token 层新增 `--font-2xl:28px` / `--font-3xl:32px`（大数字原 30px 归到 28 档），并把「统计页大数字靠内联」这条待收敛项关闭。echarts 内部配色（`#999999` 坐标轴、系列橙绿蓝）不在 CSS 扫描范围，留作单独的图表主题统一任务。基线 146→91，audit 得分 71→**74**（坏字体 8→**0**，内联 10→5，深探 105→103）。视觉变化：顶栏 / 卡片圆角略收、大数字 30→28px 且投影改为中性灰、统计页与仪表盘数字配色统一。
- **批 sms-ui-13（2026-12-26）**：清日志两页 + 登录页（`components/messageService/ReceiveLog.vue` / `SendOutLog.vue` / `pages/Login.vue`）：状态列内联高度行高改 `.status-cell`，搜索按钮区内联 margin 删除并统一到 `:deep(.search-actions)`；成功 / 失败文字色收敛为 `--brand` / `--state-danger`，表格描边改 `--line` + `--radius-sm`；删掉日期面板选中态、today 与 range-editor 激活等 Element Plus 已能用变量表达的穿透，以及 `SendOutLog` 里注释掉的旧 rules / pickerOptions 死代码。登录页把「登」「录」之间的内联间距改 class token，容器圆角 / 投影 / 表单区底色 / 按钮底色与边框 / 标题字号全部 token 化，保留胶囊形按钮的 12px 圆角与输入框 50px 高度（组件特定形状与尺寸）。基线 91→71，audit 得分 74→**75**（深探违规 103→100，内联 5→**2**）。视觉变化：登录按钮由红字危险色改为品牌绿底（原背景即 `#0BB290`，只去掉 EP danger 的干扰）、标题上下边距归到 16 / 32 档。
- **批 sms-ui-14（2026-12-26）**：清布局壳与通道配置页（`pages/Main.vue` / `pages/messageService/ChannelDeploy.vue`）：面包屑内联间距改 `.page-breadcrumb`；路由区三向内边距、圆角、底色全部 token 化，删掉只服务于已注释 HeaderBar 的 `.bar` / `.el-dropdown-link` 死样式与 `toggleClick` / `logout` / `showModifyPass` 死函数；布局尺寸魔数（顶栏 56、侧栏展开 200 / 折叠 54）提为具名常量并加注。`Main.vue` 的 `:style="routeStyle"` 属响应窗口与折叠态的动态计算，无法静态化，保留为最后一处内联（已加注说明）。基线 71→64，audit 得分 75→**76**（内联 2→**1**，仅剩该动态绑定；深探违规 100→100，坏字体 0）。

- **批 sms-ui-15（2026-12-26）**：清公共组件组剩余三件（`components/common/Tabs.vue` / `UploadBtn.vue` / `ToastDialog.vue`）：Tab 容器底色 / 下边距 / 圆角、页签字号与文字色改 token，页签间距 40px 与左偏移 28px 归到 `--space-6`，选中下划线改 `--brand`，删掉从未生效的 `border-radius:1px` 与负 margin 垂直补偿、改 flex 居中；UploadBtn 删掉三段死穿透——`:deep(.el-button:first-child:hover/:focus)`（该选择器不可能命中）与 `:deep(.el-message-box)` / `__message` 及其 `.support`/`.not-support`（本组件用 el-dialog 而非 message-box），只留进度浮层的几何定位；ToastDialog 圆角 / 字号 / 字体 / 文字色改 token。同批经用户确认删除 Vue2 死代码目录 `components/common/toast/`（其 `index.js` 仍在 `import Vue from 'vue'` + `Vue.extend`，Vue3 跑不起来且全仓无引用）。基线 64→33，audit 得分 76→**78**（深探违规 100→96，内联 1→1，坏字体 0）。视觉变化需过目：Tab 页签间距 40→32、左偏移 28→32、页签文字垂直居中方式改为 flex。

- **批 sms-ui-16（2026-12-26）**：清首页骨架与两个错误页（`pages/Index.vue` / `error/403.vue` / `error/404.vue`）：首页三处区块间距 20px→`--space-5`、底部两卡间距 10px→`--space-3`，卡片底色 / 圆角改 `--surface-card` / `--radius-sm`，删掉注释掉的旧高度；错误页底色 `#f3f3f3` 收敛到 `--surface-page`（页面略微变浅），错误码数字改 `--font-display`（250）、中间数字与文字色改 `--brand` / `--text-body`，提示文字 30px 归 `--font-2xl`，两个返回按钮的 100px 手工间距改 flex `gap: var(--space-5)`；404 删掉从未使用的 `useRouter` / `goBack` 死代码与整段空 `<script>`，虚线框颜色改 `--line-strong`；403 保留 `padding-bottom:200px`（纯布局偏移，非档几何值有意留存并加注）。token 层补 `--font-display:250px`，并把 `--font-2xl` / `--font-3xl` 补登进令牌表。基线 33→12，audit 得分 78→**79**（裸色 31→26，深探 96→96，内联 1，坏字体 0）。视觉变化需过目：错误页底色变浅、403 两按钮间距 100→24、404 图片虚线框由灰变浅灰线。

- **批 sms-ui-17（2026-12-26）**：收平剩余零头（`pages/marketSMS/HistoryRecords.vue` / `components/home/TitleIndex.vue` / `components/home/TotalTrafficCom/TotalTrend.vue` / `components/layout/ChangePassSuccInfo.vue` / `components/layout/Logout.vue` / `pages/Login.vue`）：历史记录三列统计色收敛为 `--text-title` / `--brand` / `--state-danger`，操作图标间距归 `--space-3`，搜索按钮 `h()` 里的内联 margin 删除并统一到 `:deep(.search-actions)`；TitleIndex 删掉负 margin 垂直补偿改 flex 居中，日期区间 40px 胶囊圆角加注释声明为特殊形状保留；TotalTrend 两处非档间距 50 / 60px 归 `--space-6`；修改密码成功弹窗上内边距 45→`--space-6`；Logout 悬停胶囊 20px、Login 登录按钮胶囊 12px 加注释声明保留。基线 12→4，audit 得分 79→**80**（裸色 26→24，深探 96→97——新增 `:deep(.search-actions)` 所致）。**全站仅剩 4 处违规，均为有意保留的特殊形状 / 布局偏移（均已在代码内加注）**：TitleIndex 日期胶囊 40px、Logout 悬停胶囊 20px、Login 登录按钮胶囊 12px、error/403 底部布局留白 200px。

- **批 sms-ui-18（2026-12-27）**：统一 echarts 图表主题（新建 `styles/echarts-theme.ts` + `components/home/` 五个图表组件 `SuccessAndRateCom/LineChart.vue` / `PieChart.vue` / `TotalTrafficCom/BarChartAndLineChart.vue` / `ApplicateNum.vue` / `MarketSMSTotal.vue`）：token 层新增 `--chart-axis:#909399` / `--chart-muted:#dae8ff` / `--chart-1..6`；桥文件在运行时从 `tokens.css` 读出色值（TS 侧不复制十六进制，令牌缺失时回落定档值），保证图表与页面同一真源。LineChart 删掉本地 `colorList`、option 改为函数式并按数据点取色；PieChart 分类色板与饼图描边底色改令牌；两个趋势图坐标轴文字统一走 `--chart-axis`，成功线统一 `--brand`、失败线统一 `--state-danger`（echarts 6 已移除 `itemStyle.normal` 嵌套，一并扁平化）；ApplicateNum 堆叠条改为危险 / 品牌 / 浅底三色。基线 4→**4**（本批只动 TS 逻辑与新增令牌，无样式声明增减），audit 得分 **80** 不变；`npm run build` 通过（vue-tsc 0 错误，`✓ built in 2.75s`）。**「echarts 内部配色写死」这条待收敛项关闭**。视觉变化需过目：成功线由偏灰绿改为品牌绿、失败线由橙色改为危险红、总量柱浅蓝与坐标轴文字色不变。

- **批 sms-ui-19（2026-12-27）**：首次跑起来做截图自查，发现并修掉一个阻断性缺陷。dev server 原配 8080 落在系统端口排除段（8066-8165）报 EACCES，改用 `--port 5173` 启动；后端因仓库不含建库脚本（README 明示「克隆后启动连不上数据源属预期」）无法本地起，接口 502 属预期。截图登录页时发现整页空白：`MForm` 把列上的 `prefixIcon` / `suffixIcon` 字符串（如 `iconfont icon-shouji`）透传给 Element Plus 的 `prefixIcon` prop，EP 用 `resolveDynamicComponent` 当组件解析，抛 `InvalidCharacterError: ... is not a valid name`，导致**所有含 m-form 的页面（含登录页）渲染崩溃**；改为从透传 props 中剔除这两个字段，字符串情形改走 `prefix` / `suffix` 插槽包 `<i>`。同批删掉 `Login.vue` 的多余空列 `{ prop: 'btn' }`（会多渲染一个空输入框）。基线 4→**4**，audit 得分 **80** 不变；`npm run build` 通过（vue-tsc 0 错误）。**遗留：echarts 配色变化因无后端数据未做视觉验证**（图表区域空白）。

- **批 sms-ui-20（2026-12-27）**：修错误页不可达 + 清图表假数据回落。根因定位：`store/index.ts` 的 `menuListForMessage` 末尾无条件 `router.push('/')`，且它在 `App.vue` onMounted 里执行时首次导航尚未结束，`currentRoute` 还是 `START_LOCATION`——任何整页深链（`/403`、`/404`）都被弹回首页；修复为注册 `/:pathMatch(.*)*` → `/404` 兜底（`mainMenu` 里的 `'*'` 从未被注册），`await router.isReady()` 后再判定位置：仅 `initRoute` 存在时恢复目标路径、无真实路由匹配时去 404、首次导航早于动态菜单注入时重新解析一次（否则整页打开首页会被误判无匹配送去 404）。五个图表组件（`ApplicateNum` / `LineChart` / `PieChart` / `BarChartAndLineChart` / `MarketSMSTotal`）统一加「加载失败 + 重试」错误态：删掉写死初值（`1800/1780/20`、`[10,10,10]`、`[0,0,0]`），请求 `catch` 置错误态，`retry` 先清态再等 `nextTick` 让图表容器重建后重新 init（避免拿到 null 容器）；`ApplicateNum` 顶部统计在无数据时显示 `--`。基线 4→**4**，audit 得分 **80** 不变；`vue-tsc` 0 错误、`npm run build` 通过、`npm run ui:check` PASS。实测（整页 navigate）：`/403` 停 403、`/404` 停 404、未知路径 → `/404`、`/` 停在首页且侧栏 9 项渲染、5 个图表区均显示重试占位，点重试不崩。视觉变化需过目：图表区失败时由空白改为「数据加载失败 + 重试」。遗留：接口成功时图表仍无法本地视觉验证（后端起不来，同批 sms-ui-19）。

- **批 sms-ui-21（2026-12-27）**：iconfont → Element Plus 内置 SVG 图标。事实核查：全仓无 `@font-face`、无任何 woff / ttf / eot，`styles/font.scss` 为空文件且从未被引用，`.iconfont` 类从未定义——约 20 处图标位此前全是空白。做法：`router/layzLoading.ts` 新增 `menuIcon()` 映射表（`'icon-shouye'`→`HomeFilled`、`'icon-duanxinfuwu'`→`Message`、`'icon-yewutongji'`→`DataLine`、`'icon-xitong'`→`Setting`，未登记类名回落 `Menu`），`formatMenus` 统一转换；`SiderBar` 5 处、`BreadcrumBar` 2 处改 `<component :is>`；`HeaderBar` 折叠按钮→`Fold`、`Logout` 权限行→`Lock`、`marketSMS` 四组件记录位→`Clock`、两个上传弹窗→`Paperclip`、`BlacklistManage` 导入→`el-icon > Download`；`Login.vue` 两个 `prefixIcon` 字符串改传 `Iphone` / `Lock` 组件；`MForm` 的 `prefixIcon` / `suffixIcon` 支持组件类型（字符串仍走 `prefix` / `suffix` 插槽包 `<i>`）；删掉空文件 `styles/font.scss` 与 `index.scss` 里两条 `.iconfont` 死规则。基线 4→**4**，`vue-tsc` 0 错误、`npm run build` 通过、`ui:check` PASS；audit 得分 80→**79**（仅因删掉一个空文件使「每文件违规密度」分母变小，同时带走 1 个 `!important`，非真实变脏）。实测：登录页两个输入框内各渲染 1 个 EP SVG、侧栏 9 个菜单项全部带 SVG、Logout 权限行 `svg.perm-icon`、黑名单页 `el-icon > svg` 3 个。**未能亲眼验证的部分**：`marketSMS` 四个组件与上传弹窗的图标——mock 菜单里营销短信项是注释状态，本地到不了该路由（需后端菜单数据）；`HeaderBar` / `BreadcrumBar` 两个组件全仓无任何引用（孤儿组件），只做了编译级确认。新发现：`MForm` 不渲染 `#prop` 命名的表单插槽（`BlacklistManageDialog` 的 `#addressBook` / `#fileList` 从未显示，导入弹窗里上传按钮整个缺失），属批 sms-ui-19 之前就存在的缺陷，另立条目。

- **批 sms-ui-22（2026-12-27）**：修 `MForm` 命名插槽不渲染。原 Vue2 mcommon 的「slot 列」语义（列上不写 `el`、由父组件提供 `#prop` 插槽）在重写时丢失，导致 `BlacklistManageDialog` 的 `#addressBook` / `#fileList` 与 `WholeSMSDialog` 的 `#template` / `#wordText` / `#value` / `#fileUpdate` 从未渲染——导入类弹窗里上传按钮整个缺失，只剩空输入框。修法：`setup` 取 `slots`，`renderItem` 在 `column.render` 之后增加判定——未指定 `el` 且存在同名插槽函数时直接渲染插槽内容（传 `{ row, column }`）；无 `el` 又无插槽时保持原有 input 兜底不变。基线 4→**4**；`vue-tsc` 0 错误、`npm run build` 通过。实测：黑名单「导入黑名单」弹窗已出现「导入文件」按钮（含 Paperclip 图标）与「下载模板」，文案顺序恢复为「通信录：｜导入文件｜下载模板｜取消｜确认」；发送量统计页表单回归正常。**遗留**：`WholeSMSDialog` 路由本地不可达（mock 菜单营销短信项注释中），其四个插槽只做了编译级确认；另外该组件 `#template` 插槽里用了 `<m-select>`，而全仓只全局注册了 `m-form` / `m-table` / `Tabs` / `UploadBtn` / `ToastDialog`，真打开时会解析失败，待营销短信页面可达后一并处理。

- **批 sms-ui-23（2026-12-27）**：`TotalTrafficCom/TotalTrend.vue` 三卡错误态收口。原先接口失败时三个数字静默留空（连加载中没有占位），现与同屏五个图表统一：新增 `chartError`，成功首行置 false 并 `Object.assign` 数据、`catch` 置 true；模板加 `<div v-if="chartError" class="chart-error">数据加载失败 + 重试</div>` 与 `<template v-else>` 包住三卡；三个数字改 `?? '--'` 占位；新增 `retry()`（清态后按当前 `mounthArr` 重新拉取）。样式 `.chart-error` 只用令牌（gap `--space-4`、字号 `--font-sm`、色 `--text-caption`）。基线 4→**4**，audit 得分 **79** 不变；`vue-tsc` 0 错误、`npm run build` 通过、`ui:check` PASS。实测（无后端）：首页「总发送量趋势」区显示「数据加载失败 + 重试」，点重试不崩、仍停在错误态（接口还是失败属预期）；截图确认三卡被错误占位替换。视觉变化需过目：接口失败时该区域由三卡空白改为整块居中错误提示。

- **批 sms-ui-24（2026-12-27）**：全局样式收口——删死规则 `.button`、主色三处历史值统一到 `--brand`。盘点结果：`.button{width:102px;height:36px;background:#0bb290;...}` 在 `styles/element-ui.scss` 里定义但全仓无任何 `class="button"` 使用（模板里只有 `btn-sty` / `btn-img` / `btn-style` 等），属死规则，整条删除；主色 `#0bb290` / `rgba(11,178,144,1)`（element-ui.scss 的按钮、输入框 focus 边框、日期表、下拉选中色，index.scss 的分页选中/悬停、suffix hover 边框）与 `common.scss` 的 `$menu-active-text:#1890ff`（仅注释引用、无实际用途）全部改为 `var(--brand)`；`common.scss` 的 `$menu-background-color` / `$menu-background-hover` 也由字面量 `#1F9F85` 改走 `var(--brand)`。基线 4→**4**，audit 得分 79→**80**（裸色 24→20，裸 px 种 84→83）；`vue-tsc` 0 错误、`npm run build` 通过、`ui:check` PASS。验证方式：构建产物 CSS 里 `.el-button--primary{color:#fff;background-color:var(--brand)!important;border-color:var(--brand)!important}`、`.el-date-table td.start-date span{background-color:var(--brand)}`，旧字面量（`#0bb290` / `rgba(11,178,144` / `#1890ff`）出现次数为 **0**。视觉变化需过目：主色由偏蓝的 `#0bb290` 收敛为定档 `#1f9f85`（略偏暖绿），按钮 / 输入框聚焦边框 / 日期与分页选中色同步变化。

## 待收敛项（改动时顺手做，不单独立项）

1. ~~`.el-button--primary` 与 `.button` 两套按钮样式并存，新页面只用 `type="primary"`；~~ 已于批 sms-ui-24 收口（`.button` 全仓无使用，整条删除）；
2. ~~主色三处不一致（`#1F9F85` / `#0bb290` / `#1890ff`）：token 层已定档 `#1F9F85`，剩余历史值随各屏清理逐处替换；~~ 已于批 sms-ui-24 收口（历史值全部改走 `var(--brand)`，dist 旧字面量为 0）；
3. ~~无 28 / 32 字号与阴影变量，统计页大数字目前靠内联样式（清理该屏时一并收）。~~ 已于批 sms-ui-12 补 `--font-2xl:28px` / `--font-3xl:32px` 并收口；
4. ~~echarts 内部配色（坐标轴 `#999999`、系列橙 / 绿 / 蓝）仍是写死的十六进制，待单独立项统一图表主题。~~ 已于批 sms-ui-18 新建 `styles/echarts-theme.ts` 从令牌读取并收口；
5. ~~`/403`、`/404` 直接访问被重定向回首页，错误页实际不可达（疑似动态路由 `*` 兜底或菜单加载后的跳转逻辑），批 sms-ui-16 的错误页改动目前无法在浏览器里亲眼验证。~~ 已于批 sms-ui-20 收口（真因是菜单加载时机 + 无条件 `push('/')`，详见该批记录）；
6. ~~首页图表接口失败时回落到写死的假数据（如 `ApplicateNum` 的 1800 / 1780 / 20），与「不编造数据冒充真实」相悖，需改为空态 + 重试。~~ 已于批 sms-ui-20 改为错误态 + 重试（五个图表组件统一）；
8. ~~`TotalTrafficCom/TotalTrend.vue` 三卡数字接口失败时静默留空，未跟随同批错误态口径，待顺手补。~~ 已于批 sms-ui-23 收口（错误态 + 重试 + `--` 占位）。
7. ~~iconfont 字体文件缺失（`styles/font.scss` 为空、全仓无 woff / ttf），输入框前缀图标不会显示；批 sms-ui-19 已把插槽就位，补齐字体资源即可显示。~~ 已于批 sms-ui-21 收口：整体改用 Element Plus 内置 SVG 图标，空 `font.scss` 与 `.iconfont` 死规则一并删除；
9. ~~`MForm` 不渲染 `#prop` 命名的表单插槽（`BlacklistManageDialog` 的 `#addressBook` / `#fileList` 从未出现，导入弹窗里「导入文件」按钮整个缺失，只剩空输入框），需在 `renderItem` 增加 slot 分支或改造调用方式。~~ 已于批 sms-ui-22 收口（`renderItem` 加 slot 分支）；连带发现 `WholeSMSDialog` 的 `#template` 用了未全局注册的 `<m-select>`，待该页可达后处理。