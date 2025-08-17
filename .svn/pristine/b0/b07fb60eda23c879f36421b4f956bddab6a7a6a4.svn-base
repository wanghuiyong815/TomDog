# TomDog Web 服务器项目规划

## 1. 项目概述

本项目旨在开发一个功能类似于 Apache Tomcat 的轻量级、可扩展的 Web 服务器，命名为 "TomDog"。TomDog 将专注于提供一个稳定、高效的 Java Web 应用运行环境，支持静态资源处理和动态内容生成（基于 Servlet 技术）。该项目将采用模块化设计，易于扩展和维护。

## 2. 项目目标

*   **实现核心 HTTP 服务器功能**: 能够接收和解析 HTTP 请求，并返回正确的 HTTP 响应。
*   **支持静态资源服务**: 高效地提供 HTML, CSS, JavaScript, 图片等静态文件。
*   **实现 Servlet 容器**: 遵循 Java Servlet 规范（初期可选择部分核心规范），能够加载和执行 Servlet，处理动态请求。
*   **提供可扩展的架构**: 设计良好的架构，方便未来增加新功能，如 JSP 支持、WebSocket 等。
*   **易于配置和使用**: 提供简洁明了的配置方式，方便开发者部署和管理 Web 应用。

## 3. 核心功能列表

*   **HTTP/1.1 支持**:
    *   解析 HTTP 请求行、请求头、请求体。
    *   构建 HTTP 响应行、响应头、响应体。
    *   支持常见的 HTTP 方法 (GET, POST)。
*   **连接器 (Connector)**:
    *   基于 Sockets 监听指定端口。
    *   使用线程池管理客户端连接，支持高并发。
*   **静态资源处理器**:
    *   根据 URL 映射到文件系统中的特定目录。
    *   处理常见的 MIME 类型。
*   **Servlet 容器**:
    *   实现 Servlet API 的核心接口 (e.g., `HttpServlet`, `HttpServletRequest`, `HttpServletResponse`)。
    *   管理 Servlet 的生命周期 (加载, 初始化, 服务, 销毁)。
    *   根据 `web.xml` (或注解) 的配置，将 URL 映射到具体的 Servlet。
*   **Web 应用部署**:
    *   支持部署标准的 WAR (Web Application Archive) 文件或解压后的目录。
    *   实现独立的类加载器 (ClassLoader) 隔离不同的 Web 应用。
*   **会话管理 (Session Management)**:
    *   实现 `HttpSession`，支持基于 Cookie 的会话跟踪。

## 4. 项目架构设计

TomDog 将采用基于组件的模块化架构，主要包括以下几个核心组件：

*   **Server**: 代表整个 TomDog 服务器实例，是所有组件的顶层容器。
*   **Service**: 服务组件，一个 Server可以包含多个 Service。每个 Service 包含一个或多个 Connector 和一个 Container。
*   **Connector**: 连接器，负责处理外部连接。它监听特定端口，接收客户端请求，然后将请求传递给 Container 进行处理。这使得我们可以支持不同的协议（如 HTTP, AJP）。
*   **Container**: 容器，负责处理请求并生成响应。Container 是一个层次结构，包括：
    *   **Engine**: 引擎，处理来自所有 Connector 的请求。每个 Service 只有一个 Engine。
    *   **Host**: 主机，代表一个虚拟主机，可以部署多个 Web 应用。
    *   **Context**: 上下文，代表一个独立的 Web 应用。
    *   **Wrapper**: 包装器，代表一个单独的 Servlet 实例。

请求处理流程：
`Connector -> Engine -> Host -> Context -> Wrapper (Servlet)`

## 5. 技术栈选型

*   **编程语言**: Java 11 (或更高版本)
*   **构建工具**: Apache Maven 或 Gradle - 用于依赖管理和项目构建。
*   **核心库**:
    *   **Java Socket & NIO**: 用于网络通信。初期可使用 Blocking IO (BIO) 简化开发，后期转向 Non-blocking IO (NIO) 提升性能。
    *   **Java Concurrency Utilities**: 用于实现高性能的线程池。
