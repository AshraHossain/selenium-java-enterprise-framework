# TASK.md — selenium-java-enterprise-framework

Priority task list. See `PLANNING.md` for architecture context.

## High priority

- [ ] **Empty `.github/workflows/selenium-tests.yml`** — the file exists
  (tracked in git) but is 0 bytes, so it contributes no CI coverage.
  Either populate it with a real workflow or delete it — `ci.yml` already
  covers the chrome/firefox matrix build.
- [ ] **`RetryAnalyzer` is not wired in** — `framework/listeners/RetryAnalyzer.java`
  implements `IRetryAnalyzer` (retries up to 2x) but no `@Test` annotation
  references it (`retryAnalyzer = RetryAnalyzer.class`), and it's not
  registered suite-wide in `testng.xml`. As shipped, flaky-test retry does
  not actually happen.

## Medium priority

- [ ] **`SampleRegressionTest` not in `testng.xml`** — it's compiled but not
  part of the "Regression UI Tests" `<test>` block (which only lists
  `InventoryTest`, `CartCheckoutTest`). Decide whether to add it or remove
  it as leftover scaffolding.
- [ ] **`ConfigReader` uses a working-directory-relative path** — 
  `"src/main/resources/environments/" + env + ".properties"` (not a
  classpath resource lookup). Works when Maven is run from the repo root
  (the standard case); would break from any other working directory. Not a
  bug in normal CI/local use, but worth converting to a classpath resource
  load for robustness.
- [ ] **Parallel execution is off** — `testng.xml` has
  `parallel="false" thread-count="1"`. `DriverFactory` already uses a
  `ThreadLocal<WebDriver>`, so the framework is architecturally ready for
  parallel runs; enabling it just needs `parallel="methods"` (or
  `"classes"`) plus a thread-count tuned to CI capacity.

## Low priority / infra

- [x] Git repository initialized; `.gitignore` correctly excludes all
  Maven/Allure/Extent build output (`target/`, `allure-results/`,
  `allure-report/`, `test-output/`, `.idea/`, `*.iml`, `logs/`) — confirmed
  only 34 files are actually tracked despite the large on-disk footprint.
- [x] `mvn clean compile` verified working in this environment (Java 21
  JDK, Maven 3.9.12 present) — see `CONTRIBUTING.md` for commands.
- [ ] Docker Selenium Grid (`grid/docker-compose.yml`) — not verified in
  this environment; Docker Desktop's daemon was down during this migration
  session. `useGrid=false` by default, so this doesn't block local/CI runs.
- [ ] No Dockerfile for the framework itself — only the Grid's
  `docker-compose.yml` (which references upstream `selenium/hub` and
  `selenium/node-*` images, no custom image to build).
