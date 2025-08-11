package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {
    BasePage actions;

    @FindBy()
    WebElement promoCodeField;

    @FindBy()
    WebElement applyButton;

    public CartPage(WebDriver driver)
    {
       actions = new BasePage();
    }

    public void applyPromoCode(String code)
    {
        actions.sendKeys(promoCodeField, code);
        actions.click(applyButton);
    }


}
