package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCartPage {

    WebDriver driver;

    @FindBy(name="add-to-cart-sauce-labs-backpack")
    WebElement addToCartBtn;

    @FindBy(id="shopping_cart_container")
    WebElement cartBtn;

    public AddToCartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addToCart() {
        addToCartBtn.click();
    }
    
    public void clickCart() {
        cartBtn.click();
    }
}
