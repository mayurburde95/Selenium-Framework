package pages.marlowdiamondfront;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import utils.LoggerUtil;

public class HomePage extends BasePage {

    private final By Engagement_Rings = By.xpath("/html/body/header/nav/div/ul/li[1]/a");
    private final By Wedding_Eternity_Rings = By.xpath("/html/body/header/nav/div/ul/li[3]/a");
    private final By Diamond_Rings = By.xpath("/html/body/header/nav/div/ul/li[2]/a");
    private final By SUPPORT_POPUP = By.cssSelector("div.meshim_widget_widgets_titleBar_MinimizeButton");
    private final By FIRST_RINGS = By.xpath("/html/body/main/section/div[2]/div[3]/div[1]/div[4]/h3");
    private final By Add_To_Bag = By.xpath("//button[normalize-space()='Add to Bag']");

    private final By FULL_ETERNITY_PRINCESS_DIAMOND_RING =
            By.xpath("//a[contains(@href,'princess-full-eternity-diamond-ring')]");
    public HomePage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return getTitle();
    }
    public void clickOnEngagementRings() {
        click(Engagement_Rings,  waitTimes.DEFAULT_WAIT);
    }


    public void clickOnWeddingEternityRings() {
        click(Wedding_Eternity_Rings,  waitTimes.DEFAULT_WAIT);
    }
    public void clickOnFullEternityPrincessDiamondRing() {
        scrollToElement(FULL_ETERNITY_PRINCESS_DIAMOND_RING, waitTimes.DEFAULT_WAIT);
        click(FULL_ETERNITY_PRINCESS_DIAMOND_RING, waitTimes.DEFAULT_WAIT);
    }

    public void hoverOnDiamondRings() {
        hover(Diamond_Rings,  waitTimes.DEFAULT_WAIT);
    }

    public void clickOnAddToBAG() {
        scrollToElement(Add_To_Bag, waitTimes.DEFAULT_WAIT);
        click(Add_To_Bag, waitTimes.DEFAULT_WAIT);
    }

    public void scrollToElementFirstRings() {
        scrollToElement(FIRST_RINGS, waitTimes.DEFAULT_WAIT);

    }


}
