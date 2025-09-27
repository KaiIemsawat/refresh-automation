package d05;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Conditions {
    static WebDriver driver;
    public static void main(String[] args) throws InterruptedException {

        driver = new ChromeDriver();

        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();

        Thread.sleep(3000);

        driver.findElement(By.xpath("//a[@class='ico-register']")).click();

        Thread.sleep(3000);

        boolean isSelected = driver.findElement(By.xpath("//input[@id='Newsletter']")).isSelected();
        System.out.println("Is checkbox selected : " + isSelected);

        driver.findElement(By.xpath("//input[@id='Newsletter']")).click();

        Thread.sleep(3000);
        isSelected = driver.findElement(By.xpath("//input[@id='Newsletter']")).isSelected();
        System.out.println("Is checkbox selected : " + isSelected);


        System.out.println("----");

        /*
        * If use driver.findElement(By.xpath("//span[@id='FirstName-error']")).isDisplayed(); when there is no element,
        * there will result 'org.openqa.selenium.NoSuchElementException: no such element: Unable to locate element:'.
        * It will not work event if putting in try/catch block.
        * Thus, we can create a method and use 'findElements' to return a List.
        * Then, check if list is empty or not
        */

        boolean isDisplayed = isElementDisplayed(By.xpath("//span[@id='FirstName-error']"));
        System.out.println("is displayed : " + isDisplayed);

        driver.findElement(By.xpath("//button[@id='register-button']")).click();
        Thread.sleep(3000);

        isDisplayed = isElementDisplayed(By.xpath("//span[@id='FirstName-error']"));
        System.out.println("is displayed : " + isDisplayed);


//        System.out.println(driver.findElement(By.xpath("//span[@id='FirstName-error']")).isDisplayed());

        driver.quit();
    }


    static boolean isElementDisplayed(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return !elements.isEmpty();
    }
}
