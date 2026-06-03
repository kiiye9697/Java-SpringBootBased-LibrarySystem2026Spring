<#
.SYNOPSIS
图书管理系统一键启动脚本

.DESCRIPTION
同时启动Spring Boot后端服务和Vue前端服务

.NOTES
需要预先安装:
- JDK 21+
- Maven 3.9+
- Node.js 18+
#>

$ErrorActionPreference = "Stop"

Write-Host "==============================================" -ForegroundColor Cyan
Write-Host "          图书管理系统一键启动脚本" -ForegroundColor Cyan
Write-Host "==============================================" -ForegroundColor Cyan
Write-Host ""

# 检查Java环境
Write-Host "正在检查环境..." -ForegroundColor Gray
try {
    $javaVersion = java -version 2>&1 | Select-Object -First 1
    if (-not $javaVersion) {
        throw "未找到Java"
    }
    Write-Host "✓ Java环境已找到: $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "ERROR: 未找到Java环境，请先安装JDK 21或更高版本" -ForegroundColor Red
    Read-Host "按任意键退出..."
    exit 1
}

# 检查Maven环境
try {
    $mavenVersion = mvn -v | Select-Object -First 1
    if (-not $mavenVersion) {
        throw "未找到Maven"
    }
    Write-Host "✓ Maven环境已找到: $mavenVersion" -ForegroundColor Green
} catch {
    Write-Host "ERROR: 未找到Maven环境，请先安装Maven" -ForegroundColor Red
    Read-Host "按任意键退出..."
    exit 1
}

# 检查Node.js环境
try {
    $nodeVersion = node -v
    if (-not $nodeVersion) {
        throw "未找到Node.js"
    }
    Write-Host "✓ Node.js环境已找到: $nodeVersion" -ForegroundColor Green
} catch {
    Write-Host "ERROR: 未找到Node.js环境，请先安装Node.js" -ForegroundColor Red
    Read-Host "按任意键退出..."
    exit 1
}

Write-Host ""
Write-Host "==============================================" -ForegroundColor Cyan
Write-Host "环境检查通过，开始启动服务..." -ForegroundColor Cyan
Write-Host "==============================================" -ForegroundColor Cyan
Write-Host ""

# 启动后端服务
Write-Host "[1/2] 启动后端服务 (端口: 8080)" -ForegroundColor Yellow
$backendProcess = Start-Process -FilePath "cmd.exe" -ArgumentList "/c cd backend && mvn spring-boot:run" -PassThru -WindowStyle Normal
Write-Host "后端服务进程ID: $($backendProcess.Id)" -ForegroundColor Gray

# 等待后端启动
Write-Host "等待后端服务启动... (15秒)" -ForegroundColor Gray
Start-Sleep -Seconds 15

# 启动前端服务
Write-Host "[2/2] 启动前端服务 (端口: 5173)" -ForegroundColor Yellow
$frontendProcess = Start-Process -FilePath "cmd.exe" -ArgumentList "/c cd frontend && npm install && npm run dev" -PassThru -WindowStyle Normal
Write-Host "前端服务进程ID: $($frontendProcess.Id)" -ForegroundColor Gray

Write-Host ""
Write-Host "==============================================" -ForegroundColor Cyan
Write-Host "启动命令已执行，请等待服务启动完成" -ForegroundColor Cyan
Write-Host "==============================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "后端服务地址: http://localhost:8080" -ForegroundColor Green
Write-Host "前端页面地址: http://localhost:5173" -ForegroundColor Green
Write-Host "H2控制台地址: http://localhost:8080/h2-console" -ForegroundColor Green
Write-Host ""
Write-Host "按任意键退出..." -ForegroundColor Gray
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
