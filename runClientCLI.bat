@echo off
echo ======================================
echo  Starting CLI Client
echo ======================================

echo [INFO] Compiling project...
javac common\*.java protocols\*.java utils\*.java server\*.java client\*.java gui\*.java

if %errorlevel% neq 0 (
    echo [ERROR] Compilation failed!
    pause
    exit /b
)

echo [INFO] Compilation successful.
echo [INFO] Running CLI client...

java client.clientMain

pause