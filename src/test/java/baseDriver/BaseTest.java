package baseDriver;

import baseDriverFactory.DriverFactory;
import listeners.TestListener;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import reports.ExtentManager;

@ExtendWith(TestListener.class)
public class BaseTest {

    public static WebDriver getDriver() {
        return DriverFactory.getDriver();
    }

    @BeforeEach
    public void setUp() {
        DriverFactory.initDriver();
    }

    @AfterAll
    public static void flushReport() {
        ExtentManager.getInstance().flush();
    }
}