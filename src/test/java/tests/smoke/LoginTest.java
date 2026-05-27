package tests.smoke;

import com.fasterxml.jackson.databind.JsonNode;
import framework.base.BaseTest;
import framework.data.JsonDataReader;
import framework.listeners.RetryAnalyzer;
import framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void pageSetup() {
        loginPage = new LoginPage(driver);
    }

    @DataProvider(name = "validLogin")
    public Object[][] validLogin() {
        JsonNode data = JsonDataReader.readJson("src/test/resources/testdata/login-data.json");
        return new Object[][]{{data.get("username").asText(), data.get("password").asText()}};
    }

    @Test(dataProvider = "validLogin", retryAnalyzer = RetryAnalyzer.class)
    public void login01_validUserCanLogin(String u, String p) { loginPage.login(u, p); Assert.assertTrue(driver.getCurrentUrl().contains("inventory")); }
    @Test public void login02_lockedOutUserShowsError() { loginPage.login("locked_out_user", "secret_sauce"); Assert.assertTrue(loginPage.isErrorVisible()); }
    @Test public void login03_invalidPasswordShowsError() { loginPage.login("standard_user", "bad_pass"); Assert.assertTrue(loginPage.isErrorVisible()); }
    @Test public void login04_blankUsernameShowsError() { loginPage.login("", "secret_sauce"); Assert.assertTrue(loginPage.isErrorVisible()); }
    @Test public void login05_blankPasswordShowsError() { loginPage.login("standard_user", ""); Assert.assertTrue(loginPage.isErrorVisible()); }
    @Test public void login06_blankCredentialsShowsError() { loginPage.login("", ""); Assert.assertTrue(loginPage.isErrorVisible()); }
    @Test public void login07_problemUserCanAttemptLogin() { loginPage.login("problem_user", "secret_sauce"); Assert.assertTrue(driver.getCurrentUrl().contains("inventory")); }
    @Test public void login08_perfGlitchUserCanLogin() { loginPage.login("performance_glitch_user", "secret_sauce"); Assert.assertTrue(driver.getCurrentUrl().contains("inventory")); }
    @Test public void login09_errorMessageContainsEpicSadface() { loginPage.login("", ""); Assert.assertTrue(loginPage.getErrorText().toLowerCase().contains("epic sadface")); }
    @Test public void login10_pageTitleIsSauceDemo() { Assert.assertTrue(driver.getTitle().toLowerCase().contains("swag labs")); }
}
