package LocatingElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingAddToCartButtonInAmazon 
{
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Noise Earbuds");
		driver.findElement(By.id("nav-search-submit-button")).click();
		driver.findElement(By.xpath("//span[contains(text(),'Noise Buds VS404 in Ear Truly Wireless Earbuds with 50H of Playtime,3 EQ Modes, Quad Mic with ENC, Instacharge(10 Min=200 Min),10mm Driver, BT v5.3 (Jet Black)')]")).click();
	}

}
