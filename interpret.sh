#!/usr/bin/env bash
set -euo pipefail

root="$(cd "$(dirname "$0")" && pwd)"

mkdir -p "$root/build"

kotlinc "$root"/src/*.kt -include-runtime \
    -d "$root/build/interpreter.jar"

java -cp "$root/build/interpreter.jar" InterpreterMain "$@"