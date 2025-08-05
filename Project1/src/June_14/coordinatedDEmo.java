package June_14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class coordinatedDEmo {
	
	static WebDriver driver;
	
	public void code1()
	{
		WebElement search= driver.findElement(By.id("twotabsearchtextbox"));
		int x= search.getLocation().getX();
		int y =search.getLocation().getY();
	}
	

	public static void main(String[] args) 
	{
		coordinatedDEmo obj= new coordinatedDEmo();
		 driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
		Actions action= new Actions(driver);
		
		obj.code1();
		
		//action.moveByOffset(x, y).contextClick().build().perform();
		
		action.click(search).sendKeys("phone").build().perform();
		
		//action.moveByOffset(x, y).click().sendKeys("phone").build().perform();

	}

}
