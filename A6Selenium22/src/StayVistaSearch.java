import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StayVistaSearch {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.stayvista.com/");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ✅ 1. Close popup (VERY IMPORTANT)
        try {
            WebElement closePopup = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[name()='svg']")
                )
            );
            closePopup.click();
            System.out.println("Popup closed");
        } catch (Exception e) {
            System.out.println("Popup not displayed");
        }

        // ✅ 2. Wait for Location input
        WebElement location = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Where To?']")
            )
        );

        location.sendKeys("Lonavala");

        // ✅ 3. Click Search
        WebElement searchBtn = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='SEARCH']")
            )
        );
        searchBtn.click();

        System.out.println("Search integration completed successfully");

        driver.quit();
    }
}