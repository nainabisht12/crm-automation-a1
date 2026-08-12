package object_repository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class OpportunityPage {

	 WebDriver driver;

	    public OpportunityPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    
	    
	    
	    @FindBy(css="img[title='Create Opportunity...']")
	    private WebElement createOpportunityBtn;

	    @FindBy(name="potentialname")
	    private WebElement opportunityNameTF;

	    @FindBy(name="amount")
	    private WebElement amountTF;

	    @FindBy(name="closingdate")
	    private WebElement closingDateTF;

	    @FindBy(id="nextstep")
	    private WebElement nextStepTF;

	    @FindBy(id="probability")
	    private WebElement probabilityTF;

	    @FindBy(name="opportunity_type")
	    private WebElement typeDD;

	    @FindBy(name="leadsource")
	    private WebElement leadSourceDD;

	    @FindBy(name="sales_stage")
	    private WebElement salesStageDD;

	    @FindBy(xpath="//input[@name='related_to_display']/following-sibling::img[@alt='Select']")
	    private WebElement organizationLookupBtn;

	    @FindBy(id="search_txt")
	    private WebElement searchTF;

	    @FindBy(name="search")
	    private WebElement searchBtn;

	    @FindBy(name="description")
	    private WebElement descriptionTF;

	    @FindBy(className="save")
	    private WebElement saveBtn;

	    // Business Methods
	    
	    public void clickCreateOpportunity() {
	        createOpportunityBtn.click();
	    }

	    public void enterOpportunityDetails(String name,
	                                        String amount,
	                                        String closeDate,
	                                        String nextStep,
	                                        String probability) {

	        opportunityNameTF.sendKeys(name);
	        amountTF.sendKeys(amount);
	        closingDateTF.sendKeys(closeDate);
	        nextStepTF.sendKeys(nextStep);
	        probabilityTF.sendKeys(probability);
	    }

	    public void selectDropdowns(String type,
	                                String leadSource,
	                                String salesStage) {

	        new Select(typeDD).selectByValue(type);
	        new Select(leadSourceDD).selectByValue(leadSource);
	        new Select(salesStageDD).selectByValue(salesStage);
	    }

	    public void selectOrganization(String orgName) {

	        organizationLookupBtn.click();

	        String parent = driver.getWindowHandle();

	        for(String id : driver.getWindowHandles()) {

	            if(!id.equals(parent)) {
	                driver.switchTo().window(id);
	                break;
	            }
	        }

	        searchTF.sendKeys(orgName);
	        searchBtn.click();

	        driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();

	        driver.switchTo().window(parent);
	    }

	    public void enterDescription(String description) {
	        descriptionTF.sendKeys(description);
	    }

	    public void clickSave() {
	        saveBtn.click();
	    }
	}

