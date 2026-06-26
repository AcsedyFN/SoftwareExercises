# §7 Deployment view

**Production deployment:** N/A — nothing is deployed to servers or cloud runtimes.

## CI deployment (GitHub Actions)

| Node | Role |
|------|------|
| `ubuntu-latest` runner | Ephemeral PR validation |
| Temurin JDK 22 | Compile and test Maven modules |
| Maven cache | Speed up dependency resolution |

Workflows:

- `.github/workflows/ci.yml` — build/test Maven modules
- `.github/workflows/ci-baseline.yml` — hub template compliance
- `.github/workflows/gitleaks.yml` — secret scanning

See [`diagrams/deployment.puml`](../diagrams/deployment.puml).
