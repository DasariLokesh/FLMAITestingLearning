package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutInfoPage {

    WebDriver driver;

    @FindBy(id="first-name")
    WebElement firstName;

    @FindBy(id="last-name")
    WebElement lastName;

    @FindBy(id="postal-code")
    WebElement postalCode;

    @FindBy(id="continue")
    WebElement continueBtn;

    @FindBy(id="cancel")
    WebElement cancelBtn;

    public CheckOutInfoPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void chekOutInfo(String first, String last, String postal, String action) {
        firstName.sendKeys(first);
        lastName.sendKeys(last);
        postalCode.sendKeys(postal);
        if(action.equalsIgnoreCase("cancel")) {
            cancelBtn.click();
        } else if(action.equalsIgnoreCase("continue")) {
            continueBtn.click();
        }
    }
}


