package framework.pages;

import framework.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String username, String password) {
        WaitUtil.waitForVisibility(usernameInput).clear();
        WaitUtil.waitForVisibility(usernameInput).sendKeys(username);
        WaitUtil.waitForVisibility(passwordInput).clear();
        WaitUtil.waitForVisibility(passwordInput).sendKeys(password);
        WaitUtil.clickWithFallback(loginButton);
    }

    public boolean isErrorVisible() {
        return !driver.findElements(errorMessage).isEmpty();
    }

    public String getErrorText() {
        return isErrorVisible() ? driver.findElement(errorMessage).getText() : "";
    }
}
