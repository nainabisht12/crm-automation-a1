package advance_reports_listneners;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(advance_reports_listneners.List_Imp.class)
public class VtigerDemoTest {
	
	@BeforeMethod
	public void refConfig()
	{
		 System.out.println("it @BeforeSuit");
	}

	    @Test
		public void case1(){
		Assert.assertTrue(true);
		}
		
	    @Test
	    public void case2(){
		 Assert.assertTrue(false);
		}
	
	    @Test(dependsOnMethods="case2")
	    public void case3(){
		 Assert.assertTrue(true);
		}
	    
	    @AfterSuite
	    public void repBackup()
	    {
	    	 System.out.println("it @AfterSuit");
	    }
}
	
	