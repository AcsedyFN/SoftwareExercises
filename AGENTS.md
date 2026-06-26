# java-cheatsheet — agent notes

Runnable Java cheatsheet modules (Eclipse-style folders, no root `pom.xml`). CI tests **`junit-basics`** and **`unit_testing`** via Maven; other modules are IDE-run demos.

## Architecture

As-built structure, ADRs, and diagrams: [`docs/architecture/README.md`](docs/architecture/README.md). Reference repo — documents module layout and CI, not a deployed service.


## Hub CI baseline (mandatory)

This repo is onboarded in **personal-env**. Before handoff or opening a PR, confirm CI matches the hub template catalog:

```bash
bash scripts/ci-assess.sh
```

GitHub also runs **`.github/workflows/ci-baseline.yml`** on pull requests to `main`.

If assessment fails, from the **personal-env hub root**:

```bash
bash templates/ci/scripts/apply-ci-template.sh --project projects/java-cheatsheet --stack java-maven-multi --platform github-actions
```

Catalog and tiers: personal-env **`templates/ci/README.md`**.

## Local CI gate

Before commit, mirror GitHub CI when workflows exist:

```bash
bash scripts/ci-local.sh
```

Use **`bash scripts/ci-local.sh --quick`** when dependencies are already installed.

On CI failure, read the run Step Summary and download the **`agent-debug-<run_id>-<job>`** artifact before streaming full logs.
