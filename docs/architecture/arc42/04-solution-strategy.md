# §4 Solution strategy

## Approach

1. **Topic-per-folder** — each Java concept area is an Eclipse project (e.g. `TypeCastingExercises`, `thread_test`).
2. **Package taxonomy** — `javacheatsheet.<topic>[.<subtopic>]` groups related demos.
3. **Dual build model** — Eclipse for all demos; Maven only where automated CI adds value (JUnit modules). See [ADR 001](../adr/001-dual-build-eclipse-maven.md).
4. **Naming for discoverability** — `*Demo`, `*Reference`, `*Overview` suffixes signal intent (see [ADR 002](../adr/002-module-package-naming.md)).
5. **Minimal dependencies** — standard JDK + JUnit in Maven modules; optional third-party refs called out in README (e.g. Guava in `StripedLocksDemo`).
