package advance_reports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class VtigerDemoTest {

	@Test
	public void login()
	{
		ExtentSparkReporter spark= new ExtentSparkReporter("./ad_reports/rep.html");
		spark.config().setDocumentTitle("vtiger login");
		spark.config().setReportName("login report");
		spark.config().setTheme(Theme.DARK);

		ExtentReports report= new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("ATE", "Naina");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("window", "11");

		ExtentTest test= report.createTest("login");
		WebDriver driver = new EdgeDriver();
		driver.get("http://localhost:8888/index.php?action=Login&module=Users");
		driver.quit();

		test.log(Status.PASS,"this is passed");
		test.log(Status.FAIL,"this is failed");
		test.log(Status.INFO,"this is info");

		// report backup
		report.flush();

	}

	@Test
	public void logout()
	{
		ExtentSparkReporter spark= new ExtentSparkReporter("./ad_reports/rep1.html");
		spark.config().setDocumentTitle("vtiger login");
		spark.config().setReportName("logout report");
		spark.config().setTheme(Theme.DARK);

		ExtentReports report= new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("ATE", "Naina");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("window", "11");

		ExtentTest test= report.createTest("logout");
		WebDriver driver = new EdgeDriver();
		driver.get("http://localhost:8888/index.php?action=Login&module=Users");
		driver.quit();

		test.log(Status.PASS,"this is passed");
		test.log(Status.FAIL,"this is passed");
		test.log(Status.INFO,"this is passed");

		// report backup
		report.flush();
	}

}