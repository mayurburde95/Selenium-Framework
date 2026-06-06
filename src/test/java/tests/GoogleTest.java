package tests;

import baseDriver.BaseTest;
import org.junit.jupiter.api.Test;
import pages.Google.GooglePage;
import utils.ConfigReader;
import utils.LoggerUtil;

public class GoogleTest extends BaseTest {

    @Test
    public void verifyGooglePageLoads() {

        LoggerUtil.info("Starting Google Search Test");

        getDriver().get(ConfigReader.getProperty("url"));

        LoggerUtil.pass("Google launched");

        GooglePage googlePage = new GooglePage(getDriver());

        String actualTitle = googlePage.getPageTitle();

        googlePage.sendKeysToSearchTextBox("Pavan Kakde");
        System.out.println("**********");
        System.out.println(actualTitle);
        System.out.println("**********");

    }
}