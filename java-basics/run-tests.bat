@echo off
rem Compile and run all Java basics self-check exercises (Windows cmd / PowerShell)
setlocal enabledelayedexpansion
chcp 65001 >nul
cd /d "%~dp0"

set "JAVAC=javac"
set "JAVA=java"
where javac >nul 2>nul
if not errorlevel 1 goto found

if exist "%JAVA_HOME%\bin\javac.exe" (
  set "JAVAC=%JAVA_HOME%\bin\javac.exe"
  set "JAVA=%JAVA_HOME%\bin\java.exe"
  goto found
)
if exist "C:\Program Files\Java\jdk-17\bin\javac.exe" (
  set "JAVAC=C:\Program Files\Java\jdk-17\bin\javac.exe"
  set "JAVA=C:\Program Files\Java\jdk-17\bin\java.exe"
  goto found
)
if exist "C:\Program Files\Java\jdk-1.8\bin\javac.exe" (
  set "JAVAC=C:\Program Files\Java\jdk-1.8\bin\javac.exe"
  set "JAVA=C:\Program Files\Java\jdk-1.8\bin\java.exe"
  goto found
)
echo [ERROR] javac not found. Please install JDK 17 and set JAVA_HOME.
exit /b 1

:found
if not exist build\classes mkdir build\classes
if exist build\sources.txt del build\sources.txt
for /r "src" %%f in (*.java) do (
  set "p=%%f"
  set "p=!p:\=/!"
  echo !p!>> build\sources.txt
)
"%JAVAC%" -encoding UTF-8 -d build\classes @build\sources.txt
if errorlevel 1 exit /b 1
"%JAVA%" -Dfile.encoding=UTF-8 -cp build\classes com.practice.common.AllTests
