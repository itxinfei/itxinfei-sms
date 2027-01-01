### 系统管理服务

运营后台后端：签名 / 模板 / 通道 / 黑名单 / 统计 / 日志的增删改查。

#### 登录鉴权

除 `/user/login` 与文档静态资源外，所有接口都需要携带会话令牌（请求头 `Authorization`，或 Cookie `sessionToken`），否则返回 HTTP 401。会话存于 Redis（key：`sms:login:session:{token}`），默认 7 天有效，且每次请求顺延。

- 建表脚本：`docs/sql/sys_user.sql`
- 首次启动若 `sys_user` 为空，会自动创建 `admin` 账号：口令取配置 `sms.auth.admin-init-password`；未配置则随机生成，并**只在启动日志打印一次**（warn 级）。
- 生产部署建议在 Nacos 中显式配置 `sms.auth.admin-init-password`，不要依赖随机口令。
- 跨域来源由 `sms.cors.origins` 控制（多个域名用逗号分隔，默认 `*` 仅用于本地开发），生产应配置为前端实际域名。
- 修改口令：对 `sys_user.password` 写入 `SHA-256(salt + ':' + 新口令)` 的小写十六进制串，`salt` 沿用该行原值。
- 密钥回显脱敏：`platform`、`config` 的列表与详情接口对 `accessKeySecret` 统一返回固定掩码 `******`；编辑提交时若原样带回掩码或留空，服务端会回填库中原值，不会把掩码写库。发送服务 `itxinfei-sms-api` 鉴权直接读库取真值，不经过管理端接口，因此脱敏不影响正常下发。轮换密钥请在编辑页填入新值。
