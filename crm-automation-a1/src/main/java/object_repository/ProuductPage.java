package object_repository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ProuductPage {

	WebDriver driver;

	public ProuductPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	// Create Product Button
	@FindBy(xpath = "//img[@alt='Create Product...']")
	private WebElement createProductBtn;

	// Product Information
	@FindBy(name = "productname")
	private WebElement productNameTF;

	@FindBy(id = "productcode")
	private WebElement partNumberTF;

	@FindBy(id = "jscal_field_sales_start_date")
	private WebElement salesStartDateTF;

	@FindBy(id = "jscal_field_start_date")
	private WebElement supportStartDateTF;

	@FindBy(id = "jscal_field_sales_end_date")
	private WebElement salesEndDateTF;

	@FindBy(id = "jscal_field_expiry_date")
	private WebElement supportExpiryTF;

	@FindBy(name = "website")
	private WebElement websiteTF;

	@FindBy(id = "vendor_part_no")
	private WebElement vendorPartNoTF;

	@FindBy(id = "mfr_part_no")
	private WebElement mfrPartNoTF;

	@FindBy(id = "productsheet")
	private WebElement productSheetTF;

	@FindBy(id = "serial_no")
	private WebElement serialNoTF;

	@FindBy(name = "discontinued")
	private WebElement productActiveCB;

	@FindBy(name = "manufacturer")
	private WebElement manufacturerDD;

	@FindBy(name = "productcategory")
	private WebElement productCategoryDD;

	@FindBy(name = "glacct")
	private WebElement glAccountDD;

	// Vendor Popup
	@FindBy(xpath = "//input[@name='vendor_name']/following-sibling::img[@alt='Select']")
	private WebElement vendorLookupBtn;

	// Pricing
	@FindBy(id = "unit_price")
	private WebElement unitPriceTF;

	@FindBy(id = "commissionrate")
	private WebElement commissionRateTF;

	// Taxes
	@FindBy(id = "tax1_check")
	private WebElement vatCB;

	@FindBy(id = "tax2_check")
	private WebElement salesTaxCB;

	@FindBy(id = "tax3_check")
	private WebElement serviceTaxCB;

	// Stock
	@FindBy(name = "usageunit")
	private WebElement usageUnitDD;

	@FindBy(id = "qty_per_unit")
	private WebElement qtyPerUnitTF;

	@FindBy(id = "qtyinstock")
	private WebElement qtyInStockTF;

	@FindBy(id = "reorderlevel")
	private WebElement reorderLevelTF;

	@FindBy(id = "qtyindemand")
	private WebElement qtyInDemandTF;

	// Description
	@FindBy(className = "detailedViewTextBox")
	private WebElement descriptionTF;

	// Save
	@FindBy(className = "save")
	private WebElement saveBtn;

	// ================= Business Methods =================

	public void clickCreateProduct() {
		createProductBtn.click();
	}

	public void enterProductInformation(String productName,
			String partNumber,
			String salesStart,
			String supportStart,
			String salesEnd,
			String supportExpiry,
			String website,
			String vendorPartNo,
			String mfrPartNo,
			String productSheet,
			String serialNo) {

		productNameTF.sendKeys(productName);
		partNumberTF.sendKeys(partNumber);
		salesStartDateTF.sendKeys(salesStart);
		supportStartDateTF.sendKeys(supportStart);
		salesEndDateTF.sendKeys(salesEnd);
		supportExpiryTF.sendKeys(supportExpiry);
		websiteTF.sendKeys(website);
		vendorPartNoTF.sendKeys(vendorPartNo);
		mfrPartNoTF.sendKeys(mfrPartNo);
		productSheetTF.sendKeys(productSheet);
		serialNoTF.sendKeys(serialNo);
	}

	public void selectProductActive(String active) {

		if(active.equalsIgnoreCase("true") && !productActiveCB.isSelected()) {
			productActiveCB.click();
		}
		else if(active.equalsIgnoreCase("false") && productActiveCB.isSelected()) {
			productActiveCB.click();
		}
	}

	public void selectDropdowns(String manufacturer,
			String category,
			String glAccount) {

		new Select(manufacturerDD).selectByVisibleText(manufacturer);
		new Select(productCategoryDD).selectByVisibleText(category);
		new Select(glAccountDD).selectByVisibleText(glAccount);
	}

	public void selectVendor(String vendorName) {

		vendorLookupBtn.click();

		String parent = driver.getWindowHandle();

		for(String win : driver.getWindowHandles()) {
			if(!win.equals(parent)) {
				driver.switchTo().window(win);
			}
		}

		driver.findElement(By.id("search_txt")).sendKeys(vendorName);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='" + vendorName + "']")).click();

		driver.switchTo().window(parent);
	}

	public void enterPricingInformation(String unitPrice,
			String commissionRate) {

		unitPriceTF.sendKeys(unitPrice);
		commissionRateTF.sendKeys(commissionRate);
	}

	public void selectTaxes(String vat,
			String salesTax,
			String serviceTax) {

		if(vat.equalsIgnoreCase("true") && !vatCB.isSelected())
			vatCB.click();

		if(salesTax.equalsIgnoreCase("true") && !salesTaxCB.isSelected())
			salesTaxCB.click();

		if(serviceTax.equalsIgnoreCase("true") && !serviceTaxCB.isSelected())
			serviceTaxCB.click();
	}

	public void enterStockInformation(String usageUnit,
			String qtyPerUnit,
			String qtyInStock,
			String reorderLevel,
			String qtyInDemand) {

		new Select(usageUnitDD).selectByValue(usageUnit);

		qtyPerUnitTF.sendKeys(qtyPerUnit);
		qtyInStockTF.sendKeys(qtyInStock);
		reorderLevelTF.sendKeys(reorderLevel);
		qtyInDemandTF.sendKeys(qtyInDemand);
	}

	public void enterDescription(String description) {
		descriptionTF.sendKeys(description);
	}

	public void clickSave() {
		saveBtn.click();
	}
}

