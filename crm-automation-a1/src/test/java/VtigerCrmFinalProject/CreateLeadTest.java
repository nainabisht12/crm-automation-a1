package VtigerCrmFinalProject;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.FileUtility;
import basicUtility.BaseClass;
import listeners_utility.Retry_Imp;
import object_repository.HomePage;
import object_repository.LeadPage;
@Listeners(listeners_utility.List_Imp .class)
public class CreateLeadTest extends BaseClass {

	@Test(retryAnalyzer = listeners_utility.Retry_Imp.class)
	public void CreateLeadTest()throws IOException {
      // Excel Row
		int row = 1;

		FileUtility fUtil = new FileUtility();
		// Read Lead Data
		String salutation = FileUtility.getDataFromExcelFile("leads", row, 0);
		String firstName = FileUtility.getDataFromExcelFile("leads", row, 1);
		String lastName = FileUtility.getDataFromExcelFile("leads", row, 2);
		String company = FileUtility.getDataFromExcelFile("leads", row, 3);
		String designation = FileUtility.getDataFromExcelFile("leads", row, 4);
		String leadSource = FileUtility.getDataFromExcelFile("leads", row, 5);
		String industry = FileUtility.getDataFromExcelFile("leads", row, 6);
		String annualRevenue = FileUtility.getDataFromExcelFile("leads", row, 7);
		String noOfEmployees = FileUtility.getDataFromExcelFile("leads", row, 8);
		String secondaryEmail = FileUtility.getDataFromExcelFile("leads", row, 9);
		String phone = FileUtility.getDataFromExcelFile("leads", row, 10);
		String mobile = FileUtility.getDataFromExcelFile("leads", row, 11);
		String fax = FileUtility.getDataFromExcelFile("leads", row, 12);
		String email = FileUtility.getDataFromExcelFile("leads", row, 13);
		String website = FileUtility.getDataFromExcelFile("leads", row, 14);
		String leadStatus = FileUtility.getDataFromExcelFile("leads", row, 15);
		String rating = FileUtility.getDataFromExcelFile("leads", row, 16);
		String street = FileUtility.getDataFromExcelFile("leads", row, 17);
		String poBox = FileUtility.getDataFromExcelFile("leads", row, 18);
		String postalCode = FileUtility.getDataFromExcelFile("leads", row, 19);
		String city = FileUtility.getDataFromExcelFile("leads", row, 20);
		String country = FileUtility.getDataFromExcelFile("leads", row, 21);
		String state = FileUtility.getDataFromExcelFile("leads", row, 22);
		String description = FileUtility.getDataFromExcelFile("leads", row, 23);

		 
		// Click Leads from Home Page
		HomePage hp = new HomePage(driver);
		hp.getLeads();

		// Create Lead
		LeadPage lead = new LeadPage(driver);
		lead.clickCreateLead();

		lead.createLead(
				salutation,
				firstName,
				lastName,
				company,
				designation,
				leadSource,
				industry,
				annualRevenue,
				noOfEmployees,
				secondaryEmail,
				phone,
				mobile,
				fax,
				email,
				website,
				leadStatus,
				rating,
				street,
				poBox,
				postalCode,
				city,
				country,
				state,
				description);

	
	}
}