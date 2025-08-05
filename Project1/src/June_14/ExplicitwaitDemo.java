package June_14;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitwaitDemo {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/");
		
		WebDriverWait w= new WebDriverWait(driver , Duration.ofSeconds(4));
		
		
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
		
		
w.until(ExpectedConditions.attributeToBe(By.name("password"), "name", "password"));
		
		
		WebElement pwd= driver.findElement(By.name("password"));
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
