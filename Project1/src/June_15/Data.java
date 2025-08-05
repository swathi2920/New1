package June_15;

import org.testng.annotations.DataProvider;

public class Data {

	 @DataProvider
	  public Object[][] dp() 
	  {
	    return new Object[][] 
	    	{
	    		{ 1, "a" },
	    		{ 2, "b" },
	    		{ 3, "c" }
	    	};
	  }
	 

	 @DataProvider
	  public Object[][] info() 
	  {
	    return new Object[][] 
	    	{
	    		{ "aaa", "a" },
	    		{ "bbb", "b" }
	    	
	    	};
	  }
}
