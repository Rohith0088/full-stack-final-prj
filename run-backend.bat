@echo off
REM Quick setup script to add Java and Maven to PATH and start backend

echo Checking for Java...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Java not in PATH. Adding to PATH...
    if exist "C:\Program Files\Java\latest" (
        set JAVA_HOME=C:\Program Files\Java\latest
        set PATH=%JAVA_HOME%\bin;%PATH%
        echo Java path set: %JAVA_HOME%
    ) else (
        echo ERROR: Java not found. Install from: https://adoptium.net/temurin/
        exit /b 1
    )
)

echo Checking for Maven...
mvn -v >nul 2>&1
if %errorlevel% neq 0 (
    echo Maven not in PATH. Looking for installation...
    if exist "C:\tools\maven" (
        set M2_HOME=C:\tools\maven
        set PATH=%M2_HOME%\bin;%PATH%
        echo Maven path set: %M2_HOME%
    ) else if exist "C:\Program Files\Maven" (
        set M2_HOME=C:\Program Files\Maven
        set PATH=%M2_HOME%\bin;%PATH%
        echo Maven path set: %M2_HOME%
    ) else (
        echo ERROR: Maven not found. Install from: https://maven.apache.org/download.cgi
        exit /b 1
    )
)

echo.
echo Verifying installations...
java -version
mvn -v

echo.
echo Starting Spring Boot backend...
cd backend-springboot
mvn spring-boot:run
