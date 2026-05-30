#!/usr/bin/env bash
# Mirror GitHub CI locally — customize APP_DIR and commands for your stack.
# Template: personal-env templates/ci/general/scripts/ci-local.sh

set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT="$(cd "${HERE}/.." && pwd)"
APP_DIR="${APP_DIR:-.}"
QUICK=0

for arg in "$@"; do
  case "$arg" in
    --quick) QUICK=1 ;;
    --help|-h)
      echo "Usage: bash scripts/ci-local.sh [--quick]"
      echo "Set APP_DIR if the app is not at repo root (e.g. APP_DIR=frontend)."
      exit 0
      ;;
    *)
      echo "Unknown argument: $arg" >&2
      exit 2
      ;;
  esac
done

cd "${ROOT}"

if [[ -f .editorconfig ]] && command -v editorconfig >/dev/null 2>&1; then
  echo "==> EditorConfig"
  editorconfig-checker
fi

if [[ -f "${APP_DIR}/package.json" ]]; then
  cd "${APP_DIR}"
  if [[ "${QUICK}" -eq 1 && -d node_modules ]]; then
    echo "==> Install (skipped — node_modules present, --quick)"
  else
    echo "==> Install"
    npm ci
  fi
  if npm run | grep -qE '^\s+format:check'; then
    echo "==> Format check"
    npm run format:check
  fi
  echo "==> Build"
  npm run build
  echo "==> Lint"
  npm run lint
  if npm run | grep -qE '^\s+test'; then
    echo "==> Test"
    npm test
  fi
  cd "${ROOT}"
elif [[ -f pom.xml ]]; then
  MVN_ARGS=()
  [[ -f .mvn/settings-central.xml ]] && MVN_ARGS=(-s .mvn/settings-central.xml)
  echo "==> Maven compile"
  mvn "${MVN_ARGS[@]}" -B -DskipTests compile
  echo "==> Maven verify (lint)"
  mvn "${MVN_ARGS[@]}" -B -DskipTests -Dmaven.test.skip=true verify
  echo "==> Maven test"
  mvn "${MVN_ARGS[@]}" -B test
elif [[ -x ./gradlew ]]; then
  echo "==> Gradle check"
  if ./gradlew tasks --all 2>/dev/null | grep -q ':check'; then
    ./gradlew check --no-daemon
  else
    ./gradlew assemble --no-daemon
  fi
else
  echo "ci-local: no package.json or pom.xml — configure scripts/ci-local.sh for your stack" >&2
  exit 1
fi

echo ""
echo "ci-local: all checks passed."
