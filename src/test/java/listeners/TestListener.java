package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.BaseTest; // Correct import for your project structure
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {
    ExtentReports extent = ExtentManager.getReport();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail(result.getThrowable());

        try {
            // Get driver instance from the running test class
            Object testClass = result.getInstance();
            WebDriver driver = ((BaseTest) testClass).getDriver();

            String path = ScreenshotUtil.captureScreenshot(driver, result.getName());
            if (path != null) {
                test.addScreenCaptureFromPath(path);
            }
        } catch (Exception e) {
            test.fail("Screenshot capture failed: " + e.getMessage());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush(); // This is critical to actually generate the report file!
    }
}