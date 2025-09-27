package d02;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectors {
    public static void main(String[] args) throws InterruptedException {
//        CSS SELECTORS
//        tag id                        tag#id
//        tag class                     tag.classname
//        tag attribute                 tag[attribute='']
//        tag class attribute           tag.classname[attribute='']

        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();

//        driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("iPhone"); // tag id
//        driver.findElement(By.cssSelector("button[type='submit']")).click(); // tag attribute

        driver.findElement(By.cssSelector("a.ico-register")).click(); // tag classname
        driver.findElement(By.cssSelector("label.forcheckbox[for='gender-male']")).click(); // tag classname and attribute

        Thread.sleep(5000);
        driver.quit();
    }
}