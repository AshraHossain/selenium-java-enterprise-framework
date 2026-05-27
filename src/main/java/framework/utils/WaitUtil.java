package framework.utils;

import framework.driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtil {

    public static WebElement waitForVisibility(By locator) {

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(10)
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    public static WebElement waitForClickable(By locator) {
        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(10)
        );
        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    public static void waitForUrlContains(String urlPart) {
        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(10)
        );
        wait.until(ExpectedConditions.urlContains(urlPart));
    }

    public static void clickWithFallback(By locator) {
        WebElement element = waitForClickable(locator);
        try {
            element.click();
        } catch (Exception e) {
            ((JavascriptExecutor) DriverFactory.getDriver()).executeScript("arguments[0].click();", element);
        }
    }
}
