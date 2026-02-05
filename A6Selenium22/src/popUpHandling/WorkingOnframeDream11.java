package popUpHandling;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingOnframeDream11 
{
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.dream11.com/fantasy-sports");
		//1.using frame (int index)
		//driver.switchTo().frame(0);
	
		//2.using frame(String nameorid)
		//driver.switchTo().frame(send-sms-iframe)
		
		//3.using frame(webElement frame Element)
	WebElement frameElement = driver.findElement(By.id("send-sms-iframe"));
	driver.switchTo().frame(frameElement);
	
	driver.findElement(By.id("regEmail")).sendKeys("45454555484");
	driver.findElement(By.linkText("GET APP LINK")).click();
	
	//4.defaultContent
	//Used to bring control back to main page or default content
	driver.switchTo().defaultContent();
	driver.findElement(By.linkText("Industry Overview")).click();
	
		
	}

}
