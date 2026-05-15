$ErrorActionPreference = "Stop"

$repoRoot = Split-Path -Parent $PSScriptRoot
$logs = Join-Path $repoRoot "screenshots"
$stdout = Join-Path $logs "app.stdout.log"
$stderr = Join-Path $logs "app.stderr.log"
$port = "5096"
$process = $null
$env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-21.0.11.10-hotspot"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

New-Item -ItemType Directory -Force -Path $logs | Out-Null

function Wait-ForUrl {
    param([string]$Url)
    for ($i = 0; $i -lt 90; $i++) {
        try {
            Invoke-WebRequest -Uri $Url -UseBasicParsing | Out-Null
            return
        } catch {
            Start-Sleep -Seconds 1
        }
    }
    throw "Timed out waiting for $Url"
}

try {
    $env:PORT = $port
    $process = Start-Process -FilePath ".\mvnw.cmd" `
        -ArgumentList "spring-boot:run" `
        -WorkingDirectory $repoRoot `
        -RedirectStandardOutput $stdout `
        -RedirectStandardError $stderr `
        -PassThru

    Wait-ForUrl "http://127.0.0.1:$port/"

    $routes = @(
        "/",
        "/connector-anatomy",
        "/descriptor",
        "/packaging",
        "/verification",
        "/docs",
        "/api/dashboard/summary",
        "/api/sample"
    )

    foreach ($route in $routes) {
        $response = Invoke-WebRequest -Uri ("http://127.0.0.1:{0}{1}" -f $port, $route) -UseBasicParsing
        if ($response.StatusCode -ne 200) {
            throw "Route $route returned $($response.StatusCode)"
        }
    }
} finally {
    if ($process -and -not $process.HasExited) {
        Stop-Process -Id $process.Id -Force
    }
}
