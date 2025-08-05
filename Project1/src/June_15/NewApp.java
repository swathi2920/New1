package June_15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NewApp 
{
	WebDriver driver;
	@BeforeMethod
	public void setup()
	{
		 driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
	
	}
	
	@Test(dataProvider = "info", dataProviderClass=Data.class)
	  public void login(String user, String pass)
	  {
			
			driver.findElement(By.id("email")).sendKeys(user);
			driver.findElement(By.id("pass")).sendKeys(pass);
			driver.findElement(By.name("login")).click();
			Assert.assertEquals("aaa", "aaa");
	  }
}
