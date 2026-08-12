package HelperAttributes;

import org.testng.Reporter;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class Learn_depends_Helper {
	
	@Test
	public void login(){
		Reporter.log("Login succesfully",true);	
	}
	
	@Test(dependsOnMethods= "login")
	public void createProduct() {
	Reporter.log("Create Product",true);	
	}
	
	//if Login fails
//	@Test
//	public void login(){
//		   Assert.assertTrue(false);
//		Reporter.log("Login succesfully",true);	
//	}
//	
//	@Test(dependsOnMethods= "login")
//	public void createProduct() {
//	Reporter.log("Create Product",true);	
//	}
//	  

}
