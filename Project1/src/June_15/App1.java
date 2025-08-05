package June_15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class App1 
{
  @Test(priority=1)
  public void login()
  {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
		
		driver.findElement(By.id("email")).sendKeys("user1");
		driver.findElement(By.id("pass")).sendKeys("test");
		driver.findElement(By.name("login")).click();
		Assert.assertEquals("aaa", "aaa");
  }
  
  @Test(priority=2)
  public void account()
  {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
		
		driver.findElement(By.linkText("Create new account")).click();
		driver.findElement(By.name("firstname")).sendKeys("John");
		Assert.assertEquals("aaa", "aaa");
  }
}
