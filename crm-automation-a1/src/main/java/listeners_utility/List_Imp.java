package listeners_utility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import basicUtility.BaseClass;

// Listener class
// ISuiteListener -> works at Suite level
// ITestListener -> works at Test Method level
public class List_Imp implements ISuiteListener, ITestListener {

	// Represents complete Extent Report
	public ExtentReports report;

	// Represents one test case in the report
	public ExtentTest test;

	// Executes before the Suite starts
	@Override
	public void onStart(ISuite suite) {

		// Used to create a unique report name
		long time = System.currentTimeMillis();

		// Creates HTML report
		ExtentSparkReporter spark =
				new ExtentSparkReporter("./ad_reports/" + time + ".html");

		// Browser tab title
		spark.config().setDocumentTitle("vtiger login");

		// Report heading
		spark.config().setReportName("login report");

		// Report Theme
		spark.config().setTheme(Theme.DARK);

		// Create Extent Report object
		report = new ExtentReports();

		// Attach Spark Reporter to Extent Report
		report.attachReporter(spark);

		// System information displayed inside report
		report.setSystemInfo("ATE", "Naina");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("window", "11");
	}

	// Executes before every @Test method
	@Override
	public void onTestStart(ITestResult result) {

		// Fetch current test method name
		String methodName = result.getMethod().getMethodName();

		// Create a separate section for this test in report
		test = report.createTest(methodName);
	}

	// Executes when test passes
	@Override
	public void onTestSuccess(ITestResult result) {

		String methodName = result.getMethod().getMethodName();
		test.log(Status.PASS, methodName + " is passed");
	}

	// Executes when test fails
	@Override
	public void onTestFailure(ITestResult result) {

		String methodName = result.getMethod().getMethodName();
		test.log(Status.FAIL, methodName + " is failed");

		// Capture screenshot of current browser
		// sdriver is static because Listener is a separate class
		// and it cannot access the normal driver object directly
		TakesScreenshot tks = (TakesScreenshot) BaseClass.sdriver;

		// Capture screenshot in Base64 format
		String ss = tks.getScreenshotAs(OutputType.BASE64);

		// Attach screenshot to Extent Report
		test.addScreenCaptureFromBase64String(ss);
	}

	// Executes when test is skipped
	@Override
	public void onTestSkipped(ITestResult result) {

		String methodName = result.getMethod().getMethodName();

		test.log(Status.SKIP, methodName + " is skipped");
	}

	// Executes after Suite execution completes
	@Override
	public void onFinish(ISuite suite) {

		System.out.println("Executed after Suite completion");

		// Writes all report data into HTML file
		// Without flush(), the report will not be generated properly
		report.flush();
	}
}