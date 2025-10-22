@echo off

echo Compiling Java files...

REM Create bin directory if it doesn't exist
if not exist bin mkdir bin

REM Compile all Java files
javac -d bin src\tcp\*.java src\udp\*.java src\*.java

if %errorlevel% equ 0 (
    echo.
    echo Compilation complete!
    echo.
    echo To run the servers:
    echo   TCP Server: java -cp bin tcp.TCPServer
    echo   UDP Server: java -cp bin udp.UDPServer
    echo.
    echo To run the clients:
    echo   TCP Client: java -cp bin tcp.TCPClient [num_messages]
    echo   UDP Client: java -cp bin udp.UDPClient [num_messages]
    echo.
    echo To run performance comparison:
    echo   java -cp bin PerformanceComparison
) else (
    echo.
    echo Compilation failed!
    exit /b 1
)
