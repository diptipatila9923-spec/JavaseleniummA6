package popUpHandling;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class handlingSimplePopUp 
{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://retail.sbi.bank.in/retail/login.htm");
		
		Alert alert = driver.switchTo().alert();
		Actions actions = new Actions(driver);
		actions.contextClick().perform();
		Thread.sleep(2000);
		
		alert.accept();
		
		//alert.dismiss();
		
		driver.findElement(By.partialLinkText("CONTINUE TO LOGIN")).click();
	}

}
