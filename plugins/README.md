# plugins/

Reserved for SuperClaude Framework plugin extensions for this project (e.g.
additional browser providers, a BrowserStack/Sauce Labs cloud-grid adapter,
or custom Allure/Extent report processors packaged as plugins).

No plugins are defined yet. `selenium-java-enterprise-framework` currently
wires browser/reporting integrations directly (`framework.driver.DriverFactory`,
`framework.reports.AllureManager`/`ExtentManager`) rather than through an
installable plugin interface — see `PLANNING.md` for the current
architecture.
