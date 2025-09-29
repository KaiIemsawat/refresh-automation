package d11;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Scroll {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");

        Thread.sleep(2000);

        /* SCROLL INTO ELEMENT */
        WebElement targetElement = driver.findElement(By.xpath("//a[contains(text(),'View News Archive')]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", targetElement); // true aligns top of element with top of viewport

        Thread.sleep(3000);

        /* SCROLL INTO TOP */
        js.executeScript("window.scrollTo(0,0);");
        Thread.sleep(3000);

        /* SCROLL INTO BOTTOM */
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(3000);


        driver.quit();

    }
}
