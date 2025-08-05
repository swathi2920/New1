package June_14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveMouseDemo {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
		Actions action= new Actions(driver);
		
		WebElement ele1= driver.findElement(By.xpath("//span[text()='Hello, sign in']"));
		WebElement ele2= driver.findElement(By.xpath("//span[text()='Your Wish List']"));
		
//		action.moveToElement(ele1)
//		.moveToElement(ele2)
//		.doubleClick()
//		.build().perform();
		
		action.moveToElement(ele1)
		.moveToElement(ele2)
		.contextClick()
		.build().perform();

	}

}
