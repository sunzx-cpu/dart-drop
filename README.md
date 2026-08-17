

# 打车后端服务

打车是仿滴滴打车的小程序后端服务，基于Spring Boot框架构建，提供完整的出行平台核心功能。

## 核心功能特性

- **用户管理**：乘客与司机注册登录、实名认证、VIP用户管理
- **订单系统**：普通订单与帮助订单的创建、抢单、签收完成全流程
- **支付集成**：支持微信支付与支付宝支付，包含退款功能
- **消息推送**：极光推送集成，实现实时消息通知
- **地图定位**：百度地图集成，支持位置定位与距离计算
- **管理员后台**：角色权限管理、数据统计、城市运营管理
- **评价系统**：订单完成后用户可对司机进行评价
- **发票管理**：支持用户申请电子发票

## 技术栈说明

后端采用Java技术栈，主要依赖包括：

| 技术 | 用途 |
|------|------|
| Spring Boot 2.x | 应用框架核心 |
| MyBatis + JPA | 数据持久化 |
| Shiro | 权限认证管理 |
| 微信支付 | 微信支付集成 |
| 支付宝 | 支付宝支付集成 |
| 极光推送 | 消息推送服务 |
| 阿里云短信 | 验证码发送 |

## 项目结构说明

```
dart-drop-boot/
├── src/main/java/com/utu/demo/
│   ├── config/         # 配置文件（Shiro、缓存等）
│   ├── controller/     # 控制器层（API接口）
│   ├── domain/         # 实体类定义
│   ├── mapper/         # MyBatis映射器
│   ├── model/          # 数据模型
│   ├── repository/     # JPA数据访问层
│   ├── service/        # 业务逻辑层
│   └── util/           # 工具类
│       ├── AliPay/             # 支付宝工具
│       ├── jpush/              # 极光推送
│       └── weixinpay/          # 微信支付
└── src/main/resources/
    ├── application.yml         # 应用配置
    ├── static/                 # 静态资源
    └── mapper/                 # MyBatis XML文件
```

## 核心API接口

### 用户相关
- `POST /user/login` - 用户登录
- `POST /user/logoff` - 用户注销

### 订单相关
- `POST /order/createOrder` - 创建普通订单
- `POST /order/createHelpOrder` - 创建帮助订单
- `POST /order/robOrder` - 司机抢单
- `POST /order/cancelOrder` - 取消订单
- `POST /order/signAndComplete` - 签收并完成订单

### 支付相关
- 支付宝支付：`AliPayController`
- 微信支付：`WeixinPayController`

### 管理功能
- `POST /manageLogin` - 管理员登录
- 城市管理、价格配置、数据统计等功能

## 快速开始

### 环境要求

- JDK 1.8+
- MySQL 5.7+
- Maven 3.x

### 配置说明

在 `application.yml` 中配置以下关键参数：

```yaml
# 数据库配置
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dart_drop
    username: your_username
    password: your_password

# 支付宝配置
alipay:
  appid: your_appid
  privatekey: your_private_key
  publickey: your_public_key

# 微信支付配置
weixinpay:
  appid: your_appid
  mchid: your_mchid
  key: your_key

# 极光推送
jpush:
  appkey: your_appkey
  mastersecret: your_mastersecret
```

### 编译运行

```bash
# 编译项目
mvn clean package -DskipTests

# 运行
java -jar dart-drop-boot.jar
```

## 许可证

本项目仅供学习研究使用，禁止用于任何商业目的。作者对使用本项目产生的任何后果不承担任何责任，如不同意请立即停止使用并删除所有相关文件。