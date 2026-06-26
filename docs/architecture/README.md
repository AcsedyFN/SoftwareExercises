# Architecture documentation — java-cheatsheet

As-built documentation for this **reference / cheatsheet repository** (runnable Java demos, not a deployed service).

| Kind | Location |
|------|----------|
| arc42 sections | [`arc42/`](arc42/) |
| ADRs | [`adr/`](adr/) |
| Diagrams | [`diagrams/`](diagrams/) |

## arc42 index

| § | Section | File |
|---|---------|------|
| 1 | Introduction and goals | [01-introduction-and-goals.md](arc42/01-introduction-and-goals.md) |
| 2 | Constraints | [02-constraints.md](arc42/02-constraints.md) |
| 3 | Context and scope | [03-context-and-scope.md](arc42/03-context-and-scope.md) |
| 4 | Solution strategy | [04-solution-strategy.md](arc42/04-solution-strategy.md) |
| 5 | Building block view | [05-building-block-view.md](arc42/05-building-block-view.md) |
| 6 | Runtime view | [06-runtime-view.md](arc42/06-runtime-view.md) |
| 7 | Deployment view | [07-deployment-view.md](arc42/07-deployment-view.md) |
| 8 | Cross-cutting concepts | [08-crosscutting-concepts.md](arc42/08-crosscutting-concepts.md) |
| 9 | Architecture decisions | [09-architecture-decisions.md](arc42/09-architecture-decisions.md) |
| 10 | Quality requirements | [10-quality-requirements.md](arc42/10-quality-requirements.md) |
| 11 | Risks and technical debt | [11-risks-and-technical-debt.md](arc42/11-risks-and-technical-debt.md) |
| 12 | Glossary | [12-glossary.md](arc42/12-glossary.md) |

## ADRs

| # | Title | Status |
|---|-------|--------|
| [001](adr/001-dual-build-eclipse-maven.md) | Eclipse-first modules with Maven CI subset | Accepted (as-built) |
| [002](adr/002-module-package-naming.md) | Topic modules and `javacheatsheet.*` naming | Accepted (as-built) |

## Diagrams

| File | View |
|------|------|
| [context.puml](diagrams/context.puml) | Learner, IDE, repo |
| [components.puml](diagrams/components.puml) | Topic modules and CI modules |
| [deployment.puml](diagrams/deployment.puml) | GitHub Actions CI pipeline |

**Last extracted:** 2026-06-26 · git `1e04d7c`

## Drift / follow-ups

- No root aggregator `pom.xml`; CI lists modules explicitly in `.github/workflows/ci.yml`.
- `StripedLocksDemo` references Guava without a declared dependency — treat as read-only or add dependency locally.
- Eclipse-only modules are not compiled in CI; regression coverage is limited to `junit-basics` and `unit_testing`.
