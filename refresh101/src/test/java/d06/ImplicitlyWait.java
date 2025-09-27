package d06;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ImplicitlyWait {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();

        // IMPLICIT WAIT
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
    }
}
