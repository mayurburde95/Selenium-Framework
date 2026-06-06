package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

      public static String captureScreenshot(WebDriver driver, String actionName) {

          String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
          String testName = reports.ExtentTestManager.getTestName();
          int stepNo = reports.ExtentTestManager.getNextStep();
          String screenshotName = testName + "_STEP_" + String.format("%03d", stepNo) + "_" + actionName + "_" + timestamp + ".png";
          String screenshotDir = System.getProperty("user.dir") + File.separator + "screenshots";
          new File(screenshotDir).mkdirs();
          String destination = screenshotDir + File.separator + screenshotName;
          File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
          try {
              FileUtils.copyFile(src, new File(destination));
          } catch (IOException e) {
              throw new RuntimeException(e);
          }
      return new File(destination).getAbsolutePath();
    }
}