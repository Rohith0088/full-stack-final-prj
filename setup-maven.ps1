# Download and setup Maven automatically

$MavenVersion = "3.9.8"
$DownloadUrl = "https://archive.apache.org/dist/maven/maven-3/$MavenVersion/binaries/apache-maven-$MavenVersion-bin.zip"
$InstallPath = "C:\tools\maven"
$ZipPath = "$env:TEMP\maven-$MavenVersion-bin.zip"

Write-Host "Downloading Maven $MavenVersion..."
Write-Host "URL: $DownloadUrl"

# Create tools directory if it doesn't exist
if (-not (Test-Path "C:\tools")) {
    New-Item -ItemType Directory -Path "C:\tools" -Force | Out-Null
    Write-Host "Created C:\tools directory"
}

# Download Maven
try {
    [Net.ServicePointManager]::SecurityProtocol = [Net.ServicePointManager]::SecurityProtocol -bor [Net.SecurityProtocolType]::Tls12
    Invoke-WebRequest -Uri $DownloadUrl -OutFile $ZipPath -UseBasicParsing
    Write-Host "✅ Downloaded to: $ZipPath"
} catch {
    Write-Host "❌ Download failed: $_"
    Write-Host "Manual download: $DownloadUrl"
    exit 1
}

# Extract Maven
Write-Host "`nExtracting Maven to $InstallPath..."
if (Test-Path $InstallPath) {
    Remove-Item -Path $InstallPath -Recurse -Force
}

# Expand-Archive to C:\tools, then move the apache-maven folder
$TempExtract = "$env:TEMP\maven-extract"
if (Test-Path $TempExtract) {
    Remove-Item -Path $TempExtract -Recurse -Force
}

Expand-Archive -Path $ZipPath -DestinationPath $TempExtract -Force
Write-Host "✅ Extracted"

# Move the apache-maven-x.x.x folder to C:\tools\maven
$ExtractedFolder = Get-ChildItem -Path $TempExtract -Directory | Select-Object -First 1
Move-Item -Path $ExtractedFolder.FullName -Destination $InstallPath -Force
Write-Host "✅ Moved to: $InstallPath"

# Cleanup
Remove-Item -Path $ZipPath -Force
Remove-Item -Path $TempExtract -Recurse -Force

# Add to PATH
Write-Host "`nAdding Maven to PATH..."
$env:M2_HOME = $InstallPath
$env:PATH = "$InstallPath\bin;$env:PATH"

# Verify
Write-Host "`nVerifying Maven installation..."
& "$InstallPath\bin\mvn" -v

Write-Host "`n✅ Maven setup complete!"
Write-Host "Maven is available in this session."
Write-Host "`nStarting backend..."

cd backend-springboot
Write-Host "mvn spring-boot:run"
& "$InstallPath\bin\mvn" spring-boot:run
