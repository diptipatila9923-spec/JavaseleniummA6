package org.automation.genericUtilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterTC

{
	public static void main(String[] args) 
	{
		String url = Flib.getPropertyValue("url");
		String sheetName = "register";
		String gender = Flib.geworkbookCellValue(sheetName, 1,0);
		String firstName = Flib.getworkbookCellValue(sheetName,1,1);
		String lastName = Flib.getworkbookCellValue(sheetName,1,2);
		String email = Flib.getworkbookCellValue(sheetName,1,3);
		String password = Flib.getworkbookCellValue(sheetName,1,4);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		driver.findElement(By.linkText("Register")).click();
		
		if(gender.equalsIgnoreCase("male"))
		{
			driver.findElement(By.id("gender-male")).click();
		}
		else
		{
			driver.findElement(By.id("gender-female")).click();
		}
		driver.findElement(By.id("LirstName")).sendKeys(firstName);
		driver.findElement(By.id("LastName")).sendKeys(lastName);
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("password")).sendKeys(password);
		
		
	}

}
