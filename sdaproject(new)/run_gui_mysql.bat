@echo off
REM ========================================
REM Airport Management System - GUI Launcher
REM ========================================
REM Ensure MySQL JDBC driver is present in main folder
set JDBC_DRIVER=mysql-connector-j-8.2.0.jar

REM Run GUI application
java -cp ".;%JDBC_DRIVER%;" com.airportmanagement.ui.GUIMainWindow
if errorlevel 1 (
	echo.
	echo ========================================
	echo ERROR: Application failed to start!
	echo ========================================
	echo.
	echo Troubleshooting:
	echo 1. Check if MySQL is running on localhost:3306
	echo 2. Verify database 'airpot_management' exists in MySQL
	echo 3. Check credentials in db.properties (root/fast123)
	echo 4. Ensure MySQL user 'root' has access to the database
	echo.
	pause
)
