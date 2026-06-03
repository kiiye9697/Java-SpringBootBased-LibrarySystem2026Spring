@echo off
chcp 65001 >nul
echo ==============================================
echo          停止图书管理系统服务
echo ==============================================
echo.

set "PORT1=8080"
set "PORT2=5173"
set "FOUND=0"

echo 正在检查并停止占用端口的进程...
echo ----------------------------------------------

:: 检查并停止端口 8080
for /f "tokens=5" %%i in ('netstat -ano ^| findstr /r /c:":%PORT1% "') do (
    set "PID=%%i"
    echo 找到占用端口 %PORT1% 的进程: PID=!PID!
    taskkill /f /pid !PID! >nul 2>&1
    if !errorlevel! equ 0 (
        echo   ✓ 已停止进程 !PID!
        set "FOUND=1"
    ) else (
        echo   ✗ 停止进程失败
    )
)

:: 检查并停止端口 5173
for /f "tokens=5" %%i in ('netstat -ano ^| findstr /r /c:":%PORT2% "') do (
    set "PID=%%i"
    echo 找到占用端口 %PORT2% 的进程: PID=!PID!
    taskkill /f /pid !PID! >nul 2>&1
    if !errorlevel! equ 0 (
        echo   ✓ 已停止进程 !PID!
        set "FOUND=1"
    ) else (
        echo   ✗ 停止进程失败
    )
)

echo.
if !FOUND! equ 0 (
    echo 未找到占用端口 %PORT1% 或 %PORT2% 的进程
) else (
    echo 已释放所有占用的端口
)

echo.
echo 按任意键退出...
pause >nul
