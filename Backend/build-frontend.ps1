param(
    [Parameter(Mandatory = $true)]
    [string]$AngularPath
)

$ErrorActionPreference = 'Stop'
$backend = $PSScriptRoot
$static = Join-Path $backend 'src\main\resources\static'

Push-Location $AngularPath
try {
    npx ng build --configuration production
    if ($LASTEXITCODE -ne 0) { throw "ng build gagal" }
} finally {
    Pop-Location
}

$distRoot = Join-Path $AngularPath 'dist'
$browser = Get-ChildItem -Path $distRoot -Directory -Recurse -Filter 'browser' | Select-Object -First 1
if ($browser) { $src = $browser.FullName } else {
    $src = (Get-ChildItem -Path $distRoot -Directory | Select-Object -First 1).FullName
}
if (-not (Test-Path (Join-Path $src 'index.html'))) { throw "index.html tidak ditemukan di $src" }

if (Test-Path $static) { Remove-Item -Path $static -Recurse -Force }
New-Item -ItemType Directory -Path $static | Out-Null
Copy-Item -Path (Join-Path $src '*') -Destination $static -Recurse -Force

Write-Host "Selesai: $src -> $static"
