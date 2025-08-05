package June_15;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterDEmo 
{
	WebDriver driver;
	
	@Parameters({"browser","appUrl"})
  @Test
  public void Launch(String browser ,String appUrl) 
  {
	  switch(browser)
	  {
	  case "chrome":
		   driver= new ChromeDriver();
		  break;
	  case "firefox":
		   driver= new FirefoxDriver();
		  break;
	  case "safari":
		   driver= new SafariDriver();
		  break;
	  case "edge":
		   driver= new EdgeDriver();
		  break;
		  default:
			  System.out.println("unknown browser found.");
	  }
	 driver.get(appUrl);
  }
}
