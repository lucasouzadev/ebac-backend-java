param([string] $JavaPath)

$ErrorActionPreference = 'Stop'
if (!$JavaPath) {
    $JavaPath = Get-ChildItem (Join-Path $env:ProgramFiles 'Microsoft') -Directory -Filter 'jdk-17*' |
        Sort-Object LastWriteTime -Descending |
        Select-Object -First 1 -ExpandProperty FullName
}
if (!$JavaPath -or !(Test-Path (Join-Path $JavaPath 'bin/javac.exe'))) {
    throw 'Informe o diretório de um JDK instalado usando -JavaPath.'
}
$env:JAVA_HOME = (Resolve-Path -LiteralPath $JavaPath).Path
$env:PATH = (Join-Path $env:JAVA_HOME 'bin') + ';' + $env:PATH
"JAVA_HOME=$env:JAVA_HOME"
"java --version"
& java --version
"javac --version"
& javac --version
