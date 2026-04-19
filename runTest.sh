#!/bin/bash

echo "========================================"
echo "      PROTOCOL TEST RUNNER"
echo "========================================"

# Step 1: Compile everything
echo -e "\n[1] Compiling project..."

javac client/*.java server/*.java common/*.java protocols/*.java utils/*.java test/*.java

# Check if compilation failed
if [ $? -ne 0 ]; then
    echo -e "\n Compilation failed. Fix errors first."
    exit 1
fi

echo -e "\n Compilation successful"

# Step 2: Run protocol test
echo -e "\n[2] Running Protocol Tests...\n"

java test.protocolTest

echo -e "\n=========== TEST COMPLETE ==========="