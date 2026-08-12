package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ContactPage {

    public ContactPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(css="img[title='Create Contact...']")
    private WebElement createContactBtn;

    // Basic Details
    @FindBy(name = "firstname")
    private WebElement firstNameTF;

    @FindBy(name = "lastname")
    private WebElement lastNameTF;

    @FindBy(id = "title")
    private WebElement titleTF;

    @FindBy(id = "department")
    private WebElement departmentTF;

    @FindBy(id = "email")
    private WebElement emailTF;

    @FindBy(id = "assistant")
    private WebElement assistantTF;

    @FindBy(id = "assistantphone")
    private WebElement assistantPhoneTF;

    // Phone Details
    @FindBy(id = "phone")
    private WebElement officePhoneTF;

    @FindBy(id = "mobile")
    private WebElement mobileTF;

    @FindBy(id = "homephone")
    private WebElement homePhoneTF;

    @FindBy(id = "otherphone")
    private WebElement otherPhoneTF;

    @FindBy(id = "fax")
    private WebElement faxTF;

    // Lead Source
    @FindBy(name = "leadsource")
    private WebElement leadSourceDD;

    // Dates
    @FindBy(name = "birthday")
    private WebElement birthDateTF;

    @FindBy(name = "support_start_date")
    private WebElement supportStartDateTF;

    @FindBy(name = "support_end_date")
    private WebElement supportEndDateTF;

    // Checkboxes
    @FindBy(name = "emailoptout")
    private WebElement emailOptOutCB;

    @FindBy(name = "reference")
    private WebElement referenceCB;

    @FindBy(name = "notify_owner")
    private WebElement notifyOwnerCB;

    // Mailing Address
    @FindBy(name = "mailingstreet")
    private WebElement mailingStreetTF;

    @FindBy(name = "mailingpobox")
    private WebElement mailingPOBoxTF;

    @FindBy(name = "mailingcity")
    private WebElement mailingCityTF;

    @FindBy(name = "mailingstate")
    private WebElement mailingStateTF;

    @FindBy(name = "mailingzip")
    private WebElement mailingZipTF;

    @FindBy(name = "mailingcountry")
    private WebElement mailingCountryTF;

    // Other Address
    @FindBy(name = "otherstreet")
    private WebElement otherStreetTF;

    @FindBy(name = "otherpobox")
    private WebElement otherPOBoxTF;

    @FindBy(name = "othercity")
    private WebElement otherCityTF;

    @FindBy(name = "otherstate")
    private WebElement otherStateTF;

    @FindBy(name = "otherzip")
    private WebElement otherZipTF;

    @FindBy(name = "othercountry")
    private WebElement otherCountryTF;

    // Save Button
    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
    private WebElement saveBtn;
    
    
    public void clickCreateContact() {
        createContactBtn.click();
    }

    // ================= Business Methods =================

    public void enterBasicDetails(String firstName, String lastName,
            String title, String department,
            String email, String assistant,
            String assistantPhone) {

        firstNameTF.sendKeys(firstName);
        lastNameTF.sendKeys(lastName);
        titleTF.sendKeys(title);
        departmentTF.sendKeys(department);
        emailTF.sendKeys(email);
        assistantTF.sendKeys(assistant);
        assistantPhoneTF.sendKeys(assistantPhone);
    }

    public void enterPhoneDetails(String officePhone,
            String mobile,
            String homePhone,
            String otherPhone,
            String fax) {

        officePhoneTF.sendKeys(officePhone);
        mobileTF.sendKeys(mobile);
        homePhoneTF.sendKeys(homePhone);
        otherPhoneTF.sendKeys(otherPhone);
        faxTF.sendKeys(fax);
    }

    public void selectLeadSource(String value) {

        Select sel = new Select(leadSourceDD);
        sel.selectByValue(value);
    }

    public void enterDates(String birthDate,
            String supportStartDate,
            String supportEndDate) {

        birthDateTF.sendKeys(birthDate);
        supportStartDateTF.sendKeys(supportStartDate);
        supportEndDateTF.sendKeys(supportEndDate);
    }

    public void selectEmailOptOut() {
        emailOptOutCB.click();
    }

    public void selectReference() {
        referenceCB.click();
    }

    public void selectNotifyOwner() {
        notifyOwnerCB.click();
    }

    public void enterMailingAddress(String street,
            String poBox,
            String city,
            String state,
            String zip,
            String country) {

        mailingStreetTF.sendKeys(street);
        mailingPOBoxTF.sendKeys(poBox);
        mailingCityTF.sendKeys(city);
        mailingStateTF.sendKeys(state);
        mailingZipTF.sendKeys(zip);
        mailingCountryTF.sendKeys(country);
    }

    public void enterOtherAddress(String street,
            String poBox,
            String city,
            String state,
            String zip,
            String country) {

        otherStreetTF.sendKeys(street);
        otherPOBoxTF.sendKeys(poBox);
        otherCityTF.sendKeys(city);
        otherStateTF.sendKeys(state);
        otherZipTF.sendKeys(zip);
        otherCountryTF.sendKeys(country);
    }

    public void clickSave() {
        saveBtn.click();
    }

}