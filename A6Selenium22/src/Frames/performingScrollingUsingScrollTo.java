package Frames;

import java.net.http.WebSocket;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class performingScrollingUsingScrollTo 
{
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.toycollectorsindia.com/");
		
		JavascriptExecutor jse = (javascriptExecutor) driver;
		jse.executeAsyncScript("window.scrollTo(0,700)");
		Thread.sleep(2000);
		jse.executeAsyncScript("window.scrollTo(0,1000)");
		
	}

}
