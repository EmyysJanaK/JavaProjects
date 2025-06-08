#!/bin/bash
echo "[*] Compiling user code..."
javac usercode/UserProgram.java

echo "[*] Compiling sandbox..."
javac -d build src/sandbox/*.java

echo "[*] Running sandbox executor..."
java -cp build sandbox.SandboxExecutor
