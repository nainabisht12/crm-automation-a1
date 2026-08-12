package HelperAttributes;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Learn_AlwaysRun_Helper {
	
	 @Test
	    public void login() {
	        Reporter.log("Login", true);
	        Assert.assertTrue(false);   // Login failed
	    }

	    @Test(dependsOnMethods = "login", alwaysRun = true)
	    public void logout() {
	        Reporter.log("Logout", true);
	    }
	}


