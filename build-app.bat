@echo off
cd /d "%~dp0"
echo ==========================================
echo   Making the TechVault app - TechVault.exe
echo ==========================================
echo.
rem --- find the JDK tools (jar and jpackage) even if they are not on the PATH ---
set "JBIN="
where jar >nul 2>nul && where jpackage >nul 2>nul && set "JBIN=PATH"
if not defined JBIN if defined JAVA_HOME if exist "%JAVA_HOME%\bin\jar.exe" set "JBIN=%JAVA_HOME%\bin"
if not defined JBIN for /d %%D in ("%ProgramFiles%\Java\jdk*" "%ProgramFiles%\Eclipse Adoptium\jdk*" "%ProgramFiles%\Microsoft\jdk*" "%ProgramFiles%\Zulu\zulu*" "%ProgramFiles%\BellSoft\LibericaJDK*" "%ProgramFiles%\Amazon Corretto\jdk*") do if exist "%%~D\bin\jar.exe" set "JBIN=%%~D\bin"
if not defined JBIN goto nojdk
if /i not "%JBIN%"=="PATH" set "PATH=%JBIN%;%PATH%"
echo Using JDK tools from: %JBIN%
echo.
echo Step 1 of 3: compiling the code...
if exist out rd /s /q out
mkdir out
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
if errorlevel 1 goto fail
echo Step 2 of 3: making TechVault.jar...
if exist build rd /s /q build
mkdir build
jar --create --file build\TechVault.jar --main-class techvault.App -C out .
if errorlevel 1 goto fail
echo Step 3 of 3: making the app, this takes about a minute...
if exist dist rd /s /q dist
set ICON=
if exist assets\TechVault.ico set ICON=--icon assets\TechVault.ico
jpackage --type app-image --name TechVault --input build --main-jar TechVault.jar --main-class techvault.App --dest dist %ICON%
if errorlevel 1 goto fail
if exist data xcopy /E /I /Y data dist\TechVault\data >nul
if exist images xcopy /E /I /Y images dist\TechVault\images >nul
echo.
echo ==========================================
echo   DONE!  Your app is here:
echo   %cd%\dist\TechVault\TechVault.exe
echo ==========================================
echo Your current data and photos were copied into the app folder.
echo Move the whole TechVault folder anywhere you like, for example Documents,
echo then right-click TechVault.exe - Send to - Desktop - create shortcut.
echo.
pause
exit /b 0
:nojdk
echo.
echo I could not find the JDK folder that has the jar and jpackage tools.
echo Please open C:\Program Files\Java and look for a folder named like jdk-26.
echo Send me its name or a screenshot of that folder.
pause
exit /b 1
:fail
echo.
echo Something went wrong. Please send me the text above.
pause
exit /b 1
