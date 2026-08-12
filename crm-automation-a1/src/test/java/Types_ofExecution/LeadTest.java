package Types_ofExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LeadTest {
	
	@Test(groups= "smoke")
	public void createLeadTest() throws InterruptedException
	{
		WebDriver driver= new ChromeDriver();
		Thread.sleep(2000);
		driver.quit();
	}
	
	@Test(groups= "regression")
	public void modifyLeadTest() throws InterruptedException
	{
		WebDriver driver= new ChromeDriver();
		Thread.sleep(2000);
		driver.quit();
	}
	
	@Test(groups= "regression")
	public void deleteLeadTest() throws InterruptedException
	{
		WebDriver driver= new ChromeDriver();
		Thread.sleep(2000);
		driver.quit();
	}

}
