package HelperAttributes;

import org.testng.Reporter;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class Learn_Properties_Helper {

	@Test(priority=2)
	public void logout(){
		Reporter.log("Logout succesfully",true);
	}
	
	
	@Test(priority=0)
	public void login()
	{
		Reporter.log("Login succesfully",true);
	}
	
	@Test(priority = 1)
	
	public void createProduct() {
		Reporter.log("Create Product",true);
	}
	
	
	//when test case is failed
//	@Test(priority = 1)
//	public void login() {
//	    Assert.assertTrue(false);
//	    Reporter.log("Login succesfully",true);
//	}
//
//	@Test(priority = 2)
//	public void createProduct() {
//		Reporter.log("Create Product",true);
//	}
}


