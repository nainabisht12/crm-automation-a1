package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage  {

	// Driver reference variable
	 WebDriver driver;
	
	// Constructor to initialize all web elements using PageFactory
    public OrganizationPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

   
    
    @FindBy(css = "img[title='Create Organization...']")
	private WebElement createOrgBtn;
	
    // Organization Details

    @FindBy(name = "accountname")
    private WebElement orgName;

    @FindBy(name = "website")
    private WebElement website;

    @FindBy(id = "employees")
    private WebElement employees;

    @FindBy(id = "phone")
    private WebElement phone;

    @FindBy(id = "fax")
    private WebElement fax;

    @FindBy(id = "otherphone")
    private WebElement otherPhone;

    @FindBy(id = "email1")
    private WebElement email;

    @FindBy(name = "ownership")
    private WebElement ownership;

    @FindBy(name = "annual_revenue")
    private WebElement annualRevenue;

    // Billing Address

    @FindBy(name = "bill_street")
    private WebElement billStreet;

    @FindBy(name = "bill_pobox")
    private WebElement billPobox;

    @FindBy(name = "bill_city")
    private WebElement billCity;

    @FindBy(name = "bill_state")
    private WebElement billState;

    @FindBy(name = "bill_code")
    private WebElement billCode;

    @FindBy(name = "bill_country")
    private WebElement billCountry;

    // Description

    @FindBy(name = "description")
    private WebElement description;

    // Save Button

    @FindBy(className = "save")
    private WebElement saveButton;

    // Getters
    
    public WebElement getCreateOrgBtn() {
	    return createOrgBtn;
	}

    public WebElement getOrgName() {
        return orgName;
    }

    public WebElement getWebsite() {
        return website;
    }

    public WebElement getEmployees() {
        return employees;
    }

    public WebElement getPhone() {
        return phone;
    }

    public WebElement getFax() {
        return fax;
    }

    public WebElement getOtherPhone() {
        return otherPhone;
    }

    public WebElement getEmail() {
        return email;
    }

    public WebElement getOwnership() {
        return ownership;
    }

    public WebElement getAnnualRevenue() {
        return annualRevenue;
    }

    public WebElement getBillStreet() {
        return billStreet;
    }

    public WebElement getBillPobox() {
        return billPobox;
    }

    public WebElement getBillCity() {
        return billCity;
    }

    public WebElement getBillState() {
        return billState;
    }

    public WebElement getBillCode() {
        return billCode;
    }

    public WebElement getBillCountry() {
        return billCountry;
    }

    public WebElement getDescription() {
        return description;
    }

    public WebElement getSaveButton() {
        return saveButton;
    }
}