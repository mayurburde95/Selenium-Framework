package listeners;
import baseDriver.BaseTest;
import baseDriverFactory.DriverFactory;
import com.aventstack.extentreports.Status;
import org.junit.jupiter.api.extension.*;

import reports.ExtentManager;
import reports.ExtentTestManager;
import utils.LoggerUtil;
import utils.ScreenshotUtils;

public class TestListener implements BeforeTestExecutionCallback, TestWatcher {

    @Override
    public void beforeTestExecution(ExtensionContext context) {

        LoggerUtil.info("===== TEST STARTED : " + context.getDisplayName() + " =====");
        String testName = context.getDisplayName();
        ExtentTestManager.setTest(ExtentManager.getInstance().createTest(testName));
    }

    @Override
    public void testSuccessful(ExtensionContext context) {

        ExtentTestManager.getTest().log(Status.PASS, "Test Passed");
        LoggerUtil.info("===== TEST FINISHED : " + context.getDisplayName() + " =====");
        DriverFactory.quitDriver();
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {

        LoggerUtil.error("===== TEST FAILED =====");
        LoggerUtil.error("Test Name : " + context.getDisplayName());
        LoggerUtil.error("Reason : " + cause.getMessage());
        ExtentTestManager.getTest().log(Status.FAIL, cause.getMessage());
        try {
            String screenshotPath = ScreenshotUtils.captureScreenshot(BaseTest.getDriver(), context.getDisplayName());
            LoggerUtil.info("Screenshot captured at : " + screenshotPath);
            ExtentTestManager.getTest().addScreenCaptureFromPath(screenshotPath);
        } catch (Exception e) {
            LoggerUtil.error("Failed to capture screenshot : " + e.getMessage());
        }
        DriverFactory.quitDriver();
    }
}