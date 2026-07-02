# 东软环保公众监督系统 (NEPS)

一个基于 **Spring Boot + Vue 3** 的空气质量公众监督全栈系统，包含后端 API 服务和 4 个前端应用。

## 技术栈

| 层级 | 技术 |
|------|------|
| 后端 | Java 17、Spring Boot 3.2、MyBatis-Plus 3.5、MySQL |
| 前端 | Vue 3、Vite 5、Element Plus、ECharts、Axios |

## 项目结构

```
env-supervision/          # 后端 Spring Boot 项目
├── src/main/java/        # Java 源码（Controller / Service / Mapper / Entity）
├── src/main/resources/   # 配置文件 + MyBatis XML
└── init.sql              # 数据库初始化脚本

nepd-app/                 # 数据大屏（端口 3002）
├── src/App.vue           # ECharts 可视化仪表盘
└── vite.config.js

nepg-app/                 # 网格员端（端口 3001）
├── src/views/            # 登录、任务列表、任务详情
└── vite.config.js

nepm-app/                 # 管理员端（端口 8082）
├── src/views/            # 登录、反馈列表、数据详情、统计页面
└── vite.config.js

neps-app/                 # 公众监督员端（端口 3000）
├── src/views/            # 登录、注册、选择网格、选择 AQI、反馈列表
├── src/api/              # API 封装 + Mock 数据
└── vite.config.js
```

## 功能模块

### 数据大屏 (nepd-app)
- 反馈总数、网格员总数、良好率、省覆盖率 实时统计卡片
- 各省反馈分布柱状图、AQI 等级分布饼图、每日反馈趋势折线图、状态分布饼图
- 自动刷新时钟，图表自适应窗口大小

### 管理员端 (nepm-app)
- 登录认证（路由守卫）
- 公众监督反馈列表（分页、省份/城市/状态筛选）
- 反馈详情查看 + 指派网格员处理
- 统计数据管理：省分组检查、AQI 分布、趋势、其他数据

### 网格员端 (nepg-app)
- 手机号 + 密码登录
- 待处理任务列表
- 任务详情 + 实测数据提交（SO2、CO、SPM、实测等级）

### 公众监督员端 (neps-app)
- 注册 / 登录
- 选择所属网格（省 → 市）
- 提交空气质量反馈（AQI 等级预估 + 反馈描述）
- 历史反馈列表

## 快速开始

### 1. 数据库

```bash
# 创建数据库并导入初始数据
mysql -u root -p < env-supervision/init.sql
```

修改 `env-supervision/src/main/resources/application.yml` 中的数据库连接信息，或复制 `application-local.yml.example` 为 `application-local.yml` 填入你的密码。

### 2. 后端

```bash
cd env-supervision
# 使用 Maven 或 IDE 启动
mvn spring-boot:run
```

后端运行在 `http://localhost:8080`。

### 3. 前端

每个前端应用独立启动：

```bash
# 数据大屏
cd nepd-app && npm install && npm run dev    # http://localhost:3002

# 网格员端
cd nepg-app && npm install && npm run dev    # http://localhost:3001

# 管理员端
cd nepm-app && npm install && npm run dev    # http://localhost:8082

# 公众监督员端
cd neps-app && npm install && npm run dev    # http://localhost:3000
```

每个前端都已配置 Vite 代理，开发时自动将 API 请求转发到后端。

### 测试账号

数据库初始化脚本 `init.sql` 中包含测试数据，可在导入后自行设置密码。

## API 接口

| 模块 | 接口 | 方法 | 说明 |
|------|------|------|------|
| 统计 | `/statistics/totalFeedback` | GET | 反馈总数 |
| 统计 | `/statistics/totalMember` | GET | 网格员总数 |
| 统计 | `/statistics/getAqiGoodCount` | GET | 良好率(%) |
| 统计 | `/statistics/getProvinceCoverage` | GET | 省覆盖率(%) |
| 统计 | `/statistics/getCityCoverage` | GET | 市覆盖率(%) |
| 统计 | `/statistics/countByProvince` | GET | 各省反馈分布 |
| 统计 | `/statistics/countByEstimatedGrade` | GET | 各等级反馈分布 |
| 统计 | `/statistics/countByDate` | GET | 每日反馈趋势 |
| 统计 | `/statistics/countByState` | GET | 各状态反馈分布 |
| 反馈 | `/aqiFeedback/saveAqiFeedback` | POST | 提交反馈 |
| 反馈 | `/aqiFeedback/listAqiFeedbackByTelId` | GET | 按电话查反馈 |
| 反馈 | `/aqiFeedback/listAqiFeedbackPage` | POST | 分页查询反馈 |
| 反馈 | `/aqiFeedback/getAqiFeedbackById` | GET | 反馈详情 |
| 反馈 | `/aqiFeedback/assignMember` | POST | 指派网格员 |
| 反馈 | `/aqiFeedback/updateActualData` | POST | 更新实测数据 |
| 网格 | `/gridProvince/listAll` | GET | 省份列表 |
| 网格 | `/gridCity/listByProvinceId` | GET | 按省查城市 |
| 网格员 | `/gridMember/listByCityId` | GET | 按城市查网格员 |
| 监督员 | `/supervisor/register` | POST | 注册 |
| 监督员 | `/supervisor/getSupervisorByIdByPass` | POST |