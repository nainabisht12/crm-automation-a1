package advance_reports_listneners;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class List_Imp implements ISuiteListener, ITestListener{
	public ExtentReports report;
	public ExtentTest test;
	
	
    public void onStart(ISuite suite){
        System.out.println("it will execute before the @BeforeSuit");
	
        ExtentSparkReporter spark= new ExtentSparkReporter("./ad_reports/rep.html");
		spark.config().setDocumentTitle("vtiger login");
		spark.config().setReportName("login report");
		spark.config().setTheme(Theme.DARK);

		report= new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("ATE", "Naina");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("window", "11");

    
    }
    @Override
   public void onTestStart(ITestResult result) {
    	String methodName= result.getMethod().getMethodName();
    	test= report.createTest(methodName);	
    }
    @Override
    public void onTestSuccess(ITestResult result) {
    	String methodName= result.getMethod().getMethodName();
     	test.log(Status.PASS, methodName+ "is passed");	
     }
    @Override
    public void onTestFailure(ITestResult result) {
    	String methodName= result.getMethod().getMethodName();
     	test.log(Status.FAIL, methodName+ "is failed");	
     }
    
    @Override
    public void onTestSkipped(ITestResult result) {
    	String methodName= result.getMethod().getMethodName();
     	test.log(Status.SKIP, methodName+  "is skipped");	
     }
    
    
    public void onFinish(ISuite  suite){
        System.out.println("it will execute after the @AfterSuit");
        report.flush();
    }
    
    
}
