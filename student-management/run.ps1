$ErrorActionPreference = "Stop"

$jdkPath = "C:\Program Files\Java\latest\jdk-27"
if (-not $env:JAVA_HOME -or -not (Test-Path (Join-Path $env:JAVA_HOME "bin\java.exe"))) {
    if (Test-Path (Join-Path $jdkPath "bin\java.exe")) {
        $env:JAVA_HOME = $jdkPath
    } else {
        throw "Không tìm thấy JDK. Hãy cài JDK 21 trở lên hoặc đặt JAVA_HOME trỏ tới thư mục JDK."
    }
}

$env:PATH = "$(Join-Path $env:JAVA_HOME 'bin');$env:PATH"
& (Join-Path $PSScriptRoot "mvnw.cmd") spring-boot:run
exit $LASTEXITCODE
