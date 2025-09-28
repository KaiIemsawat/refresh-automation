package d08;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class AuthenticatedPopup {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
//        driver.get("https://the-internet.herokuapp.com/basic_auth");
        // To handle, directly use below URL
        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");

        Thread.sleep(6000);

        driver.quit();
    }
}
