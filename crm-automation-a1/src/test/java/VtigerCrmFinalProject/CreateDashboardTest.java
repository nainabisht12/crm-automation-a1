package VtigerCrmFinalProject;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.FileUtility;
import basicUtility.BaseClass;
import listeners_utility.Retry_Imp;
import object_repository.DashboardPage;
import object_repository.HomePage;
@Listeners(listeners_utility.List_Imp .class)
public class CreateDashboardTest extends BaseClass {

	@Test(retryAnalyzer = listeners_utility.Retry_Imp.class)
	
	public void CreateDashboardTest()  throws IOException, InterruptedException {
		// Excel Row for Dashboard option
		int row = 1;

		// Read Dashboard Dropdown Value from Excel Sheet ("Dashboard")
		String dashboardOption = FileUtility.getDataFromExcelFile("Dashboard", row, 0);


		// Click Dashboard from Home Page
		HomePage hp = new HomePage(driver);
		hp.getDashboard().click(); // Ensure your HomePage repository has getDashboard() method

		// Select Dashboard Option using POM & Excel Data
		DashboardPage dashboard = new DashboardPage(driver);
		dashboard.selectDashboardOption(dashboardOption);

		Thread.sleep(5000);
		
	}
}