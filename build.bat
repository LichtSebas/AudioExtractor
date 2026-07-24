@echo off
echo ===========================================
echo   Compilando AudioExtractor Pro...
echo ===========================================

if not exist "out\production" mkdir "out\production"
if not exist "dist" mkdir "dist"

javac -d out/production src/App.java src/gui/*.java src/logic/*.java
if %errorlevel% neq 0 (
    echo Error durante la compilacion.
    pause
    exit /b %errorlevel%
)

set "JAR_CMD=jar"
where jar >nul 2>nul
if %errorlevel% neq 0 (
    if exist "%JAVA_HOME%\bin\jar.exe" (
        set "JAR_CMD=%JAVA_HOME%\bin\jar.exe"
    ) else if exist "C:\Program Files\Java\jdk-25\bin\jar.exe" (
        set "JAR_CMD=C:\Program Files\Java\jdk-25\bin\jar.exe"
    )
)

"%JAR_CMD%" cfe dist/AudioExtractor.jar App -C out/production .
if %errorlevel% neq 0 (
    echo Error al crear el archivo JAR.
    pause
    exit /b %errorlevel%
)

echo.
echo ===========================================
echo   !JAR generado con exito en dist/AudioExtractor.jar!
echo ===========================================
pause

