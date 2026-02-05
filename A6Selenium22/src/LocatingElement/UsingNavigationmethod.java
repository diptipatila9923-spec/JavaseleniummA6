package LocatingElement;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNavigationmethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver = new ChromeDriver();
		driver.get("https://www.yamaha-motor-india.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.get("https://www.jawayezdimotorcycles.com/");
		Thread.sleep(5000);
		Navigation nav = driver.navigate();
		nav.back();
		
		Thread.sleep(5000);
		
		nav.forward();
		Thread.sleep(5000);
		
		nav.refresh();
		Thread.sleep(5000);
		
		nav.to("https://in.bookmyshow.com/");
		Thread.sleep(5000);
		
		nav.to("https://www.irctctourism.com/");
		
	}

}
