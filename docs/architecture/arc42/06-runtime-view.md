# §6 Runtime view

There is no long-running service. Runtime scenarios are local execution only.

## Scenario: Run a demo (primary path)

1. Learner imports an Eclipse project folder (e.g. `TypeCastingExercises`).
2. Opens a `*Demo` class with a `main` method.
3. IDE compiles with JDK 22 and runs the process; output goes to the IDE console.

## Scenario: Run Maven tests (CI parity)

1. `cd junit-basics` or `cd unit_testing`.
2. `mvn test` — Surefire runs JUnit 5 tests; no deployable artifact is published.

## Scenario: PR validation (GitHub Actions)

1. Workflow checks out repo, runs EditorConfig, sets up JDK 22.
2. Loops `MODULES` env (`junit-basics unit_testing`), runs `mvn -B test` in each.
3. On failure, uploads agent-debug bundle per hub CI pattern.

No sequence diagram for request/response APIs — not applicable. Component and deployment diagrams cover structure and CI.
