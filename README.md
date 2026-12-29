# 养老院入住与服务管理系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/60580) · [GitHub](https://github.com/ouyangxiaobai/care-home-management) · [Gitee](https://gitee.com/asdfasdasdfe/care-home-management)

养老院按楼栋管理入住与退住，服务模块维护收费方案和外出记录。CheckInController 与 CheckOutController 对应入住流程的两端，CostSchemeController 维护费用方案。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 入住统计

![入住统计](docs/1.jpg)

### 维护表单

![维护表单](docs/2.jpg)

### 业务查询

![业务查询](docs/3.jpg)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 28 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE db_bead_house_manager CHARACTER SET utf8mb4;
USE db_bead_house_manager;
SOURCE schema.sql;
~~~

## 部署应用

使用 JDK 8 和 Maven，在 [开发配置](src/main/resources/application-dev.properties) 设置本地数据库，创建可写的 local/photos 与 local/backup 目录。在项目根目录运行 `mvn spring-boot:run`，默认端口 8081，启动类为 com.yuanlrc.base.App。

**授权与隐私**　原项目的订单校验会使用订单号、手机号和设备 MAC 地址，向外部服务发送验证请求。验证请求改为 HTTPS，未验证原服务是否支持，无法连接时请联系服务提供方。原有验证逻辑保留，密钥改从 OA_AUTH_KEY 环境变量读取，需取得服务提供方授权并配置合法密钥。请在隔离环境中阅读代码，不要提交真实个人信息。 邮件通知需另行配置测试邮箱。

请勿将本机数据库口令提交到仓库。

## 功能检查

使用虚构档案完成入住、外出登记与退住操作。检查床位状态和统计变化，请勿写入真实健康信息。

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
