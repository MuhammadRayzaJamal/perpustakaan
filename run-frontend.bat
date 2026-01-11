@echo off
echo ===============================================
echo KEVBOOK Library - Kompilasi Frontend Java
echo ===============================================
echo.

set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;%PATH%

cd frontend-java

echo Mendownload JSON library...
if not exist json-20231013.jar (
    curl -L -o json-20231013.jar https://repo1.maven.org/maven2/org/json/json/20231013/json-20231013.jar
)

echo.
echo Kompilasi file Java...
"%JAVA_HOME%\bin\javac.exe" -cp json-20231013.jar LoginFrame.java MainFrame.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ===============================================
    echo Kompilasi berhasil!
    echo ===============================================
    echo.
    echo Menjalankan aplikasi...
    echo.
    "%JAVA_HOME%\bin\java.exe" -cp .;json-20231013.jar LoginFrame
) else (
    echo.
    echo ===============================================
    echo Kompilasi gagal!
    echo ===============================================
    pause
)
