package LocatingElement;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyingTheAlignments 
{
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement emailTextBox = driver.findElement(By.id("email"));
		WebElement passwordTextBox = driver.findElement(By.id("passContainer"));
		
		
		Dimension emailTBSize = emailTextBox.getSize();
		Dimension passwordTBSize = passwordTextBox.getSize();
		Point emailTBLoc = emailTextBox.getLocation();
		Point passwordTbLoc = passwordTextBox.getLocation();
		//Verifying left allignment
		if(emailTBLoc.getX() == passwordTbLoc.getX() )
			System.out.println("left allignment is propper");
		else
			System.out.println("left allignment is impropper");
		
		//verifying right allignment
		if(emailTBLoc.getX()+emailTBSize.getWidth()== passwordTbLoc.getX()+passwordTBSize.getWidth())
			System.out.println("right alignment is propper");
		else
			System.out.println("right allignment is impropper");
		
		//verifying overlapping issue
		
		if(passwordTbLoc.getY() - (emailTBLoc.getY()+emailTBSize.getHeight())> 0 )
			System.out.println("elements are not overlapped");
		else
			System.out.println("elements are overlapped");
		
		
		
	}

}
