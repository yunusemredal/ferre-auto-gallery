# Build, test and package Ferre Auto Gallery (Windows PowerShell / PowerShell 7).
# Usage:  .\build.ps1          then  java -jar build\ferre-auto-gallery.jar
$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot

$libs = @{
    'swing-layout-1.0.3.jar'   = 'https://repo1.maven.org/maven2/org/swinglabs/swing-layout/1.0.3/swing-layout-1.0.3.jar'
    'sqlite-jdbc-3.46.1.3.jar' = 'https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.46.1.3/sqlite-jdbc-3.46.1.3.jar'
    'slf4j-api-1.7.36.jar'     = 'https://repo1.maven.org/maven2/org/slf4j/slf4j-api/1.7.36/slf4j-api-1.7.36.jar'
    'slf4j-nop-1.7.36.jar'     = 'https://repo1.maven.org/maven2/org/slf4j/slf4j-nop/1.7.36/slf4j-nop-1.7.36.jar'
}
New-Item -ItemType Directory -Force lib | Out-Null
foreach ($name in $libs.Keys) {
    if (-not (Test-Path "lib/$name")) {
        Write-Host "downloading $name"
        Invoke-WebRequest -Uri $libs[$name] -OutFile "lib/$name" -UseBasicParsing
    }
}
$cp = (Get-ChildItem lib -Filter *.jar | ForEach-Object { $_.FullName }) -join ';'

if (Test-Path build) { Remove-Item -Recurse -Force build }
New-Item -ItemType Directory -Force build/classes, build/test | Out-Null

javac -encoding UTF-8 -cp $cp -d build/classes (Get-ChildItem src/main/java -Recurse -Filter *.java).FullName
if ($LASTEXITCODE) { throw 'compile failed' }
Copy-Item src/main/resources/* build/classes -Recurse

javac -encoding UTF-8 -cp "build/classes;$cp" -d build/test (Get-ChildItem src/test/java -Recurse -Filter *.java).FullName
if ($LASTEXITCODE) { throw 'test compile failed' }
java -cp "build/test;build/classes;$cp" CarCode.DatabaseTest
if ($LASTEXITCODE) { throw 'tests failed' }

$manifest = "Main-Class: CarCode.Main`nClass-Path: " + ((Get-ChildItem lib -Filter *.jar | ForEach-Object { "../lib/$($_.Name)" }) -join ' ') + "`n"
Set-Content build/manifest.txt $manifest -NoNewline -Encoding ascii
jar cfm build/ferre-auto-gallery.jar build/manifest.txt -C build/classes .
if ($LASTEXITCODE) { throw 'jar failed' }
Write-Host 'built build/ferre-auto-gallery.jar  ->  java -jar build/ferre-auto-gallery.jar'
