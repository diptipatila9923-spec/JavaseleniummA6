package LocatingElement;

import java.io.File;
import java.time.LocalDateTime;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CapturingscreenshotsofAmazon
{
	public static void main(String[] args) 
	{
		LocalDateTime ldt = LocalDateTime.now();
		String timestamp = ldt.toString().replace(':', '-');
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("cricket bat for men");
		driver.findElement(By.id("nav-search-submit-button")).click();
		WebElement product = driver.findElement(By.xpath("//span[contains(text(),'willow Kooka_burra Cricket Bat')]/../../../../.."));
		File src = product.getScreenshotAs(OutputType.FILE);
		
		File.dest = new File();
		FileHandler.copy(src,dest);
		
	}

}
