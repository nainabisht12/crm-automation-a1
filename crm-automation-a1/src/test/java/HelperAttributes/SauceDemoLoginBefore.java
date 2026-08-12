package HelperAttributes;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import object_repository_sauce.LoginPage;

public class SauceDemoLoginBefore {
	
	@Test
	public void login() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    
	    // 2. Open the SauceDemo website URL
	    driver.get("https://www.saucedemo.com/");
	    
	    
	    LoginPage lp = new LoginPage(driver);
	    
	    // 4. Access elements using reference methods from LoginPage
	    WebElement username = lp.getUserName();
	    WebElement password = lp.getPassword();
	    WebElement loginButton = lp.getLoginButton();
	    
	    // 5. Hardcoded test data 
	    String un = "standard_user";
	    String pwd = "secret_sauce";
	    
	    
	    username.sendKeys(un);
	    password.sendKeys(pwd);
	    loginButton.click();
	    
	    Thread.sleep(1000);
	    
	    
	    driver.quit();
	}
}