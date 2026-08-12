		package object_repository;
		
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.support.FindBy;
		import org.openqa.selenium.support.PageFactory;
		import org.openqa.selenium.support.ui.Select;
		
		public class LeadPage {
			WebDriver driver;
			
			public LeadPage(WebDriver driver)
			{
			  PageFactory.initElements(driver,this);
			  
			}
		
			@FindBy(xpath = "//img[@alt='Create Lead...']")
			private WebElement createLeadBtn;
			
			
		// Lead Information
		
			@FindBy(name = "salutationtype")
			private WebElement salutationDD;
		
			@FindBy(name = "firstname")
			private WebElement firstNameTF;
		
			@FindBy(name = "lastname")
			private WebElement lastNameTF;
		
			@FindBy(name = "company")
			private WebElement companyTF;
		
			@FindBy(id = "designation")
			private WebElement designationTF;
		
			@FindBy(name = "leadsource")
			private WebElement leadSourceDD;
		
			@FindBy(name = "industry")
			private WebElement industryDD;
		
			@FindBy(name = "annualrevenue")
			private WebElement annualRevenueTF;
		
			@FindBy(name = "noofemployees")
			private WebElement noOfEmployeesTF;
		
			@FindBy(name = "secondaryemail")
			private WebElement secondaryEmailTF;
		
			@FindBy(id = "phone")
			private WebElement phoneTF;
		
			@FindBy(id = "mobile")
			private WebElement mobileTF;
		
			@FindBy(id = "fax")
			private WebElement faxTF;
		
			@FindBy(id = "email")
			private WebElement emailTF;
		
			@FindBy(name = "website")
			private WebElement websiteTF;
		
			@FindBy(name = "leadstatus")
			private WebElement leadStatusDD;
		
			@FindBy(name = "rating")
			private WebElement ratingDD;
		
			// Address Information
		
			@FindBy(name = "lane")
			private WebElement streetTF;
		
			@FindBy(id = "pobox")
			private WebElement poBoxTF;
		
			@FindBy(id = "code")
			private WebElement postalCodeTF;
		
			@FindBy(id = "city")
			private WebElement cityTF;
		
			@FindBy(id = "country")
			private WebElement countryTF;
		
			@FindBy(id = "state")
			private WebElement stateTF;
		
			// Description
		
			@FindBy(name = "description")
			private WebElement descriptionTF;
		
			// Save Button
		
			@FindBy(xpath = "//input[@title='Save [Alt+S]']")
			private WebElement saveBtn;
			
			
			
			public void clickCreateLead() {
			    createLeadBtn.click();
			}
		
			// ================= Business Library =================
		
			public void createLead(String salutation, String firstName, String lastName,
					String company, String designation, String leadSource,
					String industry, String revenue, String employees,
					String secondaryEmail, String phone, String mobile,
					String fax, String email, String website,
					String leadStatus, String rating,
					String street, String poBox, String postalCode,
					String city, String country, String state,
					String description) {
		
				new Select(salutationDD).selectByVisibleText(salutation);
				firstNameTF.sendKeys(firstName);
				lastNameTF.sendKeys(lastName);
				companyTF.sendKeys(company);
				designationTF.sendKeys(designation);
		
				new Select(leadSourceDD).selectByVisibleText(leadSource);
				new Select(industryDD).selectByVisibleText(industry);
		
				annualRevenueTF.sendKeys(revenue);
				noOfEmployeesTF.sendKeys(employees);
				secondaryEmailTF.sendKeys(secondaryEmail);
		
				phoneTF.sendKeys(phone);
				mobileTF.sendKeys(mobile);
				faxTF.sendKeys(fax);
				emailTF.sendKeys(email);
				websiteTF.sendKeys(website);
		
				new Select(leadStatusDD).selectByVisibleText(leadStatus);
				new Select(ratingDD).selectByVisibleText(rating);
		
				streetTF.sendKeys(street);
				poBoxTF.sendKeys(poBox);
				postalCodeTF.sendKeys(postalCode);
				cityTF.sendKeys(city);
				countryTF.sendKeys(country);
				stateTF.sendKeys(state);
		
				descriptionTF.sendKeys(description);
		
				saveBtn.click();
			}
		}
			
			
		
		
