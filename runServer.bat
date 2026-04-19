@echo off
echo ======================================
echo  Starting Server
echo ======================================

echo [INFO] Compiling project...
javac common\*.java protocols\*.java utils\*.java server\*.java client\*.java gui\*.java

if %errorlevel% neq 0 (
    echo [ERROR] Compilation failed!
    pause
    exit /b
)

echo [INFO] Compilation successful.
echo [INFO] Running server...

java server.serverMain

pause