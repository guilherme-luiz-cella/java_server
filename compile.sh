#!/bin/bash

echo "Compiling Java files..."

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all Java files
javac -d bin src/tcp/*.java src/udp/*.java src/*.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation complete!"
    echo ""
    echo "To run the servers:"
    echo "  TCP Server: java -cp bin tcp.TCPServer"
    echo "  UDP Server: java -cp bin udp.UDPServer"
    echo ""
    echo "To run the clients:"
    echo "  TCP Client: java -cp bin tcp.TCPClient [num_messages]"
    echo "  UDP Client: java -cp bin udp.UDPClient [num_messages]"
    echo ""
    echo "To run performance comparison:"
    echo "  java -cp bin PerformanceComparison"
else
    echo "✗ Compilation failed!"
    exit 1
fi
