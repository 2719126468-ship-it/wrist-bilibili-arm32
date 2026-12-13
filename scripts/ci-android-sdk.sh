#!/usr/bin/env bash
# CI 里准备 Android SDK：直接用 runner 预装 SDK，不调用会失败的 setup-android action。
set -euo pipefail
SDK_ROOT="${ANDROID_SDK_ROOT:-/usr/local/lib/android/sdk}"
if [ ! -d "$SDK_ROOT" ]; then echo "::error::找不到 Android SDK：$SDK_ROOT"; exit 1; fi
echo "ANDROID_SDK_ROOT=$SDK_ROOT" >> "$GITHUB_ENV"
echo "ANDROID_HOME=$SDK_ROOT" >> "$GITHUB_ENV"
echo "$SDK_ROOT/platform-tools" >> "$GITHUB_PATH"
SDKMGR=""
for c in "$SDK_ROOT"/cmdline-tools/*/bin/sdkmanager; do [ -x "$c" ] && SDKMGR="$c"; done
if [ -n "$SDKMGR" ]; then
  echo "sdkmanager = $SDKMGR"
  yes | "$SDKMGR" --licenses > /dev/null 2>&1 || true
  "$SDKMGR" "platform-tools" "platforms;android-28" "platforms;android-33" "build-tools;33.0.2" 2>&1 | tail -8 || true
fi
echo "sdk.dir=$SDK_ROOT" > local.properties
echo "build-tools:"; ls "$SDK_ROOT/build-tools" || true
echo "platforms:"; ls "$SDK_ROOT/platforms" || true
