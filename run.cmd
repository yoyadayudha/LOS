@echo off
REM Build/run with Java 21 - Lombok is not compatible with Java 25
set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot"
set "PATH=%JAVA_HOME%\bin;%PATH%"
call mvnw.cmd clean spring-boot:run %*
