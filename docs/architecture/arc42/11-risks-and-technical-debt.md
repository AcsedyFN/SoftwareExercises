# §11 Risks and technical debt

| Risk / debt | Impact | Mitigation |
|-------------|--------|------------|
| Eclipse modules not in CI | Demo breakage may go unnoticed | Spot-check when editing; consider optional compile job |
| No root Maven reactor | Module list duplicated in CI env | Document in ADR 001; update `ci.yml` when adding Maven modules |
| Optional deps (Guava) | `StripedLocksDemo` may not compile without manual classpath | README note; read-only or add dependency if promoted |
| Legacy folder names (`thread_test`, `UtilExercises`) | Inconsistent casing vs `*Exercises` pattern | Rename only with deliberate migration ADR |
