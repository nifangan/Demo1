# SpringBoot-Vue全栈项目

## 项目介绍

这是一个基于SpringBoot和Vue的全栈实训项目，采用前后端分离架构设计，提供了完整的Web应用开发示例。

## 项目结构

```
sb--vue/
├── back/             # SpringBoot后端项目
│   ├── src/          # 后端源代码
│   ├── pom.xml       # Maven依赖配置
│   └── ...
├── sb-pre/           # Vue前端项目
│   ├── src/          # 前端源代码
│   │   ├── api/      # API请求封装
│   │   ├── assets/   # 静态资源
│   │   ├── components/ # Vue组件
│   │   ├── router/   # 路由配置
│   │   ├── views/    # 页面视图
│   │   ├── App.vue   # 根组件
│   │   └── main.js   # 入口文件
│   ├── package.json  # NPM依赖配置
│   └── ...
```

## 技术栈

### 后端技术栈
- **框架**: Spring Boot 3.1.9
- **编程语言**: Java 17
- **持久层**: MyBatis-Plus 3.5.9
- **数据库**: MySQL 8.0
- **数据库连接池**: Druid 1.2.23
- **工具类库**: Hutool 5.8.16
- **构建工具**: Maven

### 前端技术栈
- **框架**: Vue 2.6.14
- **路由**: Vue Router 3.5.1
- **UI组件库**: Element UI 2.15.14
- **HTTP客户端**: Axios 1.11.0
- **构建工具**: Vue CLI 5.0.0

## 开发环境要求

### 后端环境
- JDK 17 或更高版本
- Maven 3.6+ 或更高版本
- MySQL 8.0 或更高版本

### 前端环境
- Node.js 14+ 或更高版本
- npm 6+ 或更高版本

## 安装与运行

### 后端服务

1. 克隆项目到本地
```bash
git clone <项目仓库地址>
cd sb--vue/back
```

2. 配置数据库
- 创建数据库
- 修改 `application.properties` 或 `application.yml` 中的数据库连接信息

3. 构建并运行后端服务
```bash
# 构建项目
mvn clean package

# 运行服务
java -jar target/springboot-vue-back-0.0.1-SNAPSHOT.jar
```

### 前端服务

1. 进入前端项目目录
```bash
cd sb--vue/sb-pre
```

2. 安装依赖
```bash
npm install
```

3. 开发环境运行
```bash
npm run serve
```

4. 生产环境构建
```bash
npm run build
```

## API接口说明

后端提供RESTful API接口，前端通过Axios进行调用。具体接口详情请参考API文档或后端代码中的Controller类。

## 项目配置

### 后端配置
- 数据库配置：配置文件位于 `src/main/resources/application.properties`
- 端口配置：默认为8080，可在配置文件中修改

### 前端配置
- 代理配置：可在 `vue.config.js` 中配置API代理
- 路由配置：位于 `src/router` 目录下

## 注意事项

1. 确保开发环境中的JDK、Node.js版本符合要求
2. 确保MySQL数据库服务正常运行并已创建相应数据库
3. 前端开发环境运行时，需要后端服务同时启动以提供API支持

## License

MIT
