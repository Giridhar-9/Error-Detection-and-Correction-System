#!/bin/bash

echo "======================================"
echo " Starting CLI Client"
echo "======================================"

# Compile all Java files
echo "[INFO] Compiling project..."
javac common\*.java protocols\*.java utils\*.java server\*.java client\*.java gui\*.java

if [ $? -ne 0 ]; then
    echo "[ERROR] Compilation failed!"
    exit 1
fi

echo "[INFO] Compilation successful."

# Run CLI client
echo "[INFO] Running CLI client..."
java client.clientMain