
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StayVistaPopupAutomation {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.stayvista.com/");
        driver.manage().window().maximize();

       
        
        Thread.sleep(3000);

        WebElement location = driver.findElement(By.xpath("//input[@placeholder='Where To?']"));
        location.sendKeys("Lonavala");

        Thread.sleep(2000);

        WebElement searchBtn = driver.findElement(By.xpath("//button[text()='SEARCH']"));
        searchBtn.click();

        Thread.sleep(5000);

        System.out.println("Search integration completed");


        // ✅ 1. Enter Full Name
        driver.findElement(By.xpath("//input[@placeholder='Full Name']")).sendKeys("Test User");

        // ✅ 2. Enter Phone Number
        driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("9876543210");

        // ✅ 3. Enter Email
        driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("testuser@gmail.com");

        // ✅ 4. Select Location Preference
        driver.findElement(By.xpath("//select")).sendKeys("Lonavala");

        Thread.sleep(2000);

        // ✅ 5. Select Check-in
        driver.findElement(By.xpath("//input[@placeholder='Check-in']")).click();
        driver.findElement(By.xpath("//button[contains(@aria-label,'Choose')]")).click();

        Thread.sleep(2000);

        // ✅ 6. Select Check-out
        driver.findElement(By.xpath("(//button[contains(@aria-label,'Choose')])[2]")).click();

        Thread.sleep(2000);

        // ✅ 7. Click Submit
        driver.findElement(By.xpath("//button[text()='SUBMIT']")).click();

        System.out.println("Popup form submitted successfully");

        Thread.sleep(5000);
        driver.quit();
    }
}