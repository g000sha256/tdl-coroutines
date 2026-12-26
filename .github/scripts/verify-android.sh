#!/usr/bin/env bash

set -euo pipefail

./gradlew :example:verification:app:android:installDebug

adb logcat -c
adb shell am start -n dev.g000sha256.tdl.example.verification.app.android/.MainActivity

timeout_seconds=60
elapsed_seconds=0
result=""

while [ "$elapsed_seconds" -lt "$timeout_seconds" ]; do
  log=$(adb logcat -d -v raw 'System.out:I' '*:S')
  if grep -Fxq "[TDL] Failure" <<< "$log"; then
    result="FAILURE"
    break
  fi

  if grep -Fxq "[TDL] Success" <<< "$log"; then
    result="SUCCESS"
    break
  fi

  sleep 2
  elapsed_seconds=$((elapsed_seconds + 2))
done

echo "--- TDL log output ---"
grep -F "[TDL]" <<< "$log" || echo "(no [TDL] entries)"

if [ "$result" = "SUCCESS" ]; then
  exit 0
fi

if [ "$result" = "FAILURE" ]; then
  echo "::error::Android verification failed"
  exit 1
fi

echo "::error::Android verification timed out after ${timeout_seconds}s"
exit 1
