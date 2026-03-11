@echo off
echo ========================================
echo Compiling City Bookshop Management System
echo ========================================

cd src
javac -d ..\bin -encoding UTF-8 main\*.java model\*.java service\*.java util\*.java ui\*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo Compilation successful!
    echo ========================================
    echo.
    echo To run the application, use: run.bat
) else (
    echo.
    echo ========================================
    echo Compilation failed! Please check errors above.
    echo ========================================
)

pause
