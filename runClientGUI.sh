#!/bin/bash

echo "======================================"
echo " Starting GUI Client"
echo "======================================"

# Compile all Java files
echo "[INFO] Compiling project..."
javac common\*.java protocols\*.java utils\*.java server\*.java client\*.java gui\*.java

if [ $? -ne 0 ]; then
    echo "[ERROR] Compilation failed!"
    exit 1
fi

echo "[INFO] Compilation successful."

# Run GUI
echo "[INFO] Launching GUI..."
java gui.clientGui