package June_14;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewTours {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/");
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		try
		{
		WebElement unm= driver.findElement(By.name("userName"));
		unm.sendKeys("mercury");
		
		
		WebElement pwd= driver.findElement(By.name("password111"));
		pwd.sendKeys("mercury");
		
		WebElement log= driver.findElement(By.name("submit123"));
		
		log.click();
		}
		catch(Exception  e)
		{
			e.printStackTrace();
		}

	}

}
