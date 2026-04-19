#!/bin/bash

echo "======================================"
echo " Starting Server"
echo "======================================"

# Compile all Java files
echo "[INFO] Compiling project..."
javac common\*.java protocols\*.java utils\*.java server\*.java client\*.java gui\*.java

if [ $? -ne 0 ]; then
    echo "[ERROR] Compilation failed!"
    exit 1
fi

echo "[INFO] Compilation successful."

# Run server
echo "[INFO] Running server..."
java server.serverMain