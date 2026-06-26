# §3 Context and scope

## Business context

This repository is a **learning reference**, not a product with users, APIs, or production deployment. Value is in isolated, runnable examples that illustrate Java language and library behavior.

## System boundary

| In scope | Out of scope |
|----------|--------------|
| Demo classes with `main` or JUnit tests | Web apps, microservices, persistence layers |
| Eclipse project layout per topic | Single unified Maven reactor |
| GitHub Actions CI for Maven modules | Runtime hosting or release artifacts |
| Short inline comments in source | Full tutorial prose (README is the index) |

## External actors

- **Learner** — imports Eclipse projects or runs Maven tests locally.
- **GitHub Actions** — runs PR validation on listed Maven modules.
- **IDE (Eclipse / IntelliJ / VS Code)** — primary execution environment for demos.

See [`diagrams/context.puml`](../diagrams/context.puml).
