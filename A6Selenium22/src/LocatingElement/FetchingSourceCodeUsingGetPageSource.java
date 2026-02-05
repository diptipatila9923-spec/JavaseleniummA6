package LocatingElement;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingSourceCodeUsingGetPageSource {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com/");
		String sourceCode = driver.getPageSource();
		System.out.println(sourceCode);
		
	}

}
