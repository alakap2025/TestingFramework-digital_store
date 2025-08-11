package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage  extends BasePage {

    WebDriver driver = new ChromeDriver();
    //WebDriver wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    WebElement iphoneLink;
    WebElement iPhone16Link;
    WebElement countrySelectDropDown;



    public void hoverOnElement(WebElement element)
    {
        Actions actions = new Actions(driver);
        actions.moveToElement(iphoneLink).perform();
    }

    public void clickIPhone()
    {
        iphoneLink.click();
    }
    public void clickIPhone16()
    {
        iPhone16Link.click();
    }








}
