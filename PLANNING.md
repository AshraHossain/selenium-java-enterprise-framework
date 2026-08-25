# PLANNING.md — selenium-java-enterprise-framework

## What this is

A production-style Selenium + TestNG UI/API test automation framework
targeting [saucedemo.com](https://www.saucedemo.com) (UI) and
[jsonplaceholder.typicode.com](https://jsonplaceholder.typicode.com) (API).
It bundles the standard enterprise SDET pieces: Page Object Model, a
thread-local cross-browser `DriverFactory` (local + Selenium Grid), retry
logic, dual reporting (Extent + Allure), environment-driven config, and both
GitHub Actions and Jenkins pipelines.

Build/dependency management is **Maven** (`pom.xml`) — this is a Java
project, not Python, so there is no UV migration here (see the portfolio's
UV convention, which is Python-only).

## Architecture

```
testng.xml (suite definition, TestListener registered)
        │
        ├── Smoke UI Tests      -> tests.smoke.LoginTest
        ├── Regression UI Tests -> tests.regression.InventoryTest, CartCheckoutTest
        └── API Tests           -> tests.api.UsersApiTest
                │
                ▼
        framework.base.BaseTest   (@BeforeMethod/@AfterMethod: init/quit driver)
                │
                ▼
        framework.driver.DriverFactory   (ThreadLocal<WebDriver>; local or Grid)
                │
                ▼
        framework.config.ConfigReader   (-Denv=qa|staging|prod -> environments/*.properties)
                │
        framework.pages.*   (LoginPage, InventoryPage, CartPage — Page Object Model)
                │
        framework.listeners.TestListener   (onTestStart/Success/Failure -> logs, Extent, Allure)
                │
        framework.listeners.RetryAnalyzer   (retries a failed @Test up to 2x)
```

API tests (`tests.api.UsersApiTest`) do not extend `BaseTest` and don't spin
up a WebDriver — they go through `framework.api.ApiClient.baseRequest()`
(REST Assured, base URI from `apiBaseUrl` in the environment properties).

### Module responsibilities

| Module | Path | Purpose |
|---|---|---|
| Base test | `framework/base/BaseTest.java` | `@BeforeMethod` inits the driver via `DriverFactory` and navigates to `baseUrl`; `@AfterMethod` quits it. All UI test classes extend this. |
| Driver factory | `framework/driver/DriverFactory.java` | `ThreadLocal<WebDriver>`. Reads `browser`/`headless`/`useGrid` from config; builds a local Chrome/Firefox/Edge driver via WebDriverManager, or a `RemoteWebDriver` against `gridUrl` when `useGrid=true`. |
| Config reader | `framework/config/ConfigReader.java` | Loads `src/main/resources/environments/{env}.properties` based on the `-Denv` system property (default `qa`). Static initializer — fails fast if the file is missing. |
| Page objects | `framework/pages/LoginPage.java`, `InventoryPage.java`, `CartPage.java` | Standard POM: locators as `By` constants, action methods, no assertions. |
| API client | `test/java/framework/api/ApiClient.java` | REST Assured wrapper; `baseRequest()` sets `apiBaseUrl` and a JSON content-type header. Test-scope only (not in `src/main`). |
| Listeners | `framework/listeners/TestListener.java`, `RetryAnalyzer.java` | `TestListener` (registered in `testng.xml`) logs via Log4j2, drives Extent report entries, and on failure captures a screenshot + Allure attachment (skipped gracefully for non-UI/API tests where the driver is null). `RetryAnalyzer` retries a failing `@Test` up to 2 times — **not wired into `testng.xml`/any `@Test` annotation yet**, see `TASK.md`. |
| Reports | `framework/reports/AllureManager.java`, `ExtentManager.java` | Allure screenshot attachment helper; singleton Extent report instance flushed in `TestListener.onFinish`. |
| Utils | `framework/utils/WaitUtil.java`, `ScreenshotUtil.java` | Explicit-wait helpers (`waitForVisibility`, `clickWithFallback`) and screenshot capture to `test-output/screenshots/`. |
| Data | `framework/data/JsonDataReader.java`, `test/resources/testdata/login-data.json` | JSON test-data loading utility. |
| Tests | `test/java/tests/smoke/LoginTest.java`, `tests/regression/InventoryTest.java`, `CartCheckoutTest.java`, `tests/api/UsersApiTest.java` | The suite as wired into `testng.xml`. |

### Environments

`src/main/resources/config.properties` maps `qa`/`staging`/`prod` to
`src/main/resources/environments/{env}.properties`. Each environment file
sets `browser`, `baseUrl`, `apiBaseUrl`, `headless`, `implicitWait`,
`useGrid`, `gridUrl`. Select an environment with `-Denv=<name>` (defaults to
`qa`); override the browser per-run with `-Dbrowser=<name>`.

### CI/CD

- **`.github/workflows/ci.yml`** — matrix build (chrome, firefox) on push/PR
  to main/master: `mvn clean test -Denv=qa -Dbrowser=<browser>`, uploads
  Surefire and Allure result artifacts.
- **`.github/workflows/selenium-tests.yml`** — present but **empty (0
  bytes)**. Not a working workflow; see `TASK.md`.
- **`jenkins/Jenkinsfile`** — `mvn clean test -Denv=qa`, archives Surefire/
  Allure/test-output artifacts, publishes JUnit results.
- **`grid/docker-compose.yml`** — Selenium Grid (hub + Chrome/Firefox nodes,
  version 4.21.0) for `useGrid=true` runs. Requires Docker Desktop running
  locally to use.

## Key design constraints

- **Java 17 / Maven** — `maven.compiler.source/target=17`, plain `pom.xml`
  dependency management (Selenium 4.21.0, TestNG 7.10.2, WebDriverManager
  5.8.0, Allure 2.27.0, REST Assured 5.4.0, Log4j2 2.23.1, ExtentReports
  5.1.1, Jackson 2.17.1).
- **`ConfigReader` reads from a relative file path** — `"src/main/resources/environments/" + env + ".properties"` is resolved relative to the process's working directory, not the classpath. Running Maven from the repo root (the normal case) works; running from elsewhere would break it.
- **`RetryAnalyzer` exists but isn't attached** — no `@Test(retryAnalyzer = RetryAnalyzer.class)` annotation anywhere in the test classes, and it isn't registered as a default retry analyzer in `testng.xml`. It's dead code until wired in.
- **`SampleRegressionTest.java` is not in the suite** — it exists under `tests/regression/` but `testng.xml` only lists `InventoryTest` and `CartCheckoutTest` for the "Regression UI Tests" `<test>` block. It still gets compiled and would run if added to a suite, but isn't part of any configured run today.
- **Build artifacts are correctly gitignored** — `target/`, `.idea/`, `*.iml`, `allure-results/`, `allure-report/`, `test-output/`, `logs/` are all excluded. Only 34 files are actually tracked; the large on-disk footprint (~1240 files) is Maven/Allure/Extent output, not source.
- **Docker Grid is optional** — `useGrid=false` by default in all three environment files; local WebDriverManager-managed browsers are the default path and don't require Docker.

## Next steps (not yet done)

- Wire `RetryAnalyzer` into the test classes or `testng.xml` (`<test-failure-listeners>` won't retry automatically — TestNG requires either the `@Test` annotation attribute or an `IAnnotationTransformer`).
- Either populate or remove `.github/workflows/selenium-tests.yml` (currently empty).
- Add `SampleRegressionTest` to `testng.xml`, or remove it if it was scaffolding.
- No `src/test/java` package for `InventoryPage`/`CartPage` interaction tests beyond what's listed — extend coverage as the app under test grows.
