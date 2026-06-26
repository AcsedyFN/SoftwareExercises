# ADR 001: Eclipse-first modules with Maven CI subset

- **Status:** Accepted (as-built)
- **Date:** 2026-06-26

## Context

The repository contains many small Eclipse/JPMS projects with `main`-based demos. Adding a root Maven reactor would force restructuring legacy layouts. Hub CI nonetheless requires automated verification on pull requests.

Observed state:

- Ten Eclipse topic folders plus `thread_test` — no `pom.xml`.
- Two Maven folders: `junit-basics`, `unit_testing`.
- `.github/workflows/ci.yml` sets `MODULES: junit-basics unit_testing` and loops `mvn -B test`.

## Decision

Keep **Eclipse-first** layout for all demo modules. Use **Maven only** for modules that benefit from automated JUnit CI. Do not introduce a root aggregator POM unless a future migration ADR supersedes this one.

## Consequences

### Positive

- Preserves IDE import workflow documented in README.
- CI stays fast and focused on testable modules.
- Minimal change surface for learners browsing by topic folder.

### Negative / tradeoffs

- Demo modules are not compiled in CI.
- New Maven modules must be added manually to `MODULES` in `ci.yml`.

## Alternatives considered

| Option | Rejected because |
|--------|------------------|
| Root Maven multi-module POM | Large refactor; fights Eclipse-centric history |
| CI compile all Eclipse projects | Slower; requires unified build tooling |
| No CI | Conflicts with hub baseline requirements |
