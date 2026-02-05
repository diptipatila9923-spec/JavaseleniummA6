package org.automation.TestNgLearning;

import java.time.Duration;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingTimeOutInTC 
{
	@Test(timeOut = 3000)
	
		public void launchingTrimphTiger()
		{
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		}
	}


