package LocatingElement;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidatinngTheEmailEnteredInFBLogin 
{
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();	
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String email = "dipti.9923@gmail.com";
		WebElement emailTextBox = driver.switchTo().activeElement();
		emailTextBox.clear();
		System.out.println(emailTextBox.getAttribute("class"));
		emailTextBox.sendKeys(email);
		String enterEmail = emailTextBox.getAttribute("value");
		
		if(email.equals(enterEmail))
		System.out.println("email has been successfully");
		else
			System.out.println("email has not been entered");
	}
	

}
