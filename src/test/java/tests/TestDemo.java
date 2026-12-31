package tests;

import org.testng.annotations.Test;

import pages.AddToCartPage;
import pages.CheckOutPage;
import pages.LoginPage;

public class TestDemo extends BaseTest {
    @Test(groups = {"smoke"})
	public void testLogin() throws InterruptedException {
		LoginPage loginPage = new LoginPage(driver);
		
		Thread.sleep(2000);
		loginPage.login("standard_user","secret_sauce");
	}

    @Test(dependsOnMethods = { "testLogin" })
    public void testAddToCart() throws InterruptedException {
        AddToCartPage addToCartPage = new AddToCartPage(driver);
        
        Thread.sleep(2000);
        addToCartPage.addToCart();
        Thread.sleep(2000);
        addToCartPage.clickCart();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = { "testAddToCart" })
    public void textCheckOut () throws InterruptedException {
        CheckOutPage checkoutpage = new CheckOutPage(driver);
        
        Thread.sleep(2000);
        System.out.println("Please select your Action for\n" +
         "click on checkout button to proceed with checkout \n" +
         "or Remove an item \n" +
         "or click on continue shopping button to continue shopping");
        Thread.sleep(2000);
        checkoutpage.clickCheckout("checkout");
        // checkoutpage.clickCheckout("continueShopping");
        // checkoutpage.clickCheckout("remove");
    }

    @Test(dependsOnMethods = { "textCheckOut" })
    public void checkOutInformation() throws InterruptedException {
        pages.CheckOutInfoPage checkoutinfopage = new pages.CheckOutInfoPage(driver);
        System.out.println("Please select your Action for\n" +
         "click on continue button to proceed with checkout Information \n" +
         "or click  on cancel button to cancel the checkout");
         Thread.sleep(2000);
        checkoutinfopage.chekOutInfo("Lokesh", "D", "528002", "continue");
        Thread.sleep(2000);
        // checkoutinfopage.chekOutInfo("Lokesh", "D", "528002", "cancel");
    }

    @Test(dependsOnMethods = { "checkOutInformation" })
    public void paymentInformation() throws InterruptedException {
        pages.PaymentPage paymentpage = new pages.PaymentPage(driver);
        System.out.println("Please select your Action for\n" +
         "click on finish button to proceed with Payment \n" +
         "or click on cancel button to cancel the Payment");
        paymentpage.payment("finish");
        Thread.sleep(2000);
        // paymentpage.payment("cancel");
        
        System.out.println("Verify the Confirmation Message after payment." );
        paymentpage.getConfirmationMessage();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = { "paymentInformation" })
    public void testLogout() throws InterruptedException {
        pages.ProductsPage productspage = new pages.ProductsPage(driver);
        Thread.sleep(2000);
        productspage.logout();
    }
    
}


//  @Test
// 	public void testLogin() throws InterruptedException {
// 		LoginPage loginPage = new LoginPage(driver);
//         AddToCartPage addToCartPage = new AddToCartPage(driver);
//         CheckOutPage checkoutpage = new CheckOutPage(driver);
//         CheckOutInfoPage checkoutinfopage = new pages.CheckOutInfoPage(driver);
//         PaymentPage paymentpage = new pages.PaymentPage(driver);
//         ProductsPage productspage = new pages.ProductsPage(driver);

// 		Thread.sleep(2000);
// 		loginPage.login("standard_user","secret_sauce");

//          Thread.sleep(2000);
//         addToCartPage.addToCart();
//         Thread.sleep(2000);
//         addToCartPage.clickCart();
//         Thread.sleep(2000);

//         Thread.sleep(2000);
//         System.out.println("Please select your Action for\n" +
//          "click on checkout button to proceed with checkout \n" +
//          "or Remove an item \n" +
//          "or click on continue shopping button to continue shopping");
//         Thread.sleep(2000);
//         checkoutpage.clickCheckout("checkout");
//         // checkoutpage.clickCheckout("continueShopping");
//         // checkoutpage.clickCheckout("remove");

//         System.out.println("Please select your Action for\n" +
//          "click on continue button to proceed with checkout Information \n" +
//          "or click  on cancel button to cancel the checkout");
//          Thread.sleep(2000);
//         checkoutinfopage.chekOutInfo("Lokesh", "D", "528002", "continue");
//         Thread.sleep(2000);
//         // checkoutinfopage.chekOutInfo("Lokesh", "D", "528002", "cancel");

//         System.out.println("Please select your Action for\n" +
//          "click on finish button to proceed with Payment \n" +
//          "or click on cancel button to cancel the Payment");
//         paymentpage.payment("finish");
//         Thread.sleep(2000);
//         // paymentpage.payment("cancel");
        
//         System.out.println("Verify the Confirmation Message after payment." );
//         paymentpage.getConfirmationMessage();
//         Thread.sleep(2000);

//         System.out.println("Logout from the application after payment." );
//         Thread.sleep(2000);
//         productspage.logout();
 
