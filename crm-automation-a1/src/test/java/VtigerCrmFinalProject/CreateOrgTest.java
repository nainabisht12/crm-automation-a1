package VtigerCrmFinalProject;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.FileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.WebDriverUtility;
import object_repository.HomePage;
import object_repository.LoginPage;
import object_repository.OrganizationPage;

@Listeners(listeners_utility.List_Imp .class)
public class CreateOrgTest {
	

	
	public void CreateOrgTest()throws IOException, InterruptedException {
		
		JavaUtility jutil= new JavaUtility();

		// Properties File Setup
		String browser = FileUtility.getDataFromPropertiesFile("bro");
		String url = FileUtility.getDataFromPropertiesFile("url");
		String username = FileUtility.getDataFromPropertiesFile("un");
		String password = FileUtility.getDataFromPropertiesFile("pwd");

		// Excel Row Number 
		int row = 1;

		// Read Organization Data from Excel 
				String orgName = FileUtility.getDataFromExcelFile("org", row, 0)+jutil.generateRandomNumber();
				String website = FileUtility.getDataFromExcelFile("org", row, 1);
				String empNo = FileUtility.getDataFromExcelFile("org", row, 2);      
				String phone = FileUtility.getDataFromExcelFile("org", row, 6);      
				String fax = FileUtility.getDataFromExcelFile("org", row, 7);        
				String otherPhone = FileUtility.getDataFromExcelFile("org", row, 8); 
				String email = FileUtility.getDataFromExcelFile("org", row, 9);      
				String ownership = FileUtility.getDataFromExcelFile("org", row, 10);  
				String annualRevenue = FileUtility.getDataFromExcelFile("org", row, 13);

				// Billing Address Fields 
				String billingAddress = FileUtility.getDataFromExcelFile("org", row, 14); 
				String billingPOBox = FileUtility.getDataFromExcelFile("org", row, 15);  
				String billingCity = FileUtility.getDataFromExcelFile("org", row, 16);   
				String billingState = FileUtility.getDataFromExcelFile("org", row, 17);  
				String billingPostal = FileUtility.getDataFromExcelFile("org", row, 18); 
				String billingCountry = FileUtility.getDataFromExcelFile("org", row, 19);

				// Description Field
				String description = FileUtility.getDataFromExcelFile("org", row, 20);
				
				
				//Launch Browser
		WebDriver driver = null;

		if (browser.equalsIgnoreCase("chrome"))
			driver = new ChromeDriver();
		else if (browser.equalsIgnoreCase("edge"))
			driver = new EdgeDriver();
		else if (browser.equalsIgnoreCase("firefox"))
			driver = new FirefoxDriver();
		else
			driver = new ChromeDriver();
		
		
		driver.manage().window().maximize();
		WebDriverUtility wdUtil = new WebDriverUtility(driver);
		wdUtil.implicitWait(15);
		
	// Open App
		driver.get(url);

		// Login Vtiger
//		driver.findElement(By.name("user_name")).sendKeys(username);
//		driver.findElement(By.name("user_password")).sendKeys(password);
//		driver.findElement(By.id("submitButton")).click();
		
		
		 LoginPage lp = new LoginPage(driver);
		 lp.getUserName().sendKeys(username);
		 lp.getPassword().sendKeys(password);
		 lp.getLoginButton().click();

		// Navigate to Create Organization Page
		//driver.findElement(By.linkText("Organizations")).click();
		 
		// Home Page
		 HomePage hp = new HomePage(driver);
		 hp.getOrg().click();

		 // Organization Page
		 OrganizationPage op = new OrganizationPage(driver);

		 // Click Create Organization
		 op.getCreateOrgBtn().click();

		 // Fill Organization Details
		 op.getOrgName().sendKeys(orgName);
		 op.getWebsite().sendKeys(website);
		 op.getEmployees().sendKeys(empNo);
		 op.getPhone().sendKeys(phone);
		 op.getFax().sendKeys(fax);
		 op.getOtherPhone().sendKeys(otherPhone);
		 op.getEmail().sendKeys(email);
		 op.getOwnership().sendKeys(ownership);
		 op.getAnnualRevenue().sendKeys(annualRevenue);

		 // Fill Billing Address
		 op.getBillStreet().sendKeys(billingAddress);
		 op.getBillPobox().sendKeys(billingPOBox);
		 op.getBillCity().sendKeys(billingCity);
		 op.getBillState().sendKeys(billingState);
		 op.getBillCode().sendKeys(billingPostal);
		 op.getBillCountry().sendKeys(billingCountry);

		 // Fill Description
		 op.getDescription().sendKeys(description);

		 // Save Organization
		 op.getSaveButton().click();
		Thread.sleep(3000);
		

//		logout
//		WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));

		wdUtil.hover(hp.getProfile());
		Thread.sleep(1000);
		hp.getSignOut().click();


		//driver.quit();
	}
}


