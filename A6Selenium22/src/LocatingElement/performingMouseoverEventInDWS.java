package LocatingElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class performingMouseoverEventInDWS 
{
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement electronicsLink = driver.findElement(By.partialLinkText("ELECTRONICS"));
		Actions actions = new Actions(driver);
		actions.moveToElement(electronicsLink).perform();
		Thread.sleep(500);
		
		//actions.moveToLocation(492, 204).perform();
		actions.moveByOffset(-125 , 0).perform();
		
	}

}
