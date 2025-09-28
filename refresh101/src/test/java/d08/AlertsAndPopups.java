package d08;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertsAndPopups {

    public static void main(String[] args) throws InterruptedException {

        /* ALERT POPUP IS NO A WEB ELEMENT*/

        WebDriver driver = new ChromeDriver();

        // Using explicitWait for alert to pop up
        WebDriverWait expWait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        Thread.sleep(1000);

        driver.findElement(By.xpath("//button[@id='alertBtn']")).click();

        Thread.sleep(1000);

        // Create and assign alert to a variable (Don't need to assign if only need to click)
        Alert alert = driver.switchTo().alert();
        System.out.println(alert.getText());
        Thread.sleep(1000);

        // Press 'accept' / 'OK'
        alert.accept();

        Thread.sleep(1000);

        driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();

//        driver.switchTo().alert();

        Thread.sleep(1000);

        // Don't need to reassign
        System.out.println(alert.getText());

//        alert.accept(); // for 'OK' or 'Accept;
        // OR
        alert.dismiss(); // for 'Cancel' or 'Dismiss'

        Thread.sleep(1000);

        driver.findElement(By.xpath("//button[@id='promptBtn']")).click();

//        Handle alert using explicitWait
        Alert promptAlert = expWait.until(ExpectedConditions.alertIsPresent());

//        Thread.sleep(1000);
        System.out.println(alert.getText());
        promptAlert.sendKeys("Zukkii Titann");
        Thread.sleep(1000);
        promptAlert.accept();

        Thread.sleep(1000);

        System.out.println(driver.findElement(By.xpath("//p[@id='demo']")).getText());

        Thread.sleep(3000);

        driver.get("https://the-internet.herokuapp.com/basic_auth");

        Thread.sleep(3000);


        driver.quit();
    }
}
