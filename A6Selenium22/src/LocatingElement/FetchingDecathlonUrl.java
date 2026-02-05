package LocatingElement;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingDecathlonUrl 
{
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.decathlon.in/");
		String url = driver.getCurrentUrl();
		System.out.println(url);
	}

}
