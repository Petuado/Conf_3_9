#!/usr/bin/env bash
set -euo pipefail
root="$(cd "$(dirname "$0")" && pwd)"
mkdir -p "$root/build"
kotlinc "$root"/src/*.kt -include-runtime -d "$root/build/assembler.jar"
java -jar "$root/build/assembler.jar" "$@"
