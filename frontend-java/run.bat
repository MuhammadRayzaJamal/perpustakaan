@echo off
echo ====================================
echo Running KEVBOOK Java Desktop App
echo ====================================
echo.

REM Check if compiled classes exist
if not exist "LoginFrame.class" (
    echo Error: Application not compiled yet!
    echo Please run compile.bat first.
    echo.
    pause
    exit /b 1
)

echo Starting application...
echo.
echo Make sure the backend server is running at http://localhost:8080
echo.

java -cp ".;json-20230227.jar" LoginFrame

pause
