package LocatingElement;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingDecathlonSourceCode 
{
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.decathlon.in/");
		String sourcecode = driver.getPageSource();
		System.out.println(sourcecode);
	}

}
