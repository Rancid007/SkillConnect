$ErrorActionPreference = 'Stop'
$ProjectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$FrontendDir = Join-Path $ProjectRoot 'frontend'
$BackendDir = Join-Path $ProjectRoot 'backend'

function Require-Command([string]$Name, [string]$InstallHint) {
    if (-not (Get-Command $Name -ErrorAction SilentlyContinue)) {
        throw "$Name is not installed or is not on PATH. $InstallHint"
    }
}

Write-Host "`nSkillConnect launcher" -ForegroundColor Cyan
Write-Host "Project folder: $ProjectRoot"
Require-Command 'java' 'Install Java 17 or later.'
Require-Command 'mvn' 'Install Apache Maven 3.9 or later and reopen PowerShell.'
Require-Command 'node' 'Install Node.js 18 or later and reopen PowerShell.'
Require-Command 'npm' 'npm is installed with Node.js. Reinstall Node.js if it is missing.'

if (-not (Test-Path (Join-Path $FrontendDir 'package.json'))) { throw 'frontend/package.json is missing. Run this script from the extracted SkillConnect project folder.' }
if (-not (Test-Path (Join-Path $BackendDir 'pom.xml'))) { throw 'backend/pom.xml is missing.' }

$mysql = New-Object System.Net.Sockets.TcpClient
try { $mysql.Connect('127.0.0.1', 3306) }
catch { throw 'MySQL is not reachable at 127.0.0.1:3306. Start MySQL, execute database/schema.sql in MySQL Workbench, then run this script again.' }
finally { $mysql.Dispose() }

Write-Host "`nInstalling frontend packages (first run only)..." -ForegroundColor Yellow
Push-Location $FrontendDir
try {
    if (-not (Test-Path (Join-Path $FrontendDir 'node_modules'))) {
        npm install
        if ($LASTEXITCODE -ne 0) { throw 'npm install failed. Check your internet connection and retry.' }
    }
} finally { Pop-Location }

$services = @(
    @{ Name = 'Auth Service'; Dir = (Join-Path $BackendDir 'auth-service'); Port = 8081 },
    @{ Name = 'Course Service'; Dir = (Join-Path $BackendDir 'course-service'); Port = 8082 },
    @{ Name = 'Enrollment Service'; Dir = (Join-Path $BackendDir 'enrollment-service'); Port = 8083 }
)
foreach ($service in $services) {
    Write-Host "Starting $($service.Name) on port $($service.Port)..." -ForegroundColor Green
    Start-Process -FilePath 'powershell.exe' -WorkingDirectory $service.Dir -ArgumentList @('-NoExit', '-Command', 'mvn spring-boot:run')
    Start-Sleep -Seconds 3
}
Write-Host 'Starting React frontend...' -ForegroundColor Green
Start-Process -FilePath 'cmd.exe' -WorkingDirectory $FrontendDir -ArgumentList @('/k', 'npm run dev')
Start-Sleep -Seconds 5
Start-Process 'http://localhost:5173'
Write-Host "`nSkillConnect launch commands sent." -ForegroundColor Cyan
Write-Host 'Frontend:   http://localhost:5173'
Write-Host 'Auth API:   http://localhost:8081'
Write-Host 'Course API: http://localhost:8082'
Write-Host 'Enroll API: http://localhost:8083'
Write-Host "`nKeep the four terminal windows open while using the application."
