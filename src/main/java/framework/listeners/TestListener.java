package framework.listeners;

import com.aventstack.extentreports.ExtentTest;
import framework.driver.DriverFactory;
import framework.reports.AllureManager;
import framework.reports.ExtentManager;
import framework.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final Logger LOGGER = LogManager.getLogger(TestListener.class);
    private static final ThreadLocal<ExtentTest> EXTENT_TEST = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        EXTENT_TEST.set(ExtentManager.getInstance().createTest(result.getName()));
        LOGGER.info("STARTING TEST: {}", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest extentTest = EXTENT_TEST.get();
        if (extentTest != null) {
            extentTest.pass("Passed");
        }
        LOGGER.info("PASSED TEST: {}", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LOGGER.error("FAILED TEST: {}", result.getName(), result.getThrowable());
        ExtentTest extentTest = EXTENT_TEST.get();
        if (extentTest != null) {
            extentTest.fail(result.getThrowable());
        }

        WebDriver driver = DriverFactory.getDriver();
        if (driver != null) {
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName());
            AllureManager.attachScreenshot(driver);
            if (extentTest != null) {
                extentTest.addScreenCaptureFromPath(screenshotPath);
            }
        } else {
            LOGGER.warn("Skipping screenshot capture for non-UI test: {}", result.getName());
        }
    }

    @Override
    public void onStart(ITestContext context) {
        LOGGER.info("TEST SUITE STARTED: {}", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getInstance().flush();
        EXTENT_TEST.remove();
        LOGGER.info("TEST SUITE FINISHED: {}", context.getName());
    }
}
