@echo off
:: 图书管理系统启动脚本
setlocal enabledelayedexpansion
chcp 65001 >nul

echo.
echo ==============================================
echo          图书管理系统一键启动脚本
echo ==============================================
echo.

:: 初始化变量
set "ERROR_OCCURRED=0"
set "JAVA_FOUND=0"
set "MAVEN_FOUND=0"
set "NODE_FOUND=0"

:: 步骤1: 检查并释放端口
echo [1/5] 检查并释放端口...
echo ----------------------------------------------

set "PORT1=8080"
set "PORT2=5173"

:: 检查并停止端口 8080
for /f "tokens=5" %%i in ('netstat -ano ^| findstr /r /c:":%PORT1% " 2^>nul') do (
    set "PID=%%i"
    echo 发现端口 %PORT1% 被占用，正在释放...
    taskkill /f /pid !PID! >nul 2>&1
    if !errorlevel! equ 0 (
        echo   ✓ 已释放端口 %PORT1%
    )
)

:: 检查并停止端口 5173
for /f "tokens=5" %%i in ('netstat -ano ^| findstr /r /c:":%PORT2% " 2^>nul') do (
    set "PID=%%i"
    echo 发现端口 %PORT2% 被占用，正在释放...
    taskkill /f /pid !PID! >nul 2>&1
    if !errorlevel! equ 0 (
        echo   ✓ 已释放端口 %PORT2%
    )
)
echo.

:: 步骤2: 检查系统环境
echo [2/5] 检查系统环境...
echo ----------------------------------------------

echo 检查 Java...
for /f "tokens=*" %%i in ('where java 2^>nul') do (
    set "JAVA_PATH=%%i"
    set "JAVA_FOUND=1"
)

if !JAVA_FOUND! equ 1 (
    for /f "tokens=3" %%i in ('java -version 2^>&1 ^| findstr /i "version"') do (
        set "JAVA_VER=%%i"
        set "JAVA_VER=!JAVA_VER:"=!"
    )
    echo   ✓ Java 已安装: !JAVA_VER!
) else (
    echo   ✗ Java 未安装
    set "ERROR_OCCURRED=1"
)

echo 检查 Maven...
for /f "tokens=*" %%i in ('where mvn 2^>nul') do (
    set "MAVEN_PATH=%%i"
    set "MAVEN_FOUND=1"
)

if !MAVEN_FOUND! equ 1 (
    for /f "tokens=3" %%i in ('mvn -v ^| findstr /i "Maven"') do (
        set "MAVEN_VER=%%i"
    )
    echo   ✓ Maven 已安装: !MAVEN_VER!
) else (
    echo   ✗ Maven 未安装
    set "ERROR_OCCURRED=1"
)

echo 检查 Node.js...
for /f "tokens=*" %%i in ('where node 2^>nul') do (
    set "NODE_PATH=%%i"
    set "NODE_FOUND=1"
)

if !NODE_FOUND! equ 1 (
    for /f "tokens=*" %%i in ('node -v') do (
        set "NODE_VER=%%i"
    )
    echo   ✓ Node.js 已安装: !NODE_VER!
) else (
    echo   ✗ Node.js 未安装
    set "ERROR_OCCURRED=1"
)
echo.

:: 如果有缺失的环境
if !ERROR_OCCURRED! equ 1 (
    echo ==============================================
    echo            需要安装缺失的依赖
    echo ==============================================
    echo.
    echo 请安装以下工具：
    echo.
    echo [1] Java JDK 21+
    echo     下载地址: https://www.oracle.com/java/technologies/downloads/#java21
    echo     或使用 OpenJDK: https://jdk.java.net/21/
    echo.
    echo [2] Apache Maven 3.9+
    echo     下载地址: https://maven.apache.org/download.cgi
    echo.
    echo [3] Node.js 18+ (包含 npm)
    echo     下载地址: https://nodejs.org/
    echo.
    echo 按任意键退出...
    pause >nul
    exit /b 1
)

:: 步骤3: 检查项目目录
echo [3/5] 检查项目目录...
echo ----------------------------------------------
if not exist "backend" (
    echo   ✗ 未找到 backend 目录
    pause
    exit /b 1
)
echo   ✓ backend 目录存在

if not exist "frontend" (
    echo   ✗ 未找到 frontend 目录
    pause
    exit /b 1
)
echo   ✓ frontend 目录存在
echo.

:: 步骤4: 安装项目依赖
echo [4/5] 安装项目依赖...
echo ----------------------------------------------

echo 检查后端依赖...
cd backend
if not exist "target" (
    echo   首次启动，正在下载 Maven 依赖...
    mvn clean compile -q
    if !errorlevel! equ 0 (
        echo   ✓ 后端依赖安装成功
    ) else (
        echo   ✗ 后端依赖安装失败
        pause
        exit /b 1
    )
) else (
    echo   ✓ 后端依赖已存在
)
cd ..

echo.
echo 检查前端依赖...
cd frontend
if not exist "node_modules" (
    echo   首次启动，正在下载 npm 依赖...
    npm install --silent
    if !errorlevel! equ 0 (
        echo   ✓ 前端依赖安装成功
    ) else (
        echo   ✗ 前端依赖安装失败
        pause
        exit /b 1
    )
) else (
    echo   ✓ 前端依赖已存在
)
cd ..
echo.

:: 步骤5: 启动服务
echo [5/5] 启动服务...
echo ----------------------------------------------
echo.

echo 启动后端服务 (端口: 8080)...
start "后端服务 - Spring Boot" cmd /k "cd backend && mvn spring-boot:run"

echo 等待后端服务启动...
timeout /t 15 /nobreak >nul

echo 启动前端服务 (端口: 5173)...
start "前端服务 - Vue" cmd /k "cd frontend && npm run dev"

echo.
echo ==============================================
echo              启动完成！
echo ==============================================
echo.
echo 服务已启动，请等待片刻后访问：
echo.
echo   前端页面: http://localhost:5173
echo   后端API: http://localhost:8080
echo   H2控制台: http://localhost:8080/h2-console
echo.
echo 按任意键退出此窗口...
pause >nul
