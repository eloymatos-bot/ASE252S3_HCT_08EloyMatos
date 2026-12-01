$ErrorActionPreference = 'Stop'
$repo = 'https://github.com/eloymatos-bot/Prueba_hackathon.git'
New-Item -ItemType Directory -Path 'sources' -Force | Out-Null

foreach ($branch in @('database', 'backend', 'frontend')) {
    $folder = Join-Path 'sources' $branch
    if (Test-Path -LiteralPath (Join-Path $folder '.git')) {
        git -C $folder pull --ff-only origin $branch
    } elseif (Test-Path -LiteralPath $folder) {
        throw "$folder existe pero no es un clon Git"
    } else {
        git clone --depth 1 --single-branch --branch $branch $repo $folder
    }
    if ($LASTEXITCODE -ne 0) { throw "Falló la preparación de $branch" }
}
