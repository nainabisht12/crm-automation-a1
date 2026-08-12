package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	
	public LoginPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name= "user_name")
	private WebElement username;
	
	@FindBy(name= "user_password")
	private WebElement password;
	
	@FindBy(id= "submitButton")
	private WebElement loginBtn;
	
	
	
	//getters
	public WebElement getUserName(){
		return username;
	}
	
	public WebElement getPassword(){
		return password;
	}
	
	public WebElement getLoginButton(){
		return loginBtn;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public LoginPage()
	{
		
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
