# Quick setup script to add Java and Maven to PATH and start backend

Write-Host "Checking for Java..."
try {
    java -version *>&1 | Out-Null
    Write-Host "✅ Java found in PATH"
} catch {
    Write-Host "Java not in PATH. Searching for installation..."
    if (Test-Path "C:\Program Files\Java\latest\bin\java.exe") {
        Write-Host "Found Java at: C:\Program Files\Java\latest"
        $env:JAVA_HOME = "C:\Program Files\Java\latest"
        $env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
        Write-Host "✅ Java PATH updated"
    } elseif (Test-Path "C:\Program Files\Java\jdk-24\bin\java.exe") {
        Write-Host "Found JDK-24 at: C:\Program Files\Java\jdk-24"
        $env:JAVA_HOME = "C:\Program Files\Java\jdk-24"
        $env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
        Write-Host "✅ Java PATH updated"
    } else {
        Write-Host "❌ Java not found. Install from: https://adoptium.net/temurin/releases/?version=17"
        exit 1
    }
}

Write-Host "`nChecking for Maven..."
try {
    mvn -v *>&1 | Out-Null
    Write-Host "✅ Maven found in PATH"
} catch {
    Write-Host "Maven not in PATH. Searching for installation..."
    if (Test-Path "C:\tools\maven\bin\mvn.cmd") {
        Write-Host "Found Maven at: C:\tools\maven"
        $env:M2_HOME = "C:\tools\maven"
        $env:PATH = "$env:M2_HOME\bin;$env:PATH"
        Write-Host "✅ Maven PATH updated"
    } elseif (Test-Path "C:\Program Files\Maven\bin\mvn.cmd") {
        Write-Host "Found Maven at: C:\Program Files\Maven"
        $env:M2_HOME = "C:\Program Files\Maven"
        $env:PATH = "$env:M2_HOME\bin;$env:PATH"
        Write-Host "✅ Maven PATH updated"
    } else {
        Write-Host "❌ Maven not found. Install from: https://maven.apache.org/download.cgi"
        Write-Host "Extract to: C:\tools\maven"
        exit 1
    }
}

Write-Host "`n--- Verifying Installations ---"
java -version
Write-Host ""
mvn -v

Write-Host "`n--- Starting AgriTech Backend ---"
Write-Host "Navigating to backend-springboot..."
cd backend-springboot

Write-Host "Starting Spring Boot application..."
Write-Host "Backend will run at: http://localhost:5000"
Write-Host "`nPress Ctrl+C to stop the server."
Write-Host ""

mvn spring-boot:run
