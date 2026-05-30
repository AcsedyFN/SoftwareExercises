#!/usr/bin/env bash
# Write a compact agent-friendly Markdown CI summary into $GITHUB_STEP_SUMMARY.
# Hub template: personal-env templates/ci/general/scripts/ci-write-step-summary.sh

set -euo pipefail

if [[ -z "${GITHUB_STEP_SUMMARY:-}" ]]; then
  echo "GITHUB_STEP_SUMMARY is not set; refusing to run." >&2
  exit 1
fi

JOB_STATUS="${JOB_STATUS:-unknown}"
RUN_URL="${RUN_URL:-(no run URL)}"
RUN_ID="${RUN_ID:-unknown}"
HEAD_REF="${GITHUB_HEAD_REF:-${GITHUB_REF_NAME:-(no ref)}}"
SHA="${GITHUB_SHA:-(no sha)}"
WORKFLOW="${GITHUB_WORKFLOW:-(workflow)}"
BUNDLE_NAME="${BUNDLE_ARTIFACT_NAME:-}"

{
  printf '## CI Summary — %s\n\n' "${WORKFLOW}"
  printf '| Field | Value |\n| --- | --- |\n'
  printf '| Status | `%s` |\n' "${JOB_STATUS}"
  printf '| Run | [`%s`](%s) |\n' "${RUN_ID}" "${RUN_URL}"
  printf '| Branch | `%s` |\n' "${HEAD_REF}"
  printf '| Commit | `%s` |\n\n' "${SHA}"

  if [[ "$#" -gt 0 ]]; then
    printf '### Step outcomes\n\n| Step | Outcome |\n| --- | --- |\n'
    for spec in "$@"; do
      name="${spec%%:*}"
      outcome="${spec#*:}"
      [[ -z "${outcome}" ]] && outcome="(skipped)"
      printf '| %s | `%s` |\n' "${name}" "${outcome}"
    done
    printf '\n'
  fi

  if [[ "${JOB_STATUS}" != "success" ]]; then
    shopt -s nullglob
    logs=( *.log )
    shopt -u nullglob
    if (( ${#logs[@]} > 0 )); then
      printf '### Failure tails (last 80 lines per log)\n\n'
      for f in "${logs[@]}"; do
        [[ -s "$f" ]] || continue
        printf '<details><summary><code>%s</code></summary>\n\n' "${f}"
        printf '```\n'
        tail -n 80 "$f" 2>/dev/null || true
        printf '\n```\n\n</details>\n\n'
      done
    fi
  fi

  printf '### Agent retrieval (layered)\n\n'
  printf 'Read this summary first; only escalate if the cause is unclear.\n\n'
  printf '```bash\n'
  if [[ -n "${BUNDLE_NAME}" ]]; then
    printf 'gh run download %s -n %s\n\n' "${RUN_ID}" "${BUNDLE_NAME}"
  else
    printf 'gh run view %s --json artifacts -q '\''.artifacts[].name'\''\n\n' "${RUN_ID}"
  fi
  printf 'gh run view %s --log-failed\n\n' "${RUN_ID}"
  printf 'gh run view %s --log\n' "${RUN_ID}"
  printf '```\n'
} >> "${GITHUB_STEP_SUMMARY}"
