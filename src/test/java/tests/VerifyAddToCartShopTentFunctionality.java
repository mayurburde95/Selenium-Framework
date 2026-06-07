package tests;

import baseDriver.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.TrentTentsNewsPage.TentHomePage;
import utils.ConfigReader;

public class VerifyAddToCartShopTentFunctionality extends BaseTest {

    @Test
    public void verifyAddToCartTentFunctionality() throws InterruptedException {

        getDriver().get(ConfigReader.getProperty("url"));
        TentHomePage tenthomePage = new TentHomePage(getDriver());
        tenthomePage.hoverOnShop();
        tenthomePage.clickOnShopAllTent();
        Thread.sleep(5000);
        tenthomePage.clickOnTent();
        Thread.sleep(5000);
        tenthomePage.clickOnAddToBasket();
        Thread.sleep(5000);
        tenthomePage.clickOnCart();
        Thread.sleep(5000);
        String actualProductName = tenthomePage.verifyProductName();
        Assertions.assertEquals("Aguja Glamping Tent", actualProductName,
                "Added product and cart product do not match");
    }
}