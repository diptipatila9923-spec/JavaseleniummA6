package org.automation.paramitarization;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
public class paramatirization 
{
	
	public void launchingAndNavigate(@Optional("chrome")String browserName)
	{
		WebDriver driver = null;
		if(browserName.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
			
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
			
		}
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			driver.new FirefoxDriver();
			
		}
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	}
}
