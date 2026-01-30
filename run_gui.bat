@echo off
echo ========================================
echo Airport Management System - GUI Launcher
echo ========================================
echo.

REM Set Java/JDK path - try common locations
set "JAVA_FOUND=0"

REM Check Oracle/Standard JDK locations
if exist "C:\Program Files\Java\jdk-17\bin\javac.exe" (
    set "JAVA_HOME=C:\Program Files\Java\jdk-17"
    set "PATH=%JAVA_HOME%\bin;%PATH%"
    set "JAVA_FOUND=1"
) else if exist "C:\Program Files\Java\jdk-21\bin\javac.exe" (
    set "JAVA_HOME=C:\Program Files\Java\jdk-21"
    set "PATH=%JAVA_HOME%\bin;%PATH%"
    set "JAVA_FOUND=1"
) else if exist "C:\Program Files\Java\jdk-11\bin\javac.exe" (
    set "JAVA_HOME=C:\Program Files\Java\jdk-11"
    set "PATH=%JAVA_HOME%\bin;%PATH%"
    set "JAVA_FOUND=1"
) else if exist "C:\Program Files\Java\jdk-8\bin\javac.exe" (
    set "JAVA_HOME=C:\Program Files\Java\jdk-8"
    set "PATH=%JAVA_HOME%\bin;%PATH%"
    set "JAVA_FOUND=1"
)

REM Check Eclipse Adoptium locations
if "%JAVA_FOUND%"=="0" (
    for /d %%d in ("C:\Program Files\Eclipse Adoptium\jdk-*") do (
        if exist "%%d\bin\javac.exe" (
            set "JAVA_HOME=%%d"
            set "PATH=%%d\bin;%PATH%"
            set "JAVA_FOUND=1"
            goto :found_java
        )
    )
)
:found_java

REM Verify Java is accessible
javac -version >nul 2>&1
if errorlevel 1 (
    echo.
    echo ========================================
    echo ERROR: Java JDK not accessible!
    echo ========================================
    echo.
    echo JDK was found but javac command is not working.
    echo.
    echo Troubleshooting:
    echo 1. Verify JDK is installed at: C:\Program Files\Java\jdk-17
    echo 2. Check if bin\javac.exe exists in the JDK folder
    echo 3. Try running: "C:\Program Files\Java\jdk-17\bin\javac.exe" -version
    echo 4. You may need to add JDK to system PATH
    echo.
    echo Current JAVA_HOME: %JAVA_HOME%
    echo.
    pause
    exit /b 1
)

REM Check if JDBC driver exists
set "JDBC_FOUND=0"
for %%f in (mssql-jdbc-*.jar) do (
    set "JDBC_DRIVER=%%f"
    set "JDBC_FOUND=1"
)

if "%JDBC_FOUND%"=="0" (
    echo ERROR: SQL Server JDBC driver not found!
    echo Please download mssql-jdbc driver and place it in this folder.
    echo Download from: https://learn.microsoft.com/en-us/sql/connect/jdbc/download-microsoft-jdbc-driver-for-sql-server
    pause
    exit /b 1
)

echo Using JDBC Driver: %JDBC_DRIVER%
echo Using Java: %JAVA_HOME%
echo.

REM Compile all Java files
echo ========================================
echo Compiling application...
echo ========================================
echo.

REM Method 1: Try compiling all files at once
javac -cp ".;%JDBC_DRIVER%" -d . src\com\airportmanagement\**\*.java 2>&1
if errorlevel 1 (
    echo.
    echo Compilation with wildcard failed. Trying alternative method...
    echo.
    
    REM Method 2: Compile in order (dependencies first)
    echo Compiling model classes...
    javac -cp ".;%JDBC_DRIVER%" -d . src\com\airportmanagement\model\*.java
    
    echo Compiling util classes...
    javac -cp ".;%JDBC_DRIVER%;." -d . src\com\airportmanagement\util\*.java
    
    echo Compiling DAO interfaces...
    javac -cp ".;%JDBC_DRIVER%;." -d . src\com\airportmanagement\dao\*.java
    
    echo Compiling DAO implementations...
    javac -cp ".;%JDBC_DRIVER%;." -d . src\com\airportmanagement\dao\impl\*.java
    
    echo Compiling service classes...
    javac -cp ".;%JDBC_DRIVER%;." -d . src\com\airportmanagement\service\*.java
    
    echo Compiling UI classes...
    javac -cp ".;%JDBC_DRIVER%;." -d . src\com\airportmanagement\ui\*.java
    
    if errorlevel 1 (
        echo.
        echo ERROR: Compilation failed! Please check the error messages above.
        pause
        exit /b 1
    )
)

echo.
echo ========================================
echo Compilation successful!
echo ========================================
echo.

REM Run GUI application
echo ========================================
echo Starting GUI Application...
echo ========================================
echo.

java -cp ".;%JDBC_DRIVER%;." com.airportmanagement.ui.GUIMainWindow

if errorlevel 1 (
    echo.
    echo ========================================
    echo ERROR: Application failed to start!
    echo ========================================
    echo.
    echo Troubleshooting:
    echo 1. Check if SQL Server is running
    echo 2. Verify database connection in DatabaseConnection.java
    echo 3. Ensure database 'airport_management' exists
    echo 4. Check JDBC driver is correct version
    echo 5. Verify all compiled .class files exist in com\airportmanagement\ folder
    echo.
    pause
)
