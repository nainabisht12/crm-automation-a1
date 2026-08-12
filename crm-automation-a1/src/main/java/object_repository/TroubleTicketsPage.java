package object_repository;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TroubleTicketsPage {
	WebDriver driver;

	public TroubleTicketsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Trouble Tickets")
	private WebElement troubleTicketsTab;

	@FindBy(xpath = "//img[@title='Create Ticket...']")
	private WebElement createTicketBtn;

	@FindBy(name = "ticket_title")
	private WebElement titleTF;

	@FindBy(name = "parent_name")
	private WebElement selectContactBtn;

	@FindBy(name = "product_name")
	private WebElement selectProductBtn;

	@FindBy(name = "ticketpriorities")
	private WebElement priorityDropdown;

	@FindBy(name = "ticketseverities")
	private WebElement severityDropdown;

	@FindBy(name = "ticketcategories")
	private WebElement categoryDropdown;

	@FindBy(name = "ticketstatus")
	private WebElement statusDropdown;

	@FindBy(name = "description")
	private WebElement descriptionTF;

	@FindBy(name = "button")
	private WebElement saveBtn;

	public void clickTroubleTicketsTab() {
		troubleTicketsTab.click();
	}

	public void clickCreateTicket() {
		createTicketBtn.click();
	}

	public void enterTitle(String title) {
		titleTF.sendKeys(title);
	}

	public void clickSelectContact() {
		selectContactBtn.click();
	}

	public void clickSelectProduct() {
		selectProductBtn.click();
	}

	public void selectPriority(String priority) {
		Select sel = new Select(priorityDropdown);
		sel.selectByVisibleText(priority);
	}

	public void selectSeverity(String severity) {
		Select sel = new Select(severityDropdown);
		sel.selectByVisibleText(severity);
	}

	public void selectCategory(String category) {
		Select sel = new Select(categoryDropdown);
		sel.selectByVisibleText(category);
	}

	public void selectStatus(String status) {
		Select sel = new Select(statusDropdown);
		sel.selectByVisibleText(status);
	}

	public void enterDescription(String description) {
		descriptionTF.sendKeys(description);
	}

	public void selectContactByName(String contactName) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement contactLink = wait.until(
	            ExpectedConditions.elementToBeClickable(By.linkText(contactName)));

	    contactLink.click();
	}

	public void selectProductByName(String productName) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement productLink = wait.until(
	            ExpectedConditions.elementToBeClickable(By.linkText(productName)));

	    productLink.click();
	}
		public void clickSave() {
			saveBtn.click();
		}
	}