@echo off
echo ====================================
echo Downloading JSON Library
echo ====================================
echo.

echo Downloading json-20230227.jar from Maven Central...
echo.

powershell -Command "& {Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/json/json/20230227/json-20230227.jar' -OutFile 'json-20230227.jar'}"

if exist "json-20230227.jar" (
    echo.
    echo ====================================
    echo Download successful!
    echo ====================================
    echo.
    echo You can now run compile.bat to compile the application.
) else (
    echo.
    echo ====================================
    echo Download failed!
    echo ====================================
    echo.
    echo Please download manually from:
    echo https://repo1.maven.org/maven2/org/json/json/20230227/json-20230227.jar
    echo.
    echo Save it as: json-20230227.jar in this folder
)

echo.
pause
