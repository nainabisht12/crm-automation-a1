package basicUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import GenericUtility.FileUtility;
import GenericUtility.WebDriverUtility;
import object_repository.HomePage;
import object_repository.LoginPage;

public class BaseClass {

    // Driver used to perform browser actions
    public WebDriver driver;

    // Static driver used by Listener to capture screenshots
    public static WebDriver sdriver = null;

    // Extent Report object
    public ExtentReports report;

    @BeforeClass
    public void setUp() throws IOException {

        // Read browser name from properties file
        String browser = FileUtility.getDataFromPropertiesFile("bro");

        // Launch browser
        if (browser.equalsIgnoreCase("chrome"))
            driver = new ChromeDriver();
        else if (browser.equalsIgnoreCase("edge"))
            driver = new EdgeDriver();
        else if (browser.equalsIgnoreCase("firefox"))
            driver = new FirefoxDriver();
        else
            driver = new ChromeDriver();

        // Store the same driver in static variable
        // Listener uses this driver for screenshots
        sdriver = driver;

        // Maximize browser
        driver.manage().window().maximize();

        // Apply implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @BeforeMethod
    public void login() throws IOException {

        // Read login data
        String url = FileUtility.getDataFromPropertiesFile("url");
        String username = FileUtility.getDataFromPropertiesFile("un");
        String password = FileUtility.getDataFromPropertiesFile("pwd");

        // Open application
        driver.get(url);

        // Login to application
        LoginPage lp = new LoginPage(driver);
        lp.getUserName().sendKeys(username);
        lp.getPassword().sendKeys(password);
        lp.getLoginButton().click();
    }

    @AfterMethod
    public void logout() {

        // Logout from application
        HomePage hp = new HomePage(driver);
        WebDriverUtility wdUtil = new WebDriverUtility(driver);
        wdUtil.hover(hp.getProfile());
        hp.getSignOut().click();
    }

    @AfterClass
    public void tearDown() {

        // Close browser
        driver.quit();
    }

}