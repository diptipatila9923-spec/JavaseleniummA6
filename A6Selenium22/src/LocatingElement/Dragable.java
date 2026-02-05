package LocatingElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class Dragable
{
	public static void main(String[] args) 
	{
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable");
WebElement target = driver.findElement(By.xpath("//span[text()='Dragabble']"));
		
		Actions act = new Actions(driver);
		ScrollOrigin scrollOrigin = ScrollOrigin.fromElement(target);
		act.scrollFromOrigin(scrollOrigin, 0, 200);
		WebElement Dragme = driver.findElement(By.xpath("//div[text()='Drag me']"));
		WebElement Dropme = driver.findElement(By.xpath("div[text()='Drop here']"));
		
		target.click();
		act.moveToElement(Dragme).clickAndHold().moveToElement(Dropme).release().perform();
		
		
	}

}
