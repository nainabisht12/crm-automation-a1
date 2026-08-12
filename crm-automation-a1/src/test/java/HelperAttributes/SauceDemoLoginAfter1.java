package HelperAttributes;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import ddt_extra.GetDataFromExcelSauce;
import object_repository_sauce.LoginPage;

public class SauceDemoLoginAfter1 {

    @Test(dataProvider = "getData")
    public void login(String un, String pwd) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://www.saucedemo.com/");

        LoginPage lp = new LoginPage(driver);

        WebElement username = lp.getUserName();
        WebElement password = lp.getPassword();
        WebElement loginButton = lp.getLoginButton();

        // Enter username and password from Excel
        username.sendKeys(un);
        password.sendKeys(pwd);
        loginButton.click();

        Thread.sleep(1000);

        driver.quit();
    }

    // Read data from Excel
    @DataProvider
    public String[][] getData() throws IOException {

        return GetDataFromExcelSauce.getLoginData();
    }
}