package HelperAttributes;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Learn_DataProvider {

	@Test(dataProvider= "additionData") 
	
	public void add(int a, int b)
	{
		System.out.println(a+b);
	}
	
     @DataProvider
      public Object[][] additionData()
      {
    	  return new Object[][] {
    		  {10, 20},
    		  {30, 20},
    		  {9, 2}
    		  
    		  };
    	  
      }
    	  
}
