package Types_of_Execution_parameters;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class  ContactTest {
  WebDriver driver;
  @Parameters({"bro","un","pwd"})
  @Test
  
  public void commonData1(String browser, String username, String password) throws InterruptedException
  {
	  if(browser.equals("chrome")){
			driver= new ChromeDriver();
		}
		else if(browser.equals("edge")) {
			driver= new EdgeDriver();
		}
		else if(browser.equals("firefox")){
			driver= new FirefoxDriver();
		}
		else {
			driver= new ChromeDriver();
		}
		Thread.sleep(1000);
		driver.quit();
		
	}
}