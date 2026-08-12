package VtigerCrmFinalProject;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import GenericUtility.FileUtility;
import GenericUtility.WebDriverUtility;
import basicUtility.BaseClass;
import object_repository.LoginPage;
import object_repository.QcPage;

@Listeners(listeners_utility.List_Imp .class)
public class CreateQCTest extends BaseClass{

	@Test(retryAnalyzer = listeners_utility.Retry_Imp.class)
	public void createQCTest() throws IOException, InterruptedException {

		// Read Excel Data

		int row = 1;

		String vendorName = 
		FileUtility.getDataFromExcelFile("QC", row, 0);
		
        // Quality Control Page
        QcPage qc = new QcPage(driver);

         // Select QC Type
         qc.selectQCType("Vendors");

		// Enter Vendor Name from Excel
		qc.enterVendorName(vendorName);

		
		qc.clickSave();
		Thread.sleep(3000);


	}

}