#!/bin/bash

echo "================================="
echo "      STARTING SERVER"
echo "================================="

# Compile
javac client/*.java server/*.java common/*.java protocols/*.java utils/*.java

# Run server
java server.serverMain