package d09;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Frames {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://ui.vision/demo/webtest/frames/");
        Thread.sleep(3000);

        // Below line will not work since the element is in an iframe
//        driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Test");

        // Instead, first, use element of the frame
        WebElement frame1 = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
        // Switch to frame
        driver.switchTo().frame(frame1);
        // Then, the element can be used
        driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Test");

        Thread.sleep(1000);

        // Will not be able to switch to another frame directly. Unless it's another frame inside the original frame
        // Need to switch back to content first
        driver.switchTo().defaultContent();
        // This element will not be found if not switch to the main content
        WebElement frame2 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
        driver.switchTo().frame(frame2);

        driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Test on another frame");

        Thread.sleep(1000);

        driver.switchTo().defaultContent();

        WebElement frame3 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
        driver.switchTo().frame(frame3);
        driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("Test on another frame (Frame 3)");

        Thread.sleep(1000);

        // SWITCH TO iframe (inner frame). ' a frame inside another frame '
        // Using index
        driver.switchTo().frame(0);

        // Then locate the needed element
        driver.findElement(By.xpath("//div[@id='i6']//div[@class='AB7Lab Id5V1']")).click();

        Thread.sleep(3000);



        driver.quit();
    }
}
