@echo off
REM Download MySQL JDBC Driver
REM You can download it from: https://dev.mysql.com/downloads/connector/j/
REM Or use this link: https://repo1.maven.org/maven2/mysql/mysql-connector-java/8.0.33/mysql-connector-java-8.0.33.jar

echo Downloading MySQL JDBC Driver...
echo Please download mysql-connector-java-8.0.33.jar manually from:
echo https://dev.mysql.com/downloads/connector/j/
echo.
echo Or use Maven Central:
echo https://repo1.maven.org/maven2/mysql/mysql-connector-java/8.0.33/mysql-connector-java-8.0.33.jar
echo.
echo Place the JAR file in this directory: %~dp0
echo.
pause
