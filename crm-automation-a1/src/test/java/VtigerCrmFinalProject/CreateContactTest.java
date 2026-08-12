package VtigerCrmFinalProject;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.FileUtility;
import basicUtility.BaseClass;
import listeners_utility.Retry_Imp;
import object_repository.ContactPage;
import object_repository.HomePage;

@Listeners(listeners_utility.List_Imp .class)
public class CreateContactTest extends BaseClass {
	
	@Test(retryAnalyzer = listeners_utility.Retry_Imp.class)
   public void CreateContactTest() throws IOException {
        int row = 1;

        // Read Excel Data
        String firstName         = FileUtility.getDataFromExcelFile("contacts", row, 0);
        String lastName          = FileUtility.getDataFromExcelFile("contacts", row, 1);
        String organizationName  = FileUtility.getDataFromExcelFile("contacts", row, 2);
        String leadSource        = FileUtility.getDataFromExcelFile("contacts", row, 3);
        String title             = FileUtility.getDataFromExcelFile("contacts", row, 4);
        String department        = FileUtility.getDataFromExcelFile("contacts", row, 5);
        String email             = FileUtility.getDataFromExcelFile("contacts", row, 6);
        String assistant         = FileUtility.getDataFromExcelFile("contacts", row, 7);
        String assistantPhone    = FileUtility.getDataFromExcelFile("contacts", row, 8);
        String officePhone       = FileUtility.getDataFromExcelFile("contacts", row, 9);
        String mobile            = FileUtility.getDataFromExcelFile("contacts", row, 10);
        String homePhone         = FileUtility.getDataFromExcelFile("contacts", row, 11);
        String otherPhone        = FileUtility.getDataFromExcelFile("contacts", row, 12);
        String fax               = FileUtility.getDataFromExcelFile("contacts", row, 13);
        String birthDate         = FileUtility.getDataFromExcelFile("contacts", row, 14);
        String supportStartDate  = FileUtility.getDataFromExcelFile("contacts", row, 17);
        String supportEndDate    = FileUtility.getDataFromExcelFile("contacts", row, 18);
        String emailOptOut       = FileUtility.getDataFromExcelFile("contacts", row, 19);
        String reference         = FileUtility.getDataFromExcelFile("contacts", row, 20);
        String notifyOwner       = FileUtility.getDataFromExcelFile("contacts", row, 21);

        String mailingStreet     = FileUtility.getDataFromExcelFile("contacts", row, 24);
        String mailingPOBox      = FileUtility.getDataFromExcelFile("contacts", row, 25);
        String mailingCity       = FileUtility.getDataFromExcelFile("contacts", row, 26);
        String mailingState      = FileUtility.getDataFromExcelFile("contacts", row, 27);
        String mailingPostalCode = FileUtility.getDataFromExcelFile("contacts", row, 28);
        String mailingCountry    = FileUtility.getDataFromExcelFile("contacts", row, 29);

        String otherStreet       = FileUtility.getDataFromExcelFile("contacts", row, 30);
        String otherPOBox        = FileUtility.getDataFromExcelFile("contacts", row, 31);
        String otherCity         = FileUtility.getDataFromExcelFile("contacts", row, 32);
        String otherState        = FileUtility.getDataFromExcelFile("contacts", row, 33);
        String otherPostalCode   = FileUtility.getDataFromExcelFile("contacts", row, 34);
        String otherCountry      = FileUtility.getDataFromExcelFile("contacts", row, 35);

       
        // Home Page
        HomePage hp = new HomePage(driver);
        hp.getContacts().click();        // or hp.clickContacts()

       

        // Create Contact Page
	        ContactPage cp = new ContactPage(driver);
	        cp.clickCreateContact();
	        
        // Basic Details
        cp.enterBasicDetails(
                firstName,
                lastName,
                title,
                department,
                email,
                assistant,
                assistantPhone);

        // Phone Details
        cp.enterPhoneDetails(
                officePhone,
                mobile,
                homePhone,
                otherPhone,
                fax);

        // Lead Source
        cp.selectLeadSource(leadSource);

        // Dates
        cp.enterDates(
                birthDate,
                supportStartDate,
                supportEndDate);

        // Check Boxes
        if(emailOptOut.equalsIgnoreCase("1") || emailOptOut.equalsIgnoreCase("true"))
        {
            cp.selectEmailOptOut();
        }

        if(reference.equalsIgnoreCase("1") || reference.equalsIgnoreCase("true"))
        {
            cp.selectReference();
        }

        if(notifyOwner.equalsIgnoreCase("1") || notifyOwner.equalsIgnoreCase("true"))
        {
            cp.selectNotifyOwner();
        }

        // Mailing Address
        cp.enterMailingAddress(
                mailingStreet,
                mailingPOBox,
                mailingCity,
                mailingState,
                mailingPostalCode,
                mailingCountry);

        // Other Address
        cp.enterOtherAddress(
                otherStreet,
                otherPOBox,
                otherCity,
                otherState,
                otherPostalCode,
                otherCountry);

        // Save
        cp.clickSave();

       
        
    }}