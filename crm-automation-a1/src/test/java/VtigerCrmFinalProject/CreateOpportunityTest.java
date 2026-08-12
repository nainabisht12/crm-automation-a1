package VtigerCrmFinalProject;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import GenericUtility.FileUtility;
import basicUtility.BaseClass;
import listeners_utility.Retry_Imp;
import object_repository.HomePage;
import object_repository.OpportunityPage;


@Listeners(listeners_utility.List_Imp.class)
public class CreateOpportunityTest extends BaseClass {

	@Test(retryAnalyzer = listeners_utility.Retry_Imp.class)
	public void createOpportunityTest() throws IOException, InterruptedException {

		ExtentTest test = report.createTest("Create Opportunity Test");

		test.log(Status.INFO, "========== Test Execution Started ==========");

		// Excel Row Number
		int row = 2;

		test.log(Status.INFO, "Reading Opportunity data from Excel");

		// Read Opportunity Data from Excel
		String optName = FileUtility.getDataFromExcelFile("Opportunity", row, 0);
		String orgName = FileUtility.getDataFromExcelFile("Opportunity", row, 1);
		String amount = FileUtility.getDataFromExcelFile("Opportunity", row, 2);
		String type = FileUtility.getDataFromExcelFile("Opportunity", row, 3);
		String expectedClose = FileUtility.getDataFromExcelFile("Opportunity", row, 4);
		String leadSource = FileUtility.getDataFromExcelFile("Opportunity", row, 5);
		String nextStep = FileUtility.getDataFromExcelFile("Opportunity", row, 6);
		String salesStage = FileUtility.getDataFromExcelFile("Opportunity", row, 7);
		String probability = FileUtility.getDataFromExcelFile("Opportunity", row, 8);
		String campaignSource = FileUtility.getDataFromExcelFile("Opportunity", row, 9);
		String description = FileUtility.getDataFromExcelFile("Opportunity", row, 10);

		test.log(Status.INFO, "Opportunity Name : " + optName);
		test.log(Status.INFO, "Organization Name : " + orgName);

		// Navigate to Opportunity Page
		HomePage hp = new HomePage(driver);

		test.log(Status.INFO, "Navigating to Opportunity Module");
		hp.getOpportunities().click();

		// Opportunity Page
		OpportunityPage op = new OpportunityPage(driver);

		test.log(Status.INFO, "Clicking Create Opportunity Button");
		op.clickCreateOpportunity();

		// Enter Opportunity Details
		test.log(Status.INFO, "Entering Opportunity Details");

		op.enterOpportunityDetails(
				optName,
				amount,
				expectedClose,
				nextStep,
				probability);;

		op.selectDropdowns(
				type,
				leadSource,
				salesStage);

		// Select Organization
		
		op.selectOrganization(orgName);

		// Enter Description
		
		op.enterDescription(description);

		// Save
		test.log(Status.INFO, "Saving Opportunity");
		op.clickSave();

		Thread.sleep(3000);

		// Verification
		test.log(Status.INFO, "Verifying Opportunity");

		String actualOptName = driver.findElement(By.id("dtlview_Opportunity Name")).getText();

		Assert.assertEquals(actualOptName, optName);

		test.log(Status.PASS, "Opportunity Created Successfully");
		test.log(Status.PASS, "Expected Opportunity : " + optName);
		test.log(Status.PASS, "Actual Opportunity   : " + actualOptName);

		test.log(Status.INFO, "========== Test Execution Completed ==========");
	}
}