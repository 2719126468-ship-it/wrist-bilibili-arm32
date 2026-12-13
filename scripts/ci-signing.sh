#!/usr/bin/env bash
# 准备 release 签名证书。优先 secrets，回落内置演示证书。
set -euo pipefail
KS_DIR="${RUNNER_TEMP:-/tmp}/wbsign"
mkdir -p "$KS_DIR"
if [ -n "${KS_B64_SECRET:-}" ]; then
  printf '%s' "$KS_B64_SECRET" | base64 -d > "$KS_DIR/release.jks"
  STORE_PASS="${KS_PASS_SECRET:?RELEASE_STORE_PASSWORD 未设置}"
  ALIAS="${KS_ALIAS_SECRET:-aihub}"
  echo "使用 secrets 签名证书"
else
  base64 -d signing/demo-keystore.b64 > "$KS_DIR/release.jks"
  STORE_PASS='aihub2026'
  ALIAS='aihub'
  echo "使用内置演示签名证书"
fi
keytool -list -keystore "$KS_DIR/release.jks" -storepass "$STORE_PASS" | tail -3
{
  echo "RELEASE_STORE_FILE=$KS_DIR/release.jks"
  echo "RELEASE_STORE_PASSWORD=$STORE_PASS"
  echo "RELEASE_KEY_ALIAS=$ALIAS"
  echo "RELEASE_KEY_PASSWORD=$STORE_PASS"
} >> "${GITHUB_ENV:-/dev/null}"
