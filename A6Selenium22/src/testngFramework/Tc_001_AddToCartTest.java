package testngFramework;
import org.bouncycastle.jcajce.provider.symmetric.ARC4.Base;
import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(org.testNGFramework.MyListener.class)
public class Tc_001_AddToCartTest extends Base{
	
	
@Test
	public void addTocart()
	{
		driver.findElement(By.partialLinkText("ELECTRONICS")).click();
		driver.findElement(By.partialLinkText(""));
	}
}
