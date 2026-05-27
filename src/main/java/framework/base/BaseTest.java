package framework.base;

import framework.config.ConfigReader;
import framework.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        DriverFactory.initDriver();

        driver = DriverFactory.getDriver();

        driver.get(
                ConfigReader.getProperty("baseUrl")
        );
    }

    @AfterMethod
    public void teardown() {

        DriverFactory.quitDriver();
    }
}