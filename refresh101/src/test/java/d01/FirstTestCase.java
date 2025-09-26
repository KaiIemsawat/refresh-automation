package d01;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {

    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(2000);

        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");

        /*
        * CSS SELECTOR
        *
        * tag id                    tag#id
        * tag class                 tag.class
        * tag attribute             tag[attribute='value']
        * tag class attribute       tag.classname[attribute='']
        */

        Thread.sleep(5000);

        driver.findElement(By.cssSelector("button[type='submit']")).click(); // Tag and Attribute
        driver.quit();
    }
}