*   **日志框架**: SLF4J + Logback - 提供灵活强大的日志记录功能。
*   **单元测试**: JUnit 5, Mockito - 保证代码质量。
*   **Servlet API**: `jakarta.servlet-api` - 作为项目依赖，用于实现 Servlet 容器。

## 6. 项目阶段与里程碑

我们将项目分为五个主要阶段，每个阶段都有明确的目标和交付物。

### **阶段一：基础 HTTP 服务器 (预计2周)**
*   **任务**:
    1.  创建项目结构 (使用 Maven/Gradle)。
    2.  实现一个简单的 Socket 服务器，监听指定端口。
    3.  解析 HTTP GET 请求（请求行和请求头）。
    4.  实现一个简单的静态资源处理器，能够返回指定目录下的 HTML 文件。
    5.  构建基本的 HTTP 响应。
*   **里程碑**: 能够通过浏览器访问 `http://localhost:8080/index.html` 并成功显示页面内容。

### **阶段二：多线程与重构 (预计2周)**
*   **任务**:
    1.  引入线程池来处理客户端连接，提高并发能力。
    2.  重构代码，抽象出 Connector 和 Container 的雏形。
    3.  实现更完善的 HTTP 请求解析和响应构建。
    4.  支持常见的 MIME 类型。
*   **里程碑**: 服务器能够稳定地同时处理多个静态资源请求。

### **阶段三：Servlet 容器核心 (预计4周)**
*   **任务**:
    1.  引入 Servlet API 依赖。
    2.  实现 `HttpServletRequest` 和 `HttpServletResponse` 的基本封装。
    3.  实现 Servlet 的加载和生命周期管理 (init, service, destroy)。
    4.  实现一个简单的 Context 容器，用于管理单个 Web 应用。
    5.  支持通过简单的配置（如硬编码或 properties 文件）将 URL 映射到 Servlet。
*   **里程碑**: 能够运行一个简单的 "Hello World" Servlet 并通过浏览器访问。

### **阶段四：完善 Web 应用功能 (预计3周)**
*   **任务**:
    1.  实现对 `web.xml` 的解析，支持 `servlet` 和 `servlet-mapping` 配置。
    2.  实现 `HttpSession`，完成会话管理。
    3.  实现 Web 应用的类加载器隔离机制。
    4.  支持部署解压后的 Web 应用目录。
*   **里程碑**: 能够部署一个简单的、包含多个 Servlet 和静态资源的 Web 应用。

### **阶段五：优化与扩展 (持续进行)**
*   **任务**:
    1.  引入日志框架 (SLF4J + Logback)。
    2.  编写单元测试和集成测试。
    3.  研究并尝试使用 NIO 代替 BIO 以提升性能。
    4.  完善错误处理和异常页面（如 404, 500）。
*   **里程碑**: 项目具备初步的稳定性和可维护性，并形成文档。

## 7. 风险管理

*   **技术复杂性**: Servlet 规范和 HTTP 协议细节繁多，可能导致实现偏差。
    *   **应对策略**: 严格遵循 RFC 和 Servlet 规范文档，初期只实现核心子集，通过充分的测试保证正确性。
*   **性能问题**: 初期基于 BIO 的模型可能存在性能瓶颈。
    *   **应对策略**: 在项目后期规划专门的性能优化阶段，引入 NIO 和其他性能调优技术。
*   **项目范围蔓延**: 不断增加新功能可能导致项目延期。
    *   **应对策略**: 严格遵守项目阶段规划，任何新需求都经过评估后纳入未来的迭代计划。

## 8. 项目交付物

*   **源代码**: 托管在 Git 仓库中的完整 Java 项目代码。
*   **文档**:
    *   `README.md`: 项目介绍、如何构建和运行。
    *   `schedule.md`: 本项目规划文档。
    *   核心模块的架构和设计文档。
*   **可执行包**: 一个可直接运行的 JAR 包或发布包。