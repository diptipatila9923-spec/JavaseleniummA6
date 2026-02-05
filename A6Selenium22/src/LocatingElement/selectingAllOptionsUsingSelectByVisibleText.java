package LocatingElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class selectingAllOptionsUsingSelectByVisibleText
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/reg/");
		 WebElement monthDropDown = driver.findElement(By.id("month"));
		 Select select = new Select(monthDropDown);
		 
		 List<WebElement> allOptions = select.getAllSelectedOptions();
		 
		 for(WebElement option : allOptions)
		 {
			 Thread.sleep(500);
			 String text = option.getText();
			 select.selectByVisibleText(text);
		 }
		
	}

}
