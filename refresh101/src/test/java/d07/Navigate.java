package d07;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Navigate {
    public static void main(String[] args) throws InterruptedException, MalformedURLException {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
        Thread.sleep(3000);

        driver.findElement(By.xpath("//a[contains(text(),' Electronics ')]")).click();
        Thread.sleep(3000);

        driver.navigate().back();
        Thread.sleep(3000);

        driver.navigate().forward();
        Thread.sleep(3000);

        driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);

        driver.navigate().back();
        Thread.sleep(3000);

        URL url = new URL("https://www.google.com/");
        driver.navigate().to(url);
        Thread.sleep(3000);

        driver.navigate().refresh();

        driver.quit();

        /*
        * driver.get("url") VS driver.navigate().to("url")
        *
        * driver.get("url") only take String format only
        * driver.navigate().to("url") can take String and URL object format
        *
        * driver.get("url") is WebDriver Interface
        * driver.navigate().to("url") is Navigation Interface
        *
        * */
    }
}
