package pages.TrentTentsNewsPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

public class TentHomePage extends BasePage {
    private final By SHOP = By.xpath("//a[text()='Shop']");
    private final By SHOP_ALL_TENET = By.xpath("//a[text()='Shop All Tents']");
    private final By TENT = By.xpath("(//img[@alt='Aguja Glamping Tent'])[1]");
    private final By ADD_TO_BASKET = By.xpath("//button[normalize-space()='Add to basket']");
    private final By CART = By.xpath("//span[@class='hfe-cart-count']");
    private final By PRODUCT_NAME = By.xpath("//td[@class='product-name']/a");

    public TentHomePage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return getTitle();
    }
    public void hoverOnShop() {
        hover(SHOP,  waitTimes.DEFAULT_WAIT);
    }
    public void clickOnShopAllTent() {
        click(SHOP_ALL_TENET,  waitTimes.DEFAULT_WAIT);
    }

    public void clickOnTent() {
        click(TENT,  waitTimes.DEFAULT_WAIT);
    }

    public void clickOnAddToBasket() {
        click(ADD_TO_BASKET,  waitTimes.DEFAULT_WAIT);
    }

    public void clickOnCart() {
        click(CART,  waitTimes.DEFAULT_WAIT);
    }

    public String verifyProductName() {
        return getText(PRODUCT_NAME,  waitTimes.DEFAULT_WAIT);
    }

}
