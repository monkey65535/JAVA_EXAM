@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion
cd /d "%~dp0"

rem Run the java-advanced self-check tests (requires JDK 17+).
rem   run-tests.bat                 run all chapters
rem   run-tests.bat 10              run ch10 only
rem   run-tests.bat ch15-transaction

set "JDK_DIR="
if defined JAVA_HOME call :check_jdk "%JAVA_HOME%"
if not defined JDK_DIR (
  for /d %%D in ("C:\Program Files\JetBrains\IntelliJ IDEA*") do (
    if not defined JDK_DIR if exist "%%~fD\jbr\bin\java.exe" call :check_jdk "%%~fD\jbr"
  )
)
if not defined JDK_DIR (
  for /d %%D in ("%USERPROFILE%\.jdks\*") do (
    if not defined JDK_DIR call :check_jdk "%%~fD"
  )
)
if not defined JDK_DIR (
  for /d %%D in ("C:\Program Files\Java\*") do (
    if not defined JDK_DIR call :check_jdk "%%~fD"
  )
)
if not defined JDK_DIR (
  for /d %%D in ("C:\Program Files\Eclipse Adoptium\*") do (
    if not defined JDK_DIR call :check_jdk "%%~fD"
  )
)
if not defined JDK_DIR (
  for /d %%D in ("C:\Program Files\Microsoft\jdk-*") do (
    if not defined JDK_DIR call :check_jdk "%%~fD"
  )
)
if not defined JDK_DIR (
  echo [ERROR] JDK 17+ not found. Spring Boot 3.x requires JDK 17 or higher.
  echo         Install JDK 17+ ^(or use the JBR bundled with IntelliJ IDEA^) and set JAVA_HOME.
  exit /b 1
)

set "JAVA_HOME=!JDK_DIR!"
set "PATH=!JDK_DIR!\bin;%PATH%"
set "MAVEN_OPTS=%MAVEN_OPTS% -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8"
echo Using JDK: !JDK_DIR!

where mvn >nul 2>nul
if errorlevel 1 (
  echo [ERROR] mvn not found in PATH. Please install Maven 3.9+ and add it to PATH.
  exit /b 1
)

if "%~1"=="" (
  call mvn -fae test
  exit /b !errorlevel!
)

set "SEL=%~1"
if "!SEL!" geq "0" if "!SEL!" leq "99" (
  if !SEL! lss 10 (
    set "SEL=ch0!SEL!"
  ) else (
    set "SEL=ch!SEL!"
  )
)
set "MOD="
for /d %%D in ("!SEL!*") do (
  if not defined MOD set "MOD=%%~nxD"
)
if not defined MOD (
  echo [ERROR] Chapter module not found: %~1
  echo Available modules:
  for /d %%D in (ch*) do echo   %%~nxD
  exit /b 2
)
echo Running module: !MOD!
call mvn -pl "!MOD!" -am test
exit /b !errorlevel!

:check_jdk
if not exist "%~1\bin\java.exe" exit /b 0
set "VER_FILE=%TEMP%\adv_java_ver_%RANDOM%.txt"
"%~1\bin\java.exe" -version 2>"!VER_FILE!"
set "VER="
for /f "tokens=3" %%V in ('type "!VER_FILE!" ^| findstr /i "version"') do (
  if not defined VER set "VER=%%~V"
)
if exist "!VER_FILE!" del "!VER_FILE!" >nul 2>nul
if not defined VER exit /b 0
for /f "tokens=1 delims=." %%M in ("!VER!") do set "MAJ=%%M"
if "!MAJ!"=="1" set "MAJ=8"
if !MAJ! geq 17 set "JDK_DIR=%~1"
exit /b 0
