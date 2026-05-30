# Shared CI baseline assessment — source from assess-ci.sh or scripts/ci-assess.sh.
# Keep in sync with templates/ci/manifest.yaml

# shellcheck shell=bash

ci_assess_run() {
  local PROJECT="$1"
  local HUB_ROOT="${2:-}"
  local TEMPLATE_ROOT="${3:-}"

  if [[ -z "${TEMPLATE_ROOT}" && -n "${HUB_ROOT}" ]]; then
    TEMPLATE_ROOT="${HUB_ROOT}/templates/ci"
  fi

  local GENERAL_RECOMMENDED=(
    ".editorconfig"
    "scripts/ci-write-step-summary.sh"
    "scripts/ci-agent-debug-bundle.sh"
    "scripts/ci-local.sh"
    "scripts/ci-assess.sh"
  )
  local PLATFORM_OPTIONAL=(
    ".github/dependabot.yml"
    ".github/workflows/gitleaks-scheduled-snapshot.yml"
    ".github/workflows/sonarqube.yml"
  )

  local missing_required=0 missing_recommended=0 warn_placeholder=0

  ci_assess_detect_stack() {
    local stacks=()
    if [[ -f "${PROJECT}/package.json" ]]; then stacks+=("node"); fi
    if [[ -f "${PROJECT}/frontend/package.json" && ! -f "${PROJECT}/package.json" ]]; then
      stacks+=("node (frontend/)")
    fi
    if [[ -f "${PROJECT}/pom.xml" ]]; then stacks+=("java-maven"); fi
    if [[ -f "${PROJECT}/api/package.json" && ! -f "${PROJECT}/package.json" ]]; then
      stacks+=("node (api/)")
    fi
    if ((${#stacks[@]} == 0)); then echo "none"; else printf '%s\n' "${stacks[@]}" | paste -sd ', ' -; fi
  }

  ci_assess_gitleaks_present() {
    [[ -f "${PROJECT}/.github/workflows/gitleaks.yml" ]] && return 0
    [[ -d "${PROJECT}/.github/workflows" ]] && grep -rq 'gitleaks' "${PROJECT}/.github/workflows/" 2>/dev/null
  }

  ci_assess_ci_configured() {
    local f="${PROJECT}/.github/workflows/ci.yml"
    if [[ -f "$f" ]]; then
      grep -q 'configure me\|CI placeholder' "$f" 2>/dev/null && return 1
      return 0
    fi
    for alt in maven.yml java-ci.yml; do
      [[ -f "${PROJECT}/.github/workflows/${alt}" ]] && return 0
    done
    return 1
  }

  echo "CI assess: ${PROJECT}"
  if [[ -n "${TEMPLATE_ROOT}" && -f "${TEMPLATE_ROOT}/README.md" ]]; then
    echo "Template catalog: ${TEMPLATE_ROOT}/README.md"
  else
    echo "Template catalog: personal-env hub templates/ci/README.md"
  fi
  echo "Detected stack hint: $(ci_assess_detect_stack)"
  echo ""

  ci_assess_check_tier() {
    local label="$1"
    shift
    local path full
    echo "## ${label}"
    for path in "$@"; do
      full="${PROJECT}/${path}"
      if [[ -f "${full}" ]]; then
        echo "  ok   ${path}"
      else
        echo "  MISS ${path}"
        if [[ "${label}" == "Recommended (general)" ]]; then
          missing_recommended=1
        fi
      fi
    done
    echo ""
  }

  echo "## Required (general)"
  if [[ -f "${PROJECT}/.github/workflows/ci.yml" ]] || ci_assess_ci_configured; then
    if [[ -f "${PROJECT}/.github/workflows/ci.yml" ]]; then
      echo "  ok   .github/workflows/ci.yml"
    else
      echo "  ok   .github/workflows/ci.yml (via legacy primary workflow)"
    fi
  else
    echo "  MISS .github/workflows/ci.yml"
    missing_required=1
  fi
  if ci_assess_gitleaks_present; then
    echo "  ok   gitleaks (workflow)"
  else
    echo "  MISS gitleaks (workflow)"
    missing_required=1
  fi
  echo ""

  ci_assess_check_tier "Recommended (general)" "${GENERAL_RECOMMENDED[@]}"
  ci_assess_check_tier "Optional (platform/github-actions)" "${PLATFORM_OPTIONAL[@]}"

  if [[ -f "${PROJECT}/.github/workflows/ci.yml" ]] && ! ci_assess_ci_configured; then
    echo "## Warnings"
    echo "  WARN .github/workflows/ci.yml still contains placeholder text"
    if [[ -n "${HUB_ROOT}" ]]; then
      local rel="${PROJECT#${HUB_ROOT}/}"
      echo "       bash templates/ci/scripts/apply-ci-template.sh --project ${rel} --stack node|java-maven|gradle"
    else
      echo "       Apply a stack template from personal-env templates/ci/ (see onboard-new-project skill)"
    fi
    warn_placeholder=1
    echo ""
  fi

  if [[ "${missing_required}" -eq 0 && "${warn_placeholder}" -eq 0 ]]; then
    echo "Result: PASS (required general tier satisfied)"
    return 0
  fi
  if [[ "${missing_required}" -ne 0 ]]; then
    echo "Result: FAIL — missing required CI files"
    if [[ -n "${HUB_ROOT}" ]]; then
      echo "Bootstrap: bash templates/ci/scripts/apply-ci-template.sh --project ${PROJECT#${HUB_ROOT}/} --stack <stack>"
    fi
    return 1
  fi
  echo "Result: WARN — required files present but CI workflow needs stack configuration"
  return 1
}
