package June_15;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class Demo 
{
  @Test(dataProvider = "dp", dataProviderClass=Data.class)
  public void f(Integer n, String s) 
  {
	  System.out.println(n + " "+ s);
  }

  
  @Test(dataProvider = "dp", dataProviderClass=Data.class)
  public void f2(Integer n, String s) 
  {
	  System.out.println( s);
  }
 
  
  public int add()
  {
	return 0;
	  
  }
  
  // sss s= new sss();
  
}
