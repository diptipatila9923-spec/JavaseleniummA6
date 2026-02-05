package LocatingElement;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNavigationMethods1 
{
	public static void main(String[] args) throws InterruptedException  {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.decathlon.in/");
		Thread.sleep(5000);
		driver.get("https://www.zomato.com/");
		Thread.sleep(5000);
		Navigation nav = driver.navigate();
		nav.back();
		Thread.sleep(5000);
		
		nav.forward();
		Thread.sleep(5000);
		
		nav.refresh();
	Thread.sleep(5000);
	
	nav.to("https://www.makemytrip.com/");
	
		
	}

}
