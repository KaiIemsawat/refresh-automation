package d06;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class ImplicitlyWait {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        // IMPLICIT WAIT
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");

        // Mouse Hover
        Actions actions = new Actions(driver);
        WebElement targetElement = driver.findElement(By.xpath("//a[contains(text(),'Electronics ')]"));
        actions.moveToElement(targetElement).perform();
        Thread.sleep(3000);

        driver.findElement(By.xpath("//a[contains(text(),'Camera & photo ')]")).click();

        Thread.sleep(3000);

        driver.quit();
    }
}
