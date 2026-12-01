#!/usr/bin/env bash
set -euo pipefail

# FriendMap Automated Local Build & Release Script
# Developed by S&S — SAYOD AND SUBHON

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT_DIR"

if ! command -v java >/dev/null 2>&1; then
  echo "Error: JDK 17 is required to build Android APKs."
  exit 1
fi

GRADLE_CMD="gradle"
if [ -x "./gradlew" ]; then
  GRADLE_CMD="./gradlew"
elif ! command -v gradle >/dev/null 2>&1; then
  echo "Error: Neither ./gradlew nor system gradle was found."
  exit 1
fi

echo "==> Running unit tests..."
"$GRADLE_CMD" testDebugUnitTest

echo "==> Building app-debug.apk..."
"$GRADLE_CMD" assembleDebug

echo "==> Building release APK..."
"$GRADLE_CMD" assembleRelease

mkdir -p "$ROOT_DIR/releases"
cp app/build/outputs/apk/debug/app-debug.apk "$ROOT_DIR/releases/friendmap-debug.apk"
cp app/build/outputs/apk/release/*.apk "$ROOT_DIR/releases/"

echo "==> Done. Outputs saved to $ROOT_DIR/releases/"
ls -lh "$ROOT_DIR/releases/"
