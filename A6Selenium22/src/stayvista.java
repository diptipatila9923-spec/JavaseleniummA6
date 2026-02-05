import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class stayvista
	{

	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();
	        driver.get("https://www.stayvista.com/");
	        driver.manage().window().maximize();

	        String title = driver.getTitle();
	        System.out.println("Page Title is: " + title);

	        driver.quit();
	    
	}
}
