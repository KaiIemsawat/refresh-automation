package d08;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class SelectionsAndBoxes {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        Thread.sleep(3000);

        List<WebElement> dayBoxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        for (WebElement dayBox : dayBoxes) {
            System.out.println(dayBox.getText() + " : is selected : " + dayBox.isSelected());
        }

        Thread.sleep(3000);
        System.out.println("----");

        dayBoxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        for (WebElement dayBox : dayBoxes) {
            dayBox.click();
            System.out.println(dayBox.getText() + " : is selected : " + dayBox.isSelected());
        }

        Thread.sleep(3000);
        System.out.println("----");

        for (WebElement dayBox : dayBoxes) {
            if (dayBox.getAttribute("id").equals("sunday") || dayBox.getAttribute("id").equals("saturday")) {
                dayBox.click();
            }
        }

        dayBoxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        for (WebElement dayBox : dayBoxes) {
            System.out.println(dayBox.getText() + " : is selected : " + dayBox.isSelected());
        }

        Thread.sleep(3000);
        System.out.println("----");


        WebElement maleRadio = driver.findElement(By.xpath("//input[@id='male']"));
        WebElement femaleRadio = driver.findElement(By.xpath("//input[@id='female']"));

        System.out.println("Male radio box selected? : " + maleRadio.isSelected());
        System.out.println("Female radio box selected? : " + femaleRadio.isSelected());

        System.out.println("----");

        maleRadio.click();

        maleRadio = driver.findElement(By.xpath("//input[@id='male']"));
        femaleRadio = driver.findElement(By.xpath("//input[@id='female']"));

        System.out.println("Male radio box selected? : " + maleRadio.isSelected());
        System.out.println("Female radio box selected? : " + femaleRadio.isSelected());

        Thread.sleep(3000);
        System.out.println("----");

        femaleRadio.click();

        maleRadio = driver.findElement(By.xpath("//input[@id='male']"));
        femaleRadio = driver.findElement(By.xpath("//input[@id='female']"));

        System.out.println("Male radio box selected? : " + maleRadio.isSelected());
        System.out.println("Female radio box selected? : " + femaleRadio.isSelected());

        Thread.sleep(3000);
        System.out.println("----");

        driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Zukkii");

        Thread.sleep(3000);

        driver.quit();
    }
}
