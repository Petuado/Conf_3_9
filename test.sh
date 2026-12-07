#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
mkdir -p build
kotlinc src/*.kt tests/*.kt -include-runtime -d build/tests.jar
java -cp build/tests.jar TestKt
