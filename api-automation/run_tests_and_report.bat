@echo off
cd /d "D:\work branch\api-automation"

echo ========================================
echo Running Tests with Allure Results...
echo ========================================
REM Try using full Maven path or local mvn
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo Maven not found in PATH. Try running from Eclipse IDE or add Maven to PATH.
    echo.
    echo Quick setup:
    echo 1. Open Eclipse IDE
    echo 2. Right-click on project
    echo 3. Run As ^> Maven test
    exit /b 1
)

REM Run tests
mvn clean test

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo Generating Allure Report...
    echo ========================================
    mvn allure:report

    echo.
    echo ========================================
    echo Report Generated Successfully!
    echo ========================================
    echo Location: D:\work branch\api-automation\target\allure-report\index.html
    echo.
    pause
) else (
    echo Test execution failed!
    pause
    exit /b 1
)
