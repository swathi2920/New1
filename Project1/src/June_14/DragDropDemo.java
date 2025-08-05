package June_14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDropDemo {

	public static void main(String[] args) 
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		
		Actions action= new Actions(driver);
		
		WebElement frame1= driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		
		driver.switchTo().frame(frame1);
		
		WebElement ele1= driver.findElement(By.id("draggable"));
		WebElement ele2= driver.findElement(By.id("droppable"));
				
		//action.dragAndDrop(ele1, ele2).perform();
		
		action.dragAndDropBy(ele1, 55,77).perform();
		
		if(ele2.getText().matches("Dropped!"))
		{
			System.out.println("Val;id drop");
		}
		else
		{
			System.out.println("Invalid drop...");
		}
		

	}

}
