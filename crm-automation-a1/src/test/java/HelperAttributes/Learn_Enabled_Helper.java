package HelperAttributes;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Learn_Enabled_Helper {
	
	@Test(enabled=false)
	public void logout(){
		Reporter.log("Logout succesfully",true);
	}
	
	
	@Test
	public void login()
	{
		Reporter.log("Login succesfully",true);
	}
	
	@Test
	
	public void createProduct() {
		Reporter.log("Create Product",true);
	}

}
