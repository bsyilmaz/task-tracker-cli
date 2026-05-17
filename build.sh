#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
OUT="$ROOT/out"
SRC="$ROOT/src/main/java"

rm -rf "$OUT"
mkdir -p "$OUT"

find "$SRC" -name "*.java" -print0 | xargs -0 javac -d "$OUT"

JAR="$ROOT/task-tracker.jar"
jar --create --file "$JAR" --main-class com.bsyilmaz.tasktracker.Main -C "$OUT" .

echo "olusturuldu: $JAR"
echo "calistirmak icin: java -jar $JAR help"
