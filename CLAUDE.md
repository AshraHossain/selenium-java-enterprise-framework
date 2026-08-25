# CLAUDE.md — selenium-java-enterprise-framework

Guidance for Claude Code when working in this repository.

## What this is

A production-style Selenium + TestNG UI/API automation framework (Page
Object Model, cross-browser `DriverFactory`, environment-driven config,
Extent + Allure reporting, GitHub Actions + Jenkins CI) targeting
saucedemo.com (UI) and jsonplaceholder.typicode.com (API). Read
`PLANNING.md` before changing code — it documents the architecture, module
responsibilities, and known gaps in full.

## Framework conventions

This repo follows the SuperClaude Framework structure:

- **`PLANNING.md`** — architecture reference: driver factory, config/
  environment loading, listeners, reporting, CI/CD, and known constraints.
  Read this before touching `src/`.
- **`TASK.md`** — prioritized backlog (High/Medium/Low). Check here before
  starting work — the empty `selenium-tests.yml` workflow and the unwired
  `RetryAnalyzer` are already tracked, not new discoveries.
- **`plugins/README.md`** — plugin extension point placeholder; no plugin
  system exists yet, grid/reporting integrations are wired directly in
  `framework.driver`/`framework.reports`.
- **This is a Java/Maven project, not Python** — no UV tooling applies here
  (UV is this portfolio's Python-only convention). Dependency management is
  plain Maven (`pom.xml`).

## Commands

```bash
mvn clean compile               # verify the project builds
mvn clean test -Denv=qa         # run the full TestNG suite
mvn clean test -Denv=qa -Dbrowser=firefox   # override browser
mvn allure:report               # generate the Allure HTML report
```

## Layout

- `src/main/java/framework/base/BaseTest.java` — `@BeforeMethod`/`@AfterMethod` driver lifecycle; all UI test classes extend this.
- `src/main/java/framework/driver/DriverFactory.java` — `ThreadLocal<WebDriver>`, local (Chrome/Firefox/Edge via WebDriverManager) or Grid (`RemoteWebDriver`) based on `useGrid`.
- `src/main/java/framework/config/ConfigReader.java` — loads `environments/{env}.properties` per `-Denv` (default `qa`); path is working-directory-relative, not classpath-based.
- `src/main/java/framework/pages/` — Page Object Model (`LoginPage`, `InventoryPage`, `CartPage`).
- `src/main/java/framework/listeners/` — `TestListener` (logging, Extent, Allure screenshot-on-failure) and `RetryAnalyzer` (implemented but **not attached to any `@Test`** — see `TASK.md`).
- `src/test/java/framework/api/ApiClient.java` — REST Assured wrapper for API tests (no WebDriver).
- `src/test/java/tests/{smoke,regression,api}/` — the actual suite, wired via `testng.xml`.
- `testng.xml` — suite definition; note `SampleRegressionTest` is compiled but **not listed here** (see `TASK.md`).

## Known gaps — do not "fix" silently

- `.github/workflows/selenium-tests.yml` is tracked but **empty (0 bytes)**.
  `ci.yml` is the real CI workflow. Don't assume `selenium-tests.yml` runs
  anything.
- `RetryAnalyzer` is implemented but never referenced by a `@Test(retryAnalyzer = ...)`
  annotation or suite-wide listener — retries do not currently happen despite
  the class existing.
- These are confirmed, tracked gaps (see `TASK.md`). If asked to fix one,
  the fix is straightforward (add the workflow content or delete the file;
  add `retryAnalyzer = RetryAnalyzer.class` to `@Test` annotations or an
  `IAnnotationTransformer`) — just don't patch around them silently in
  unrelated changes.

## Conventions

- Conventional commits: `feat|fix|test|refactor|docs|chore(scope): description`.
- Keep assertions out of `framework/pages/` — page objects provide actions
  and state queries only; assertions belong in `src/test/java/tests/`.
- Any new test class must be registered in `testng.xml` to actually run.
