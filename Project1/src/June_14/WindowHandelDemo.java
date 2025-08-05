package June_14;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandelDemo {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		String mainId=driver.getWindowHandle();
		System.out.println(mainId);
		
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		driver.findElement(By.id("terms-link")).click();
		
		driver.switchTo().window(mainId);
		
		driver.findElement(By.id("privacy-link")).click();
		//=============
		
		Set<String> allwin =driver.getWindowHandles();
		System.out.println(allwin.size());
		
		for(String w : allwin)  // p, c1,c2
		{
			if(w.matches(mainId))
			{
				driver.switchTo().window(w);
				System.out.println(" Parent-- " + driver.getCurrentUrl() );
			}
			else
			{			
			driver.switchTo().window(w);
			System.out.println(w);
			System.out.println(" child--" +driver.getTitle());
			}
		}
		
	}

}
