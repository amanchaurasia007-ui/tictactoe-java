@echo off
echo Tic Tac Toe Game Server
echo ======================
echo.

REM Compile if needed
if not exist "TicTacToeBackend.class" (
    echo Compiling Java files...
    javac *.java
    if errorlevel 1 (
        echo Compilation failed!
        pause
        exit /b 1
    )
)

REM Run server
echo Starting server on http://localhost:8080
echo Press Ctrl+C to stop
echo.
java TicTacToeBackend

echo.
echo Server stopped.
pause
