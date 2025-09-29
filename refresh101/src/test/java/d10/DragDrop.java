package d10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DragDrop {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://codepen.io/EpsilonDeltaCriterion/pen/jLoPgE");

        driver.switchTo().frame("result");

        Actions actions = new Actions(driver);

        WebElement rome = driver.findElement(By.xpath("//div[@id='box6']"));
        WebElement italy = driver.findElement(By.xpath("//div[@id='box106']"));
        Thread.sleep(3000);

        actions.dragAndDrop(rome, italy).perform();

        Thread.sleep(3000);


        driver.quit();
    }
}
