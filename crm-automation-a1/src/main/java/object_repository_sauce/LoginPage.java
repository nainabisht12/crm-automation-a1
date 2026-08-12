package object_repository_sauce;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    // Constructor
    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Username
    @FindBy(id = "user-name")
    private WebElement userName;

    // Password
    @FindBy(id = "password")
    private WebElement password;

    // Login Button
    @FindBy(id = "login-button")
    private WebElement loginButton;

    // Getter methods
    public WebElement getUserName() {
        return userName;
    }

    public WebElement getPassword() {
        return password;
    }

    public WebElement getLoginButton() {
        return loginButton;
    }
}
