package testngFramework;
import java.sql.Driver;
import java.time.Duration;

import org.automation.genericUtilities.Flib;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
public class BaseClass 
{
	@BeforeClass
	public void browserSetUp()
	{
		String browserValue = Flib.getPropertyValue("chrome");
		String url = Flib.getPropertyValue("url");
		
		FirefoxDriver driver;
		if(browserValue.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browserValue.equalsIgnoreCase("firefox"))
				 {
					driver = new FirefoxDriver();
				 }
		else
		{
			driver = new EdgeDriver();
		}
		WebDriver driver1 = new ChromeDriver();
		driver1.manage().window().maximize();
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver1.get("");
	}
	@BeforeMethod
	public void login()
	{
		String email = Flib.getPropertyValue("email");
		String password = Flib.getPropertyValue("password");
		
		driver.findElement(By.linkText("Login")).click();
		driver.findElement(By.id("email")).sendKeys(email);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
	}
	@AfterMethod
	public void logout()
	{
		driver.findElement(By.linkText("Log out")).click();
	}
	
	@AfterClass
	public void browserTearDown()
	{
		driver.quit();
	}

}
