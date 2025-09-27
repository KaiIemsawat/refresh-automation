package d04;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class WebDriverMethods {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        String currentWindowId = driver.getWindowHandle();
        System.out.println(currentWindowId);
        System.out.println("-----");

        Thread.sleep(3000);

        driver.findElement(By.xpath("//a[contains(text(),'OrangeHRM, Inc')]")).click();

        Thread.sleep(3000);

        Set<String> windowIds = driver.getWindowHandles();

        for (String wId : windowIds) System.out.println(wId);
        System.out.println("-----");

        for (String wId : windowIds) {
            if (!wId.equals(currentWindowId)) {
                driver.switchTo().window(wId);
                System.out.println(driver.getWindowHandle());
                System.out.println("-----");
                driver.close();
            }
        }

        Thread.sleep(3000);
        driver.switchTo().window(currentWindowId);
        System.out.println(driver.getWindowHandle());

        Thread.sleep(3000);

        driver.quit();
    }
}
