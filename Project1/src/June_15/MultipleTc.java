package June_15;

import org.testng.Assert;
import org.testng.annotations.Test;

public class MultipleTc 
{
  @Test(priority=2, dependsOnMethods= {"login"})
  public void search() 
  {
	  System.out.println("search....");
	  Assert.assertEquals("aaa", "bbb");
	}
  
  @Test(priority=1)
  public void login() 
  {
	  System.out.println("login....");
	  Assert.assertEquals("aaa", "aaa");
	}
  
  //@Test(priority=3, dependsOnMethods= {"login"})
  //@Test(priority=3, dependsOnMethods= {"login","search"})
 // @Test(priority=3, dependsOnMethods= {"login","search"} , alwaysRun=true)
  @Test(priority=3, alwaysRun=true)
  public void logout() 
  {
	  System.out.println("logout....");
	  Assert.assertEquals("aaa", "aaa");
	}
}
