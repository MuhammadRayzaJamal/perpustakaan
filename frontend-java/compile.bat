@echo off
echo ====================================
echo Compiling KEVBOOK Java Desktop App
echo ====================================
echo.

REM Check if json-20230227.jar exists
if not exist "json-20230227.jar" (
    echo Error: json-20230227.jar not found!
    echo.
    echo Please download json-20230227.jar from:
    echo https://repo1.maven.org/maven2/org/json/json/20230227/json-20230227.jar
    echo.
    echo Place it in the frontend-java folder and run this script again.
    echo.
    pause
    exit /b 1
)

echo Compiling LoginFrame.java...
javac -cp ".;json-20230227.jar" LoginFrame.java
if errorlevel 1 (
    echo Failed to compile LoginFrame.java
    pause
    exit /b 1
)

echo Compiling MainFrame.java...
javac -cp ".;json-20230227.jar" MainFrame.java
if errorlevel 1 (
    echo Failed to compile MainFrame.java
    pause
    exit /b 1
)

echo.
echo ====================================
echo Compilation successful!
echo ====================================
echo.
echo You can now run the application using run.bat
pause
