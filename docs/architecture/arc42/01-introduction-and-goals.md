# §1 Introduction and goals

## Purpose

**java-cheatsheet** is a publication-oriented collection of runnable Java examples and short notes covering core language features, collections, concurrency, design patterns, and JUnit 5. Each demo is a small `main` or test class meant to be executed from an IDE.

## Stakeholders

| Stakeholder | Interest |
|-------------|----------|
| Learner / reader | Run demos, read inline notes |
| Maintainer | Add topics, keep naming and layout consistent |
| CI / hub | Verify Maven test modules on PRs |

## Quality goals

| Goal | Approach |
|------|----------|
| Clarity | One concept per demo class; `*Overview` / `*Reference` entry points |
| Runnable | Every demo compiles and runs under JDK 22 in Eclipse |
| Low ceremony | No application server, database, or shared runtime |
| CI signal | Maven modules run on GitHub Actions for JUnit examples |
