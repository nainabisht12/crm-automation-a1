package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class DashboardPage {
	WebDriver driver;

	public DashboardPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "dashboard_combo")
	private WebElement dashboardDropdown;

	public WebElement getDashboardDropdown() {
		return dashboardDropdown;
	}

	public void selectDashboardOption(String optionText) {
		Select sel = new Select(dashboardDropdown);
		sel.selectByVisibleText(optionText);
	}
}