# Enterprise Selenium Java Framework Starter

This repo contains a production-style Selenium + TestNG automation starter with enterprise SDET patterns.

## Included now
- Page Object Model
- Parallel TestNG execution
- Retry analyzer + custom listener
- Log4j2 logger integration
- Allure reporting with failure screenshots
- Extent Reports
- JSON test data reader utility
- Cross-browser driver support (Chrome/Firefox/Edge)
- Environment manager (`-Denv=qa|staging|prod`)
- GitHub Actions CI (`.github/workflows/ci.yml`)
- Docker Selenium Grid (`grid/docker-compose.yml`)
- Jenkins pipeline (`jenkins/Jenkinsfile`)
- API testing starter layer with REST Assured (`framework.api.ApiClient`)

## Run
```bash
mvn clean test -Denv=qa
```

## Grid run
1. `docker compose -f grid/docker-compose.yml up -d`
2. Set `useGrid=true` in selected environment file.
3. `mvn clean test -Denv=prod`

## Reports
- Surefire: `target/surefire-reports/index.html`
- Extent: `test-output/extent/extent-report.html`
- Allure: `allure-results` (generate via `mvn allure:report`)

## Framework

This repo follows the SuperClaude Framework structure used across this
portfolio — see [PLANNING.md](PLANNING.md) for architecture (driver
factory, config loading, listeners, reporting, and known gaps) and
[TASK.md](TASK.md) for the prioritized backlog. `plugins/README.md` is the
reserved extension point for future grid-provider or reporting plugins. See
[CONTRIBUTING.md](CONTRIBUTING.md) for full development setup — this is a
**Java/Maven** project (JDK 17+, `mvn clean test`), not a Python project, so
there's no UV tooling here.
