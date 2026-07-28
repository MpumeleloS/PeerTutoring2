@echo off
REM Minimal Maven Wrapper for Windows (downloads Takari wrapper JAR if missing)
SETLOCAL
SET DIRNAME=%~dp0
SET WRAPPER=%DIRNAME%.mvn\wrapper\maven-wrapper.jar
SET TAKARI_URL=https://repo1.maven.org/maven2/io/takari/maven-wrapper/0.5.6/maven-wrapper.jar
IF NOT EXIST "%WRAPPER%" (
  ECHO Maven Wrapper JAR not found at %WRAPPER%
  ECHO Attempting to download from %TAKARI_URL%
  IF NOT EXIST "%DIRNAME%.mvn\wrapper" (
    mkdir "%DIRNAME%.mvn\wrapper"
  )
  powershell -NoProfile -Command "Try { Invoke-WebRequest -Uri '%TAKARI_URL%' -OutFile '%WRAPPER%' -UseBasicParsing -ErrorAction Stop } Catch { Exit 1 }"
  IF NOT EXIST "%WRAPPER%" (
    ECHO Failed to download maven-wrapper.jar. Run PowerShell script 'download-wrapper.ps1' with elevated permissions.
    EXIT /B 1
  )
)
java -jar "%WRAPPER%" %*
ENDLOCAL

