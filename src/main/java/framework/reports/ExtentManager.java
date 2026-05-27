package framework.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ExtentManager {

    private static ExtentReports extent;

    private ExtentManager() {}

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            extent = new ExtentReports();
            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/extent/extent-report.html");
            extent.attachReporter(spark);
            extent.setSystemInfo("Framework", "Selenium Java Enterprise Starter");
        }
        return extent;
    }
}
