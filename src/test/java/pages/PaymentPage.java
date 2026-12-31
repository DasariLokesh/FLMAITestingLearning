package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentPage {

    WebDriver driver;

    @FindBy(id="finish")
    WebElement finishBtn;

    @FindBy(id="cancel")
    WebElement cancelBtn;

    @FindBy(className="complete-header")
    WebElement confirmationMessage;

    public PaymentPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void payment(String action) {
        if(action.equalsIgnoreCase("cancel")) {
            cancelBtn.click();
        } else if(action.equalsIgnoreCase("finish")) {
            finishBtn.click();
        }
    }

    public void getConfirmationMessage() {
        String confirmDialogue =  confirmationMessage.getText();
        if(confirmDialogue.equalsIgnoreCase("Thank you for your order!")) {
            System.out.println("Payment Successful");
        } else {
            System.out.println("Payment Failed");
        }
    }
    
}
