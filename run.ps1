# Script para ejecutar la aplicación JDBC
$scriptPath = Split-Path -Parent -Path $MyInvocation.MyCommand.Definition
Push-Location "$scriptPath\src"

$classpath = @(
    ".",
    "..\lib\*"
) -join ";"

Write-Host "Iniciando aplicación CRUD de Visitas Médicas..." -ForegroundColor Green
java -cp $classpath MainConsole

Pop-Location
