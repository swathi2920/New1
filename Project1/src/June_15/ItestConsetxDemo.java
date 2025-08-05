package June_15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ItestConsetxDemo 
{
	WebDriver driver;
	
	
	@BeforeMethod
	public void setup(ITestContext i)
	{
		 driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
		
		String u= "john";
		String p="test";
		i.setAttribute("user", u);
		i.setAttribute("pass", p);
		
	}
	
  @Test(priority=1)
  public void login(ITestContext c)
  {	
		String unm=c.getAttribute("user").toString();
	  
		driver.findElement(By.id("email")).sendKeys(unm);
		driver.findElement(By.id("pass")).sendKeys(c.getAttribute("pass").toString());
		driver.findElement(By.name("login")).click();
		Assert.assertEquals("aaa", "aaa");
  }
  
  @Test(priority=2)
  public void account(ITestContext c)
  {
			
		driver.findElement(By.linkText("Create new account")).click();
		driver.findElement(By.name("firstname")).sendKeys(c.getAttribute("user").toString());
		Assert.assertEquals("aaa", "bbb");
  }
  @AfterMethod
  public void teardown(ITestResult r)
  {
	  int actual=r.getStatus();
	  int expect =ITestResult.FAILURE;
	  
	  if(actual == expect)
	  {
		  // screen shot
		  System.out.println("error...");
		  
	  }
	  else
	  driver.close();
  }
}
