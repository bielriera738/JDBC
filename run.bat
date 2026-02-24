@echo off
cd /d "%~dp0"
setlocal enabledelayedexpansion

REM Compilar
echo Compilando...
call mvn clean compile -DskipTests -q

REM Ejecutar
echo Ejecutando aplicacion...
java -cp "target\classes;target\dependency\*" MainConsole

pause
