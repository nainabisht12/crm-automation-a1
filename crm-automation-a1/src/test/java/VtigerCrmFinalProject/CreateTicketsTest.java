package VtigerCrmFinalProject;

import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.FileUtility;
import basicUtility.BaseClass;
import object_repository.LoginPage;
import object_repository.TroubleTicketsPage;
@Listeners(listeners_utility.List_Imp .class)
public class CreateTicketsTest extends BaseClass {

	@Test(retryAnalyzer = listeners_utility.Retry_Imp.class)
	public void CreateTicketsTest() throws IOException, InterruptedException {
		// Excel Row
		int row = 2;

		// Read Ticket Data from Excel (Sheet: "TroubleTickets")
		String title = FileUtility.getDataFromExcelFile("TroubleTickets", row, 0);
		String priority = FileUtility.getDataFromExcelFile("TroubleTickets", row, 1);
		String severity = FileUtility.getDataFromExcelFile("TroubleTickets", row, 2);
		String category = FileUtility.getDataFromExcelFile("TroubleTickets", row, 3);
		String status = FileUtility.getDataFromExcelFile("TroubleTickets", row, 4);
		String description = FileUtility.getDataFromExcelFile("TroubleTickets", row, 5);
		String contactName = FileUtility.getDataFromExcelFile("TroubleTickets", row, 6);
		String productName = FileUtility.getDataFromExcelFile("TroubleTickets", row, 7);
		


		// Capture Parent Window Handle
		String parentWindow = driver.getWindowHandle();

		// Trouble Tickets Operations using POM
		TroubleTicketsPage ticketsPage = new TroubleTicketsPage(driver);
		ticketsPage.clickTroubleTicketsTab();
		ticketsPage.clickCreateTicket();

		// Fill Ticket Information
		ticketsPage.enterTitle(title);
		ticketsPage.selectPriority(priority);
		ticketsPage.selectSeverity(severity);
		ticketsPage.selectCategory(category);
		ticketsPage.selectStatus(status);
		ticketsPage.enterDescription(description);

		// --- Handle Contact Popup Window ---
		ticketsPage.clickSelectContact();

		Set<String> allWindows1 = driver.getWindowHandles();
		for (String window : allWindows1) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}		ticketsPage.selectContactByName(contactName);



		// Switch back to Parent Window
		driver.switchTo().window(parentWindow);
		Thread.sleep(1500);

		// --- Handle Product Popup Window ---
		ticketsPage.clickSelectProduct();

		Set<String> allWindows2 = driver.getWindowHandles();
		for (String window : allWindows2) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

		ticketsPage.selectProductByName(productName);

		// Switch back to Parent Window
		driver.switchTo().window(parentWindow);
		Thread.sleep(1500);

		// Save Ticket
		ticketsPage.clickSave();

		Thread.sleep(3000);
		
	}
}