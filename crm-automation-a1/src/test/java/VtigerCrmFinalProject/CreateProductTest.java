package VtigerCrmFinalProject;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.FileUtility;
import GenericUtility.WebDriverUtility;
import basicUtility.BaseClass;
import object_repository.HomePage;
import object_repository.LoginPage;
import object_repository.ProuductPage;


@Listeners(listeners_utility.List_Imp .class)
public class CreateProductTest extends BaseClass{

	@Test(retryAnalyzer = listeners_utility.Retry_Imp.class)
	
	public void CreateProductTest()throws IOException, InterruptedException {


		// Target Excel Row Number 
		int row = 1;

		// Read Product Data sequentially from Excel using lowercase sheet name "products" (0 to 26)
		String prodName        = FileUtility.getDataFromExcelFile("products", row, 0);
		String prodActive      = FileUtility.getDataFromExcelFile("products", row, 1); 
		String partNumber      = FileUtility.getDataFromExcelFile("products", row, 2);
		String salesStartDate  = FileUtility.getDataFromExcelFile("products", row, 3);
		String manufacturer    = FileUtility.getDataFromExcelFile("products", row, 4);
		String prodCategory    = FileUtility.getDataFromExcelFile("products", row, 5);
		String supportStartDate= FileUtility.getDataFromExcelFile("products", row, 6);
		String salesEndDate    = FileUtility.getDataFromExcelFile("products", row, 7);
		String supportExpiry   = FileUtility.getDataFromExcelFile("products", row, 8);
		String vendorName      = FileUtility.getDataFromExcelFile("products", row, 9);
		String website         = FileUtility.getDataFromExcelFile("products", row, 10);
		String vendorPartNo    = FileUtility.getDataFromExcelFile("products", row, 11);
		String mfrPartNo       = FileUtility.getDataFromExcelFile("products", row, 12);
		String prodSheet       = FileUtility.getDataFromExcelFile("products", row, 13);
		String serialNo        = FileUtility.getDataFromExcelFile("products", row, 14);
		String glAccount       = FileUtility.getDataFromExcelFile("products", row, 15);
		String unitPrice       = FileUtility.getDataFromExcelFile("products", row, 16);
		String commissionRate  = FileUtility.getDataFromExcelFile("products", row, 17);
		String taxVat          = FileUtility.getDataFromExcelFile("products", row, 18);
		String taxSales        = FileUtility.getDataFromExcelFile("products", row, 19);
		String taxService      = FileUtility.getDataFromExcelFile("products", row, 20);
		String usageUnit       = FileUtility.getDataFromExcelFile("products", row, 21);
		String qtyPerUnit      = FileUtility.getDataFromExcelFile("products", row, 22);
		String qtyInStock      = FileUtility.getDataFromExcelFile("products", row, 23);
		String reorderLevel    = FileUtility.getDataFromExcelFile("products", row, 24);
		String qtyInDemand     = FileUtility.getDataFromExcelFile("products", row, 25);
		String description     = FileUtility.getDataFromExcelFile("products", row, 26);
				
	
				HomePage hp = new HomePage(driver);
				hp.getProducts().click();

				// Product Page
				ProuductPage pp = new ProuductPage(driver);

				pp.clickCreateProduct();

				pp.enterProductInformation(
						prodName,
						partNumber,
						salesStartDate,
						supportStartDate,
						salesEndDate,
						supportExpiry,
						website,
						vendorPartNo,
						mfrPartNo,
						prodSheet,
						serialNo);

				pp.selectProductActive(prodActive);

				pp.selectDropdowns(
						manufacturer,
						prodCategory,
						glAccount);

				pp.selectVendor(vendorName);

				pp.enterPricingInformation(
						unitPrice,
						commissionRate);

				pp.selectTaxes(
						taxVat,
						taxSales,
						taxService);

				pp.enterStockInformation(
						usageUnit,
						qtyPerUnit,
						qtyInStock,
						reorderLevel,
						qtyInDemand);

				pp.enterDescription(description);

				pp.clickSave();

				Thread.sleep(3000);

				// Verification
				String actualProductName = driver.findElement(By.id("dtlview_Product Name")).getText();

				Assert.assertEquals(actualProductName, prodName);

				System.out.println("Product Created Successfully");

				
			}
		}