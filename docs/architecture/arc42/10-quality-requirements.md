# §10 Quality requirements

| ID | Requirement | Verification |
|----|-------------|--------------|
| Q1 | Demos compile on JDK 22 | Manual IDE run; Maven modules in CI |
| Q2 | Consistent naming | README + ADR 002; code review |
| Q3 | No secrets in repo | Gitleaks workflow |
| Q4 | EditorConfig compliance | CI EditorConfig step |
| Q5 | JUnit examples stay green | `mvn test` in CI modules |

Formal quality tree / scenarios beyond this table are not maintained — acceptable for a reference repo.
