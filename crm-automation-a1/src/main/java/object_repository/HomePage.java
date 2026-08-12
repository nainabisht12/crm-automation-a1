package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Home Page Links

    @FindBy(linkText = "Organizations")
    private WebElement org;

    @FindBy(linkText = "Contacts")
    private WebElement contacts;

    @FindBy(linkText = "Leads")
    private WebElement leads;

    @FindBy(linkText = "Opportunities")
    private WebElement opportunities;
    
    @FindBy(linkText = "Email")
	private WebElement emailLink;

    @FindBy(linkText = "Products")
    private WebElement products;

    @FindBy(linkText = "Dashboard")
    private WebElement dashboards;
  
    @FindBy(linkText = "Calendar")
    private WebElement calendars;

   

    // Profile

    @FindBy(css = "img[src='themes/softed/images/user.PNG']")
    private WebElement profile;

    @FindBy(linkText = "Sign Out")
    private WebElement signOut;

    // ==================== Getters ====================

    public WebElement getOrg() {
        return org;
    }

    public WebElement getContacts() {
        return contacts;
    }

    public WebElement getLeads() {
        return leads;
    }

    public WebElement getOpportunities() {
        return opportunities;
    }
    
    public void clickEmail() {
		emailLink.click();
    }
    
    public WebElement getCalendar() {
        return  calendars;
    }

    public WebElement getProducts() {
        return products;
    }

    public WebElement getDashboard() {
        return dashboards;
    }

 
    public WebElement getProfile() {
        return profile;
    }

    public WebElement getSignOut() {
        return signOut;
    }
}