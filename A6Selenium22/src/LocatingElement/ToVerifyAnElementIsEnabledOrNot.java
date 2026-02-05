package LocatingElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToVerifyAnElementIsEnabledOrNot 
{
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		WebElement textBox1 = driver.findElement(By.id("textbox1"));
		System.out.println(textBox1.isEnabled()?"textBox1 is Enabled":"textBox is Disabled");
		WebElement textBox2 = driver.findElement(By.id("tb"));
		System.out.println(textBox2.isEnabled()?"textBox2 is Enabled":"textBox2 is Disabled"); 
		
		
		
		
	}

}
