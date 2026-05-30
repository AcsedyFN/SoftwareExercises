#!/usr/bin/env bash
# Collect an agent-debug bundle from the current CI workspace.
# Hub template: personal-env templates/ci/general/scripts/ci-agent-debug-bundle.sh

set -euo pipefail

mkdir -p agent-debug/logs agent-debug/reports

shopt -s nullglob
for f in *.log; do
  [[ -s "$f" ]] && cp "$f" agent-debug/logs/ || true
done
shopt -u nullglob

while IFS= read -r -d '' src; do
  rel="${src#./}"
  dest="agent-debug/reports/${rel}"
  mkdir -p "$(dirname "${dest}")"
  cp "${src}" "${dest}"
done < <(
  find . \
    \( -name 'test-results.xml' \
       -o -name 'junit.xml' \
       -o -name 'test-report.json' \
       -o -path '*/coverage/coverage-summary.json' \
       -o -path '*/coverage/lcov.info' \) \
    -type f \
    -not -path '*/node_modules/*' \
    -not -path '*/.next/*' \
    -print0 2>/dev/null || true
)

{
  printf 'run_id=%s\n' "${GITHUB_RUN_ID:-}"
  printf 'run_attempt=%s\n' "${GITHUB_RUN_ATTEMPT:-}"
  printf 'workflow=%s\n' "${GITHUB_WORKFLOW:-}"
  printf 'job=%s\n' "${GITHUB_JOB:-}"
  printf 'actor=%s\n' "${GITHUB_ACTOR:-}"
  printf 'event=%s\n' "${GITHUB_EVENT_NAME:-}"
  printf 'head_ref=%s\n' "${GITHUB_HEAD_REF:-}"
  printf 'base_ref=%s\n' "${GITHUB_BASE_REF:-}"
  printf 'sha=%s\n' "${GITHUB_SHA:-}"
  printf 'ref=%s\n' "${GITHUB_REF:-}"
  printf 'repository=%s\n' "${GITHUB_REPOSITORY:-}"
} > agent-debug/run-metadata.txt

ls -la agent-debug/ agent-debug/logs/ agent-debug/reports/ 2>/dev/null || true
