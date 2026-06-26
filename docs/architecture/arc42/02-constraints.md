# §2 Constraints

## Technical

- **JDK 22** (Maven `pom.xml` compiler source/target; Eclipse projects target the same).
- **No root `pom.xml`** — modules are independent Eclipse projects; only `junit-basics` and `unit_testing` use Maven.
- **JUnit 5.10.0** in Maven modules (Surefire 3.5.2).
- **Hub CI baseline** — EditorConfig, Gitleaks, `ci-baseline.yml` from personal-env templates.

## Organizational

- Evolved from a personal exercise collection (`SoftwareExercises`); module names retain Eclipse-style folder names.
- Runnable demos are IDE-first; automated tests cover a subset only.

## Conventions

See [ADR 002](../adr/002-module-package-naming.md) and root `README.md` naming table.
