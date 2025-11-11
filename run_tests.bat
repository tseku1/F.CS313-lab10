@echo off
setlocal ENABLEDELAYEDEXPANSION

REM === Try gradlew.bat if exists ===
if exist "%~dp0gradlew.bat" (
  echo Using Gradle Wrapper...
  call "%~dp0gradlew.bat" clean test jacocoTestReport
  goto :done
)

REM === Try gradle from PATH ===
where gradle >nul 2>nul
if %ERRORLEVEL%==0 (
  echo Found Gradle on PATH. Running...
  gradle clean test jacocoTestReport
  goto :done
)

echo.
echo [!] Gradle not found and gradlew.bat is not present.
echo     Install Gradle once (recommended via Chocolatey), then re-run this script:
echo       choco install gradle -y
echo     or download from https://gradle.org/install/
echo.
echo After install, run:
echo   gradle clean test jacocoTestReport
echo.
pause
exit /b 1

:done
echo.
echo Reports:
echo   build\reports\tests\test\index.html
echo   build\reports\jacoco\test\html\index.html
echo.
pause
