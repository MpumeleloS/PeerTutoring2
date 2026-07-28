# PowerShell helper to download the Takari Maven Wrapper JAR into .mvn\wrapper
$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $MyInvocation.MyCommand.Definition
$wrapperDir = Join-Path $root '.mvn\wrapper'
if (-not (Test-Path $wrapperDir)) { New-Item -ItemType Directory -Force -Path $wrapperDir | Out-Null }
$jar = Join-Path $wrapperDir 'maven-wrapper.jar'
$url = 'https://repo1.maven.org/maven2/io/takari/maven-wrapper/0.5.6/maven-wrapper.jar'
Write-Host "Downloading maven-wrapper.jar from $url to $jar"
try {
    Invoke-WebRequest -Uri $url -OutFile $jar -UseBasicParsing -ErrorAction Stop
    Write-Host "Downloaded maven-wrapper.jar to $jar"
} catch {
    Write-Error "Failed to download maven-wrapper.jar: $_"
    exit 1
}

