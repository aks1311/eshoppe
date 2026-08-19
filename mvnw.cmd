@REM Maven Wrapper startup script for Windows
@REM Required ENV vars: none
@REM Optional JAVA_HOME - location of a JDK home dir
@echo off
setlocal

set "MAVEN_USER_HOME=%USERPROFILE%\.m2"
if not defined MAVEN_OPTS set "MAVEN_OPTS=-Xmx512m"

set "WRAPPER_PROPERTIES=%~dp0\.mvn\wrapper\maven-wrapper.properties"

@REM Read distributionUrl from properties
for /f "tokens=1,* delims==" %%a in ('findstr /i "distributionUrl" "%WRAPPER_PROPERTIES%"') do (
    set "DISTRIBUTION_URL=%%b"
)
set "DISTRIBUTION_URL=%DISTRIBUTION_URL: =%"

set "MAVEN_HOME=%MAVEN_USER_HOME%\wrapper\dists\apache-maven-3.9.9"
set "MAVEN_BIN=%MAVEN_HOME%\bin\mvn.cmd"

if not exist "%MAVEN_BIN%" (
    echo Downloading Maven 3.9.9...
    mkdir "%MAVEN_HOME%" 2>nul
    curl -fsSL -o "%TEMP%\maven.zip" "%DISTRIBUTION_URL%"
    powershell -command "Expand-Archive -Path '%TEMP%\maven.zip' -DestinationPath '%TEMP%\maven_extract' -Force"
    xcopy /s /e /y /q "%TEMP%\maven_extract\apache-maven-3.9.9\*" "%MAVEN_HOME%\" >nul
    rd /s /q "%TEMP%\maven_extract" 2>nul
    del "%TEMP%\maven.zip" 2>nul
)

"%MAVEN_BIN%" %*
