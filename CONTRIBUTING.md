# Contributing to selenium-java-enterprise-framework

Read [PLANNING.md](PLANNING.md) first — it documents the architecture
(driver factory, config/environment loading, listeners, reporting) and
known gaps (`RetryAnalyzer` not wired in, an empty CI workflow file,
`SampleRegressionTest` not in the suite) tracked in [TASK.md](TASK.md), so
you don't rediscover them from scratch.

## Development Setup

This is a **Java/Maven** project — no UV, no Python tooling involved.
Requires JDK 17+ and Maven (verified in this environment: JDK 21, Maven
3.9.12).

```bash
mvn clean compile        # verify the project builds
mvn clean test -Denv=qa  # run the full TestNG suite (default env: qa)
```

Override browser or environment per run:

```bash
mvn clean test -Denv=qa -Dbrowser=firefox
mvn clean test -Denv=staging
```

### Selenium Grid (optional)

`useGrid=false` by default in every environment file — most local/CI runs
don't need this. To run against a Dockerized Grid instead:

```bash
docker compose -f grid/docker-compose.yml up -d
# set useGrid=true in the target environment's .properties file
mvn clean test -Denv=prod
```

Requires Docker Desktop's daemon to be running.

## Framework

This repo follows the SuperClaude Framework structure — see
[PLANNING.md](PLANNING.md) for architecture and [TASK.md](TASK.md) for the
prioritized backlog.

## Guidelines

- New locators/actions go in `framework/pages/` (Page Object Model) — keep
  assertions out of page objects, they belong in the `tests/` classes.
- New UI test classes extend `framework.base.BaseTest`; API test classes
  use `framework.api.ApiClient.baseRequest()` directly and do not extend
  `BaseTest` (no WebDriver needed).
- Register any new test class in `testng.xml` — a class that exists under
  `src/test/java` but isn't listed there will compile but never run (see
  `SampleRegressionTest` in `TASK.md`).
- Environment-specific values go in `src/main/resources/environments/*.properties`,
  never hardcoded in test/page-object code.
- Conventional commits: `feat|fix|test|refactor|docs|chore(scope): description`.

## Definition of done

- `mvn clean test -Denv=qa` green.
- New behavior documented in `PLANNING.md` if it changes the architecture,
  suite structure, or environment configuration.
