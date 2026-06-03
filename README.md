# 图书管理系统

基于 Spring Boot + Vue3 的前后端分离图书管理系统。

## 技术栈

### 后端技术
| 技术 | 版本 | 说明 |
|------|------|------|
| Java | 21 | 编程语言 |
| Spring Boot | 3.2.0 | 后端框架 |
| Spring Data JPA | 3.2.0 | 数据访问层 |
| H2 Database | 2.2.x | 内存数据库 |
| Element Plus | 2.x | UI组件库（前端） |

### 前端技术
| 技术 | 版本 | 说明 |
|------|------|------|
| Vue | 3.4.x | 前端框架 |
| Vue Router | 4.3.x | 路由管理 |
| Element Plus | 2.5.x | UI组件库 |
| Axios | 1.6.x | HTTP客户端 |
| Vite | 5.4.x | 构建工具 |

## 项目结构

```
SpringBoot/
├── backend/                    # 后端服务
│   ├── src/main/java/com/example/library/
│   │   ├── controller/        # REST API 控制层
│   │   │   ├── BookController.java
│   │   │   └── BorrowRecordController.java
│   │   ├── service/           # 业务逻辑层
│   │   │   ├── BookService.java
│   │   │   └── BorrowRecordService.java
│   │   ├── repository/        # 数据访问层
│   │   │   ├── BookRepository.java
│   │   │   └── BorrowRecordRepository.java
│   │   ├── entity/            # JPA 实体类
│   │   │   ├── Book.java
│   │   │   └── BorrowRecord.java
│   │   ├── dto/               # 数据传输对象
│   │   │   ├── request/       # 请求DTO
│   │   │   └── response/      # 响应DTO
│   │   ├── config/            # 配置类
│   │   │   └── WebConfig.java
│   │   ├── exception/         # 异常处理
│   │   │   ├── GlobalExceptionHandler.java
│   │   │   └── BusinessException.java
│   │   └── LibraryManagementApplication.java
│   ├── src/main/resources/
│   │   └── application.yml    # 应用配置
│   └── pom.xml                # Maven 配置
├── frontend/                   # 前端应用
│   ├── src/
│   │   ├── views/             # 页面组件
│   │   │   ├── Home.vue
│   │   │   ├── BookList.vue
│   │   │   ├── AddBook.vue
│   │   │   ├── EditBook.vue
│   │   │   ├── BorrowList.vue
│   │   │   └── AddBorrow.vue
│   │   ├── api/               # API 封装
│   │   │   └── index.js
│   │   ├── router/            # 路由配置
│   │   │   └── index.js
│   │   ├── App.vue            # 根组件
│   │   └── main.js            # 入口文件
│   ├── index.html
│   ├── package.json
│   └── vite.config.js         # Vite 配置
├── start.bat                  # 一键启动脚本
├── stop.bat                   # 停止脚本
└── README.md
```

## 类图设计

### 实体类关系图

```mermaid
erDiagram
    BOOK ||--o{ BORROW_RECORD : has
    BOOK {
        Long id PK
        String title
        String author
        String isbn
        String category
        String description
        LocalDate publishDate
        Integer stock
        Boolean available
    }
    BORROW_RECORD {
        Long id PK
        Long bookId FK
        String borrowerName
        LocalDate borrowDate
        LocalDate returnDate
        Boolean returned
    }
```

### 后端架构层次图

```mermaid
flowchart TD
    A[客户端请求] --> B[Controller层]
    B --> C[Service层]
    C --> D[Repository层]
    D --> E[(数据库)]
    E --> D
    D --> C
    C --> B
    B --> A
```

## API 接口文档

### 图书管理接口

| 接口 | 方法 | 描述 |
|------|------|------|
| `/api/books` | GET | 获取所有图书 |
| `/api/books/{id}` | GET | 根据ID获取图书 |
| `/api/books` | POST | 创建新图书 |
| `/api/books/{id}` | PUT | 更新图书信息 |
| `/api/books/{id}` | DELETE | 删除图书 |
| `/api/books/search?keyword=xxx` | GET | 搜索图书 |
| `/api/books/available` | GET | 获取可借阅图书 |

### 借阅管理接口

| 接口 | 方法 | 描述 |
|------|------|------|
| `/api/borrows` | GET | 获取所有借阅记录 |
| `/api/borrows/{id}` | GET | 根据ID获取借阅记录 |
| `/api/borrows` | POST | 创建借阅记录 |
| `/api/borrows/{id}/return` | PUT | 归还图书 |
| `/api/borrows/{id}` | DELETE | 删除借阅记录 |
| `/api/borrows/search?keyword=xxx` | GET | 搜索借阅记录 |
| `/api/borrows/borrowing` | GET | 获取未归还记录 |

## 数据库配置

### 数据库连接信息

| 配置项 | 值 |
|--------|------|
| 数据库类型 | H2 内存数据库 |
| 数据库名 | librarydb |
| 用户名 | sa |
| 密码 | 空 |
| JDBC URL | `jdbc:h2:mem:librarydb` |

### H2 控制台

访问地址：`http://localhost:8080/h2-console`

## 快速开始

### 环境要求

- Java JDK 21+
- Maven 3.9+
- Node.js 18+

### 启动方式

#### 方式一：使用一键启动脚本（推荐）

```bash
# 双击运行或命令行执行
start.bat
```

#### 方式二：手动启动

**启动后端服务：**
```bash
cd backend
mvn spring-boot:run
```

**启动前端服务：**
```bash
cd frontend
npm install
npm run dev
```

### 访问地址

| 服务 | 地址 |
|------|------|
| 前端页面 | http://localhost:5173 |
| 后端API | http://localhost:8080 |
| H2控制台 | http://localhost:8080/h2-console |

## 功能特性

### 图书管理
- ✅ 图书列表展示
- ✅ 添加图书
- ✅ 编辑图书
- ✅ 删除图书
- ✅ 图书搜索
- ✅ 库存管理

### 借阅管理
- ✅ 借阅记录列表
- ✅ 借阅图书
- ✅ 归还图书
- ✅ 删除借阅记录
- ✅ 借阅搜索

### 首页统计
- ✅ 图书总数统计
- ✅ 借阅记录统计
- ✅ 快捷操作入口

## 配置说明

### 后端配置 (application.yml)

```yaml
server:
  port: 8080
  servlet:
    encoding:
      charset: UTF-8
      enabled: true
      force: true

spring:
  datasource:
    url: jdbc:h2:mem:librarydb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
    driver-class-name: org.h2.Driver
    username: sa
    password:
  
  h2:
    console:
      enabled: true
      path: /h2-console

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true
```

### 前端配置 (vite.config.js)

```javascript
export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  }
})
```

## 代码规范

### Java 代码规范
- 使用 Lombok 简化代码
- 遵循 Spring Boot 最佳实践
- 使用 DTO 进行数据传输
- 统一异常处理
- RESTful API 设计

### Vue 代码规范
- 使用 Composition API
- 组件化开发
- 统一 API 封装
- 响应式数据管理

## 许可证

MIT License
