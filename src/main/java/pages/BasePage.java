package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import utils.LoggerUtil;
import utils.WaitTimes;

import java.time.Duration;
import java.util.List;
import reports.ReportManager;

public class BasePage {

    protected WebDriver driver;
    public WaitTimes waitTimes = new WaitTimes();
    public Duration defaultWait = waitTimes.DEFAULT_WAIT;

    public BasePage(WebDriver driver){
        this.driver = driver;
    }

    protected WebElement find(By locator, Duration waitTime){
        return new WebDriverWait(driver, waitTime).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected List<WebElement> findAll(By locator, Duration waitTime){
        return new WebDriverWait(driver, waitTime).until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    protected void click(By locator, Duration waitTime){
        LoggerUtil.info("Clicking element : " + locator);
        WebElement element = find(locator, waitTime);
        element.click();
        ReportManager.stepWithScreenshot(driver, "Click","Clicked : " + locator);
        LoggerUtil.pass("Element clicked successfully");
    }

    protected void sendKeysToElement(By locator, String text, Duration waitTime){
        LoggerUtil.info("Entering keys in Text Box : " + locator);
        WebElement element = find(locator, waitTime);
        element.clear();
        element.sendKeys(text);
        ReportManager.stepWithScreenshot(driver, "sendKeysToElement","Entered text : " + text);
        LoggerUtil.pass("Send keys successfully");
    }

    protected void pressEnter(By locator, Duration waitTime) {
        LoggerUtil.info("Pressing Enter Key: " + locator);
        WebElement element = find(locator, waitTime);
        element.sendKeys(Keys.ENTER);
        ReportManager.stepWithScreenshot(driver, "pressEnter","Pressed Enter Keys : " + locator);
        LoggerUtil.pass("Pressed Enter key successfully");
    }

    protected void clear(By locator, Duration waitTime){
        find(locator, waitTime).clear();
    }

    protected String getText(By locator, Duration waitTime){
        return find(locator, waitTime).getText();
    }

    protected String getAttribute(By locator, String attribute, Duration waitTime){
        return find(locator, waitTime).getAttribute(attribute);
    }

    protected boolean isDisplayed(By locator, Duration waitTime){
        return find(locator, waitTime).isDisplayed();
    }

    protected void selectByText(By locator, String value, Duration waitTime){
        new Select(find(locator, waitTime)).selectByVisibleText(value);
    }

    protected void selectByValue(By locator, String value, Duration waitTime){
        new Select(find(locator, waitTime)).selectByValue(value);
    }

    protected void selectByIndex(By locator, int index, Duration waitTime){
        new Select(find(locator, waitTime)).selectByIndex(index);
    }

    protected void hover(By locator, Duration waitTime){
        new Actions(driver).moveToElement(find(locator, waitTime)).perform();
    }

    protected void doubleClick(By locator, Duration waitTime){
        new Actions(driver).doubleClick(find(locator, waitTime)).perform();
    }

    protected void rightClick(By locator, Duration waitTime){
        new Actions(driver).contextClick(find(locator, waitTime)).perform();
    }

    protected void dragAndDrop(By source, By target, Duration waitTime){
        new Actions(driver).dragAndDrop(find(source, defaultWait), find(target, waitTime)).perform();
    }

    protected void scrollToElement(By locator, Duration waitTime){
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView(true)", find(locator, waitTime));
    }

    protected void jsClick(By locator, Duration waitTime){
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();", find(locator, waitTime));
    }

    protected void uploadFile(By locator, String path, Duration waitTime){
        find(locator, waitTime).sendKeys(path);
    }

    protected void acceptAlert(Duration waitTime){
        new WebDriverWait(driver, waitTime).until(ExpectedConditions.alertIsPresent()).accept();
    }

    protected void dismissAlert(Duration waitTime){
        new WebDriverWait(driver, waitTime).until(ExpectedConditions.alertIsPresent()).dismiss();
    }

    protected void switchToFrame(By locator, Duration waitTime){
        driver.switchTo().frame(find(locator, waitTime));
    }

    protected void switchToDefault(){
        driver.switchTo().defaultContent();
    }

    protected void switchToTab(int index){
        driver.switchTo().window(driver.getWindowHandles().toArray()[index].toString());
    }

    protected void refresh(){
        driver.navigate().refresh();
    }

    protected void back(){
        driver.navigate().back();
    }

    protected void forward(){
        driver.navigate().forward();
    }

    protected String getTitle(){
        return driver.getTitle();
    }

    protected String getCurrentUrl(){
        return driver.getCurrentUrl();
    }
}