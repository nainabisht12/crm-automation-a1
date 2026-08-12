package HelperAttributes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Learn_ThreadPoolSize_Helper {
	
	@Test(invocationCount=5, threadPoolSize=3)
	public void login() throws InterruptedException {
		 WebDriver driver= new ChromeDriver();
			Thread.sleep(3000);
			driver.quit();	
		
	}
	

}
