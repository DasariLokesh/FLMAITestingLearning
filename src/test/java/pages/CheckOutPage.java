package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {

    WebDriver driver;

    @FindBy(id="checkout")
    WebElement checkoutBtn;

    @FindBy(id="remove-sauce-labs-backpack")
    WebElement removeBtn;

    @FindBy(id="continue-shopping")
    WebElement continueShoppingBtn;

    public CheckOutPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public void clickCheckout(String action) {
        if (action.equals("checkout")) {
            checkoutBtn.click();
        } else if (action.equals("continueShopping")) {
            continueShoppingBtn.click();
        } else if (action.equals("remove")) {
            removeBtn.click();
        }
    }
}
