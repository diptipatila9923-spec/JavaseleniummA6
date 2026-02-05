package LocatingElement;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingDecathlonWindowHandle 
{
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.decathlon.in/");
		String windoehandle = driver.getWindowHandle();
		System.out.println(windoehandle);
	}

}
