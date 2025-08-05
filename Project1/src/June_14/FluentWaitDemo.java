package June_14;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class FluentWaitDemo {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/");
		
		FluentWait w= new FluentWait(driver)
				.withTimeout(Duration.ofSeconds(4))
				.pollingEvery(Duration.ofMillis(200));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		try
		{
		WebElement unm= driver.findElement(By.name("userName"));
		w.until(ExpectedConditions.attributeToBe(unm, "name", "userName"));
		unm.sendKeys("mercury");
		
//		w.until(ExpectedConditions.attributeToBe(By.name("password111"), "name", "password111"));
//		
//		
//		WebElement pwd= driver.findElement(By.name("password111"));
//		pwd.sendKeys("mercury");
		
		

		
		
		WebElement pwd= driver.findElement(By.name("password111"));
		pwd.sendKeys("mercury");
		
		
		WebElement log= driver.findElement(By.name("submit"));
		w.until(ExpectedConditions.numberOfElementsToBe(By.name("submit"), 2));
		
		log.click();
		}
		catch(Exception  e)
		{
			e.printStackTrace();
		}

	}

}
