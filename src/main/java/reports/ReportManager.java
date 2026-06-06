package reports;

import com.aventstack.extentreports.MediaEntityBuilder;
import org.openqa.selenium.WebDriver;
import utils.ScreenshotUtils;

public class ReportManager {

    public static void stepWithScreenshot(WebDriver driver, String actionName, String message) {

        try {
            String path = ScreenshotUtils.captureScreenshot(driver, actionName);
            ExtentTestManager.getTest().info(message, MediaEntityBuilder.createScreenCaptureFromPath(path).build());
        } catch (Exception e) {
            ExtentTestManager.getTest().info(message);
        }
    }
}