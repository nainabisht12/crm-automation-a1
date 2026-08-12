package VtigerCrmFinalProject;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.FileUtility;
import basicUtility.BaseClass;
import listeners_utility.Retry_Imp;
import object_repository.CalendarPage;
import object_repository.HomePage;
@Listeners(listeners_utility.List_Imp .class)
public class CreateCalendarTest extends BaseClass {

	@Test(retryAnalyzer = listeners_utility.Retry_Imp.class)
	public void createCalendarEventTest() throws IOException, InterruptedException {


		// Excel Row Index for Calendar Event Data
		int row = 1;

		// Read Calendar Event Data from Excel Sheet ("CalendarEvents")
		String eventName   = FileUtility.getDataFromExcelFile("CalendarEvents", row, 0);
		String description = FileUtility.getDataFromExcelFile("CalendarEvents", row, 1);
		String location    = FileUtility.getDataFromExcelFile("CalendarEvents", row, 2);
		String startDate   = FileUtility.getDataFromExcelFile("CalendarEvents", row, 3);
		String dueDate     = FileUtility.getDataFromExcelFile("CalendarEvents", row, 4);


		// Home Page - Navigate to Calendar
		HomePage hp = new HomePage(driver);
		hp.getCalendar().click(); // Ensure your HomePage repository has getCalendar() or clickCalendar()

		// Calendar Page - Hover and Click Call
		CalendarPage cp = new CalendarPage(driver);
		cp.hoverAndClickCall();

		// Fill Event Details from Excel Data
		cp.createCalendarEvent(
				eventName,
				description,
				location,
				startDate,
				dueDate
		);


	}
}