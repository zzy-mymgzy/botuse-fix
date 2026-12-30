param(
 [ValidateSet("legacy","26.1","26.1.2","26.2")][string]$Target,
 [Parameter(Mandatory)][string]$Classpath
)
$ErrorActionPreference="Stop"
$legacy=$Target -eq "legacy"
$java=if($legacy){21}else{25}
$src=if($legacy){"legacy"}else{"modern"}
$mc=switch($Target){
 "legacy" {"1.21"; 1..11 | ForEach-Object {"1.21.$_"}}
 "26.1" {"26.1";"26.1.1"}
 default {$Target}
}
$range=if($legacy){"1.21-1.21.11"}elseif($Target -eq "26.1"){"26.1-26.1.1"}else{$Target}
$dir="build/$Target/$([guid]::NewGuid())"
New-Item -ItemType Directory -Path $dir | Out-Null
javac --release $java -proc:none -cp $Classpath -d $dir "src/$src/BotUseMixin.java"
if($LASTEXITCODE){throw "Compilation failed"}
$m=Get-Content src/resources/fabric.mod.json -Raw | ConvertFrom-Json
$m.depends.minecraft=$mc
$m.depends.java=">=$java"
if($legacy){$m.depends.carpet=">=1.4.147 <2.0.0"}
if($Target -eq "26.2"){$m.depends.carpet="26.2+v260616"}
$m | ConvertTo-Json -Depth 6 | Set-Content -Encoding utf8NoBOM "$dir/fabric.mod.json"
(Get-Content src/resources/botuse.mixins.json -Raw).Replace("JAVA_25","JAVA_$java") | Set-Content -Encoding utf8NoBOM "$dir/botuse.mixins.json"
jar cf "build/botuse-1.0.0-mc$range.jar" -C $dir .
if($LASTEXITCODE){throw "Packaging failed"}
