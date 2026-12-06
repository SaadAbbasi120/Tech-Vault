@echo off
cd /d "%~dp0"
if not exist out mkdir out
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
if errorlevel 1 (
  echo.
  echo Compile failed. Check that the Java JDK is installed - type: javac -version
  pause
  exit /b 1
)
java -cp out techvault.test.QueueTest
pause
