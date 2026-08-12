package VtigerCrmFinalProject;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.FileUtility;
import basicUtility.BaseClass;
import listeners_utility.Retry_Imp;
import object_repository.EmailPage;
import object_repository.HomePage;
@Listeners(listeners_utility.List_Imp .class)
public class CreateEmailTest extends BaseClass {
	@Test(retryAnalyzer = listeners_utility.Retry_Imp.class)
	public void CreateEmailTest() throws IOException, InterruptedException {

		// Excel Row
		int row = 1;

		// Read Email Data from Excel (Sheet: "EmailData")
		String subjectText = FileUtility.getDataFromExcelFile("email", row, 0);
		String toEmail = FileUtility.getDataFromExcelFile("email", row, 1);
		String ccEmail = FileUtility.getDataFromExcelFile("email", row, 2);
		String bccEmail = FileUtility.getDataFromExcelFile("email", row, 3);
		String templateName = FileUtility.getDataFromExcelFile("email", row, 4);

		
		// Capture Parent Window Handle
		String parent = driver.getWindowHandle();

		// Click Email from Home Page
		HomePage hp = new HomePage(driver);
		hp.clickEmail();

		// Use the consolidated EmailPage for all email-related operations and windows
		EmailPage emailPage = new EmailPage(driver);
		emailPage.clickCompose();

		// Switch to Child (Compose window)
		for (String id : driver.getWindowHandles()) {
			if (!id.equals(parent)) {
				driver.switchTo().window(id);
				break;
			}
		}
		String child = driver.getWindowHandle();

		// Fill email fields using data fetched from Excel
		emailPage.enterTo(toEmail);
		emailPage.enterCc(ccEmail);
		emailPage.enterBcc(bccEmail);
		emailPage.enterSubject(subjectText);

		// Click Select Contact Button
		emailPage.clickSelectContact();

		// Switch to Sub Child (Contact popup)
		for (String id : driver.getWindowHandles()) {
			if (!id.equals(parent) && !id.equals(child)) {
				driver.switchTo().window(id);
				break;
			}
		}

		// Select Contact
		emailPage.selectMargaretMoore();

		// Back to Child (Compose window)
		driver.switchTo().window(child);

		// Click Select Email Template
		emailPage.clickSelectEmailTemplate();

		// Switch to Template Window 
		for (String id : driver.getWindowHandles()) {
			if (!id.equals(parent) && !id.equals(child)) {
				driver.switchTo().window(id);
				break;
			}
		}

		// Select Template 
		emailPage.selectTemplateByName(templateName);

		// Switch back to Child (Compose window)
		driver.switchTo().window(child);

		// Click Save Button
		emailPage.clickSave();

		Thread.sleep(3000);
		
	}
}