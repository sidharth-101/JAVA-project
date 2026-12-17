@echo off
setlocal enabledelayedexpansion
title Campus Varsity Sports Management System

echo =========================================================================
echo   CAMPUS VARSITY SPORTS TEAM MANAGEMENT SYSTEM
echo   Course: 26MCA1L211 - Java and Web Programming Practical
echo =========================================================================
echo.

cd /d "%~dp0"

echo [*] Checking Java Installation...
where javac >nul 2>nul
if %ERRORLEVEL% neq 0 (
    echo [ERROR] Java Compiler (javac) not found in PATH!
    echo Please make sure JDK is installed and configured in your environment variables.
    pause
    exit /b 1
)

echo [*] Compiling Java Source Files...
if not exist "bin" mkdir "bin"

javac -encoding UTF-8 -d bin -sourcepath src src/com/campus/sports/Main.java
if %ERRORLEVEL% neq 0 (
    echo [ERROR] Compilation failed. Please check errors above.
    pause
    exit /b 1
)
echo [OK] Compilation successful!
echo.

:MENU
echo -------------------------------------------------------------------------
echo Select an option to run:
echo -------------------------------------------------------------------------
echo  1. Launch Java Sports Web Server (http://localhost:8080) + Open Browser
echo  2. Run Academic Automated Test Suite (Verify Phase 1, 2, 3, 4 for Teacher)
echo  3. Launch Interactive Terminal Console (CLI Management Mode)
echo  4. Open Web Application directly in Browser (Standalone Mode)
echo  5. Exit
echo -------------------------------------------------------------------------
set /p choice="Enter your choice (1-5) [Default 1]: "

if "%choice%"=="" set choice=1
if "%choice%"=="1" goto RUN_SERVER
if "%choice%"=="2" goto RUN_TESTS
if "%choice%"=="3" goto RUN_CLI
if "%choice%"=="4" goto OPEN_HTML
if "%choice%"=="5" goto EXIT_PROG

echo Invalid option selected.
goto MENU

:RUN_SERVER
echo.
echo [*] Starting Embedded Java HTTP Server with Servlets on Port 8080...
start "" http://localhost:8080
java -cp bin com.campus.sports.server.SportsAppServer
goto MENU

:RUN_TESTS
echo.
echo [*] Running Academic Evaluation Test Suite...
java -cp bin com.campus.sports.Main --test
echo.
pause
goto MENU

:RUN_CLI
echo.
echo [*] Launching Interactive Terminal Management Console...
java -cp bin com.campus.sports.Main
goto MENU

:OPEN_HTML
echo.
echo [*] Opening campus_sports_app.html in your default browser...
start "" "%~dp0campus_sports_app.html"
goto MENU

:EXIT_PROG
echo.
echo Thank you for using Campus Varsity Sports Management System.
exit /b 0
