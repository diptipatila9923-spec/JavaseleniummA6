package org.automation.assertions;
import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
public class ToUnderstandSoftAssert 
{
	
	@Test
	public void loginMethod() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
		String expectedWelcomepageTitle = "Demo Web Shop";
		String expectedLoginpageTitle = "Demo Web Shop. Login";
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(driver.getTitle(),expectedWelcomepageTitle,"Welcome page Is Not Displayed!!");
		
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(500);
		
		sa.assertEquals(driver.getTitle(),expectedLoginpageTitle,"Login page Is Not Displayed!!");
		
		
		driver.findElement(By.id("Email")).sendKeys("DDiptipatila.3365@gmail.com");
		Thread.sleep(500);
		driver.findElement(By.id("Password")).sendKeys("Qspiders@123");
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		sa.assertAll();
		driver.quit();
		
	}

}
