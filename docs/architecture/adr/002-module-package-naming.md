# ADR 002: Topic modules and `javacheatsheet.*` naming

- **Status:** Accepted (as-built)
- **Date:** 2026-06-26

## Context

The cheatsheet grew from disparate exercises. Consistent naming helps navigation in IDE and GitHub. README documents a naming table; code follows these patterns across modules.

Observed conventions:

- Packages: `javacheatsheet.<topic>[.<subtopic>]`
- Runnable demos: `<Concept>Demo`
- Reference / overview: `<Concept>Reference`, `<Topic>Overview`
- Eclipse folders: `<Topic>Exercises` (with exceptions `thread_test`, legacy names)

## Decision

Ratify the existing naming scheme as the standard for new content. New topic areas get a dedicated Eclipse folder and matching package prefix under `javacheatsheet.*`.

## Consequences

### Positive

- Predictable file search (`*Demo`, `*Overview`).
- Clear mapping from folder name to package topic.

### Negative / tradeoffs

- Legacy folder names (`UtilExercises`, `thread_test`) remain for compatibility.
- Maven artifact IDs (`junit-guide`) do not mirror folder names.

## Alternatives considered

| Option | Rejected because |
|--------|------------------|
| Rename all folders to kebab-case | High churn, breaks external links/bookmarks |
| Single flat `src/` tree | Loses topic isolation valued in Eclipse workflow |
