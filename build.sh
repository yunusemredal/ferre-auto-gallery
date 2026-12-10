#!/usr/bin/env sh
# Build, test and package Ferre Auto Gallery (Linux, macOS, Git Bash on Windows).
# Usage:  ./build.sh          then  java -jar build/ferre-auto-gallery.jar
set -e
cd "$(dirname "$0")"
mkdir -p lib
fetch() { [ -f "lib/$1" ] || { echo "downloading $1"; curl -fsSL -o "lib/$1" "$2"; }; }
fetch swing-layout-1.0.3.jar   https://repo1.maven.org/maven2/org/swinglabs/swing-layout/1.0.3/swing-layout-1.0.3.jar
fetch sqlite-jdbc-3.46.1.3.jar https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.46.1.3/sqlite-jdbc-3.46.1.3.jar
fetch slf4j-api-1.7.36.jar     https://repo1.maven.org/maven2/org/slf4j/slf4j-api/1.7.36/slf4j-api-1.7.36.jar
fetch slf4j-nop-1.7.36.jar     https://repo1.maven.org/maven2/org/slf4j/slf4j-nop/1.7.36/slf4j-nop-1.7.36.jar
# Java uses ';' between classpath entries on Windows, ':' elsewhere
case "$(uname -s)" in MINGW*|MSYS*|CYGWIN*) SEP=';' ;; *) SEP=':' ;; esac
CP=$(ls lib/*.jar | tr '\n' "$SEP")

rm -rf build && mkdir -p build/classes build/test
javac -encoding UTF-8 -cp "$CP" -d build/classes $(find src/main/java -name '*.java')
cp -R src/main/resources/. build/classes/
javac -encoding UTF-8 -cp "build/classes$SEP$CP" -d build/test $(find src/test/java -name '*.java')
java -cp "build/test${SEP}build/classes$SEP$CP" CarCode.DatabaseTest

printf 'Main-Class: CarCode.Main\nClass-Path: %s\n' "$(ls lib/*.jar | sed 's#^#../#' | tr '\n' ' ')" > build/manifest.txt
jar cfm build/ferre-auto-gallery.jar build/manifest.txt -C build/classes .
echo "built build/ferre-auto-gallery.jar  ->  java -jar build/ferre-auto-gallery.jar"
