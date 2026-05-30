#!/usr/bin/env bash
# CI baseline assessment for this product repo (personal-env hub template).
#
# Run before opening a PR and in CI via .github/workflows/ci-baseline.yml.
# Catalog: personal-env templates/ci/README.md
#
# Usage (from repo root):
#   bash scripts/ci-assess.sh

set -euo pipefail

REPO_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

find_hub_root() {
  local d="$1"
  while [[ "${d}" != "/" ]]; do
    if [[ -f "${d}/.personal-env-hub" ]]; then
      echo "${d}"
      return 0
    fi
    d="$(dirname "${d}")"
  done
  return 1
}

# Prefer shipped copy (works in CI without hub checkout).
if [[ -f "${HERE}/assess-core.sh" ]]; then
  # shellcheck source=scripts/assess-core.sh
  source "${HERE}/assess-core.sh"
elif HUB="$(find_hub_root "${REPO_ROOT}")"; then
  # shellcheck source=templates/ci/scripts/assess-core.sh
  source "${HUB}/templates/ci/scripts/assess-core.sh"
else
  echo "ci-assess: assess-core.sh not found and personal-env hub not discoverable" >&2
  exit 2
fi

HUB=""
HUB="$(find_hub_root "${REPO_ROOT}" 2>/dev/null)" || true
TEMPLATE_ROOT=""
[[ -n "${HUB}" ]] && TEMPLATE_ROOT="${HUB}/templates/ci"

ci_assess_run "${REPO_ROOT}" "${HUB}" "${TEMPLATE_ROOT}"
