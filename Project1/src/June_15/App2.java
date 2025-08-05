package June_15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class App2 
{
	WebDriver driver;
	
	//@BeforeClass
	@BeforeMethod
	public void setup()
	{
		 driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
		
	}
	
  @Test(priority=1)
  public void login()
  {	
		
		driver.findElement(By.id("email")).sendKeys("user1");
		driver.findElement(By.id("pass")).sendKeys("test");
		driver.findElement(By.name("login")).click();
		Assert.assertEquals("aaa", "aaa");
  }
  
  @Test(priority=2)
  public void account()
  {
			
		driver.findElement(By.linkText("Create new account")).click();
		driver.findElement(By.name("firstname")).sendKeys("John");
		Assert.assertEquals("aaa", "aaa");
  }
  @AfterMethod
  public void teardown()
  {
	  driver.close();
  }
}
