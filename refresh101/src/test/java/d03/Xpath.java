package d03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();

        // xpath id
        driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("iphone");
        
        // xpath child
        driver.findElement(By.xpath("//form/button[@type='submit']")).click();

        Thread.sleep(3000);

        // xpath related path (skip to grand child)
        driver.findElement(By.xpath("//div[@class='product-grid']//h2/a")).click();

        Thread.sleep(3000);

        // xpath multiple attribute
        driver.findElement(By.xpath("//button[@type='button' and @class='button-1 add-to-cart-button']")).click();

        Thread.sleep(3000);

        driver.findElement(By.xpath("//span[@title='Close']"));

        Thread.sleep(3000);

        // child
        String items = driver.findElement(By.xpath("//a[@class='ico-cart']/span[@class='cart-qty']")).getText();

        System.out.println(items);

        Thread.sleep(3000);

        // Contains text (does not need whole text)
        driver.findElement(By.xpath("//button[contains(text(),'Add to ca')]")).click();

        Thread.sleep(3000);

        driver.findElement(By.xpath("//span[@title='Close']"));

        Thread.sleep(3000);

        // Parent - using parent::tag
        items = driver.findElement(By.xpath("//span[contains(text(),'Shopp')]/parent::a/span[@class='cart-qty']")).getText();

        System.out.println(items);

        driver.quit();
    }
}
