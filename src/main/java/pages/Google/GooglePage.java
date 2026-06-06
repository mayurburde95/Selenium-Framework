package pages.Google;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import utils.LoggerUtil;

public class GooglePage extends BasePage {

    // Locator
    private final By SEARCH_TEXTBOX = By.xpath("//*[@id=\"APjFqb\"]");

    // Constructor
    public GooglePage(WebDriver driver) {
        super(driver);
    }

    // Methods
    public String getPageTitle() {
        return getTitle();
    }

    public void sendKeysToSearchTextBox(String propertyName) {
        LoggerUtil.info("Entering search text : " + propertyName);
        sendKeysToElement(SEARCH_TEXTBOX, propertyName, waitTimes.DEFAULT_WAIT);
        LoggerUtil.info("Pressing ENTER");
        pressEnter(SEARCH_TEXTBOX, waitTimes.DEFAULT_WAIT);
    }
}