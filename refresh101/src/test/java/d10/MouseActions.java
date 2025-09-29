package d10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class MouseActions {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
//        Thread.sleep(1000);

        // Create actions
        Actions actions = new Actions(driver);

        WebElement electronicsBtn = driver.findElement(By.xpath("//a[contains(text(),'Electronics ')]"));

        // Execute action
        actions.moveToElement(electronicsBtn)
//                .build()// Create an action // without this part, it still works
                .perform(); // Execute the action

        driver.findElement(By.xpath("//a[contains(text(),'Camera & photo ')]")).click();

        Thread.sleep(1000);

        WebElement inputField = driver.findElement(By.xpath("//input[@id='small-searchterms']"));

        inputField.sendKeys("Test");
        Thread.sleep(1000);

        actions.doubleClick(inputField).perform();
        Thread.sleep(5000);


        driver.quit();
    }
}
