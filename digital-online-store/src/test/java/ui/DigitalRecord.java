package ui;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.MongoUtils;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class DigitalRecord extends BaseTest{

    @DataProvider(name = "promodata")
    public Object[][] getPromoCodes()
    {
        return MongoUtils.getPromoCodesFromDB();
    }

    @Test(dataProvider = "promodata")
    public void testPromoCode(String code)

    {
        System.out.println("Testing promo code: " +code);
    }
}
