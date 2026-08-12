package object_repository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EmailPage {
	
	WebDriver driver;

	public EmailPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Email")
	private WebElement emailTab;

	@FindBy(linkText = "Compose")
	private WebElement composeBtn;

	@FindBy(xpath = "//img[@title='Select']")
	private WebElement selectContactBtn;

	@FindBy(linkText = "Margaret Moore")
	private WebElement margaretMooreLink;

	@FindBy(name = "subject")
	private WebElement subjectTF;

	@FindBy(xpath = "//input[@title='Select Email Template']")
	private WebElement selectEmailTemplateBtn;

	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	@FindBy(name = "button")
	private WebElement toField;

	@FindBy(name = "ccmail")
	private WebElement ccField;

	@FindBy(name = "bccmail")
	private WebElement bccField;

	public void clickEmailTab() {
		emailTab.click();
	}

	public void clickCompose() {
		composeBtn.click();
	}

	public void clickSelectContact() {
		selectContactBtn.click();
	}

	public void selectMargaretMoore() {
		margaretMooreLink.click();
	}

	public void enterTo(String toEmail) {
		toField.sendKeys(toEmail);
	}

	public void enterCc(String ccEmail) {
		ccField.sendKeys(ccEmail);
	}

	public void enterBcc(String bccEmail) {
		bccField.sendKeys(bccEmail);
	}

	public void enterSubject(String subject) {
		subjectTF.sendKeys(subject);
	}

	public void clickSelectEmailTemplate() {
		selectEmailTemplateBtn.click();
	}

	public void selectTemplateByName(String templateName) {
		WebElement templateLink = driver.findElement(By.linkText(templateName));
		templateLink.click();
	}

	public void clickSave() {
		saveBtn.click();
	}
}