package popUpHandling;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingElementOnDream11 {
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.dream11.com/fantasy-sports");
		driver.findElement(By.id("regEmail")).sendKeys("9673279467");
		
		//driver.findElement(By.xpath("//input[@id = 'Check Delivery']")).sendKeys("411033");
		
	}

}
