package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class QcPage {

	WebDriver driver;

	public QcPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}


	@FindBy(id = "qccombo")
	private WebElement qcDropDown;


	@FindBy(name = "vendorname")
	private WebElement vendorNameTF;


	@FindBy(name = "button")
	private WebElement saveButton;



	public void selectQCType(String value) {

		Select sel = new Select(qcDropDown);
		sel.selectByValue(value);

	}


	public void enterVendorName(String vendorName) {

		vendorNameTF.sendKeys(vendorName);

	}


	public void clickSave() {

		saveButton.click();

	}

}
