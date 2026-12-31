package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseTest {
	
	WebDriver driver;
	
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void setUp(String browser) {
	    if(browser.equalsIgnoreCase("chrome")) {
 	
	    	ChromeOptions options = new ChromeOptions();
	    	options.addArguments("--incognito");
	    	driver = new ChromeDriver(options);
			driver.manage().window().maximize();
	    	
	    }
	    else if(browser.equalsIgnoreCase("firefox")) driver = new FirefoxDriver();
	    else if(browser.equalsIgnoreCase("ie")) driver = new EdgeDriver();
	    
	    driver.get("https://www.saucedemo.com/");
	}
	
	@AfterClass(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
	
}
