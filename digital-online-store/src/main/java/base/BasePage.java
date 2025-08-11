package base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.Set;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    private Actions actions;
    private Select select;

    //
    public void BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
        this.actions = new Actions(driver);


    }

    //Navigate to URL
    public void navigateTo(String url)
    {
        driver.get(url);
    }

    //Wait for Element to be visible
    public void waitForVisibility(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    //Wait for element to be clickable
    public void waitForClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    //verify if element present
    public boolean isElementPresent(By locator)
    {
        try
        {
            return  driver.findElement(locator).isDisplayed();
        }
        catch(Exception e)
        {
            return  false;
        }
    }
    //getTitle
    public String getTitleOfWindow(WebDriver driver)
    {
        return driver.getTitle();
    }

    //get CurrentUrl
    public String getCurrentUrl()
    {
        return  driver.getCurrentUrl();
    }

    //Click
    public void click(WebElement element) {
        element.click();
    }

    //sendkeys
    public void sendKeys(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }

    //doubleClick
    public void doubleClick(WebElement element) {
        actions.doubleClick(element).perform();
    }

    //rightClick
    public void rightClick(WebElement element) {
        actions.contextClick(element).perform();
    }

    //mouseHover
    public void mouseHover(WebElement element) {
        actions.moveToElement(element).perform();
    }

    //drag and drop
    public void dragAndDrop(WebElement source, WebElement target) {
        actions.dragAndDrop(source, target).perform();
    }


    //scroll to element
    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    //scroll by pixel
    public void scrollBy(int x, int y) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(" + x + "," + y + ")");
    }

    //select from Dropdown
    public void selectByVisibleText(WebElement dropDown, String text) {
        new Select(dropDown).selectByVisibleText(text);
    }

    public void selectByValue(WebElement dropDown, String value) {
        new Select(dropDown).selectByValue(value);
    }

    public void selectByIndex(WebElement element, int index) {
        new Select(element).selectByIndex(index);
    }


    //Switch to frame
    public void switchToFrame(WebElement iFrameElement) {
        driver.switchTo().frame(iFrameElement);
    }

    public void switchToFrameByIndex(int index) {
        driver.switchTo().frame(index);
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    //Alert Handling
    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }

    public void dismissAlert() {
        driver.switchTo().alert().dismiss();
    }

    public String getAlertText() {
        return driver.switchTo().alert().getText();
    }

    public void sendAlertText(String text) {
        driver.switchTo().alert().sendKeys(text);
    }

    //window Handling
    public void switchToWindow(String windowTitle) {
        String currentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            driver.switchTo().window(window);
            if (driver.getTitle().equals(windowTitle)) ;
            return;
        }
        driver.switchTo().window(currentWindow);
    }

    public void switchToNewWindow() {
        String currentWindow = driver.getWindowHandle();
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(currentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    //clear cookies
    public void clearCookies()
    {
        driver.manage().deleteAllCookies();
    }


}


