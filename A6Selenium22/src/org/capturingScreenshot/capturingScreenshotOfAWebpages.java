package org.capturingScreenshot;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class capturingScreenshotOfAWebpages
{
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.yamaha-motor-india.com/");
		
		//step1
		TakeScreenshot ts = (TakeScreenshot)driver;
		
		//step2
		File src = ts.geScreenshotAs(Output.FILE);
		
		//step3
		File dest = new File("C:\\Users\\ADMIN\\OneDrive\\screenshot.png");
		FileHandler.copy(src, dest);
		
	}

}
