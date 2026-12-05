javacc -OUTPUT_DIRECTORY=gen src\while0.jj
if ($LASTEXITCODE -ne 0) { Write-Host "FEHLER beim Generieren" -ForegroundColor Red; exit 1 }

javac -encoding UTF-8 -d gen (Get-ChildItem gen\*.java)
if ($LASTEXITCODE -ne 0) { Write-Host "FEHLER beim Kompilieren" -ForegroundColor Red; exit 1 }

foreach ($datei in Get-ChildItem tests\*.while) {
    Write-Host ""
    Write-Host "=== $($datei.Name)"
    java -cp gen while0 $datei.FullName
}
