package d06;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ExplicitWait {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        // Explicit : 1. Declaration 2. Apply
        // Declaration explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");

        // Mouse Hover
        Actions actions = new Actions(driver);
        WebElement targetElement = driver.findElement(By.xpath("//a[contains(text(),'Electronics ')]"));
        actions.moveToElement(targetElement).perform();

        // Apply explicit wait
        // Can apply action methods such as .click(), .sendKeys, etc..
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Camera & photo ')]"))).click();

        // Can also get web element or elements
        List<WebElement> listItems = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//h2[@class='product-title']/a")));
        for (WebElement item : listItems) {
            System.out.println(item.getText());
        }
        
        Thread.sleep(3000);

        driver.quit();
    }
}
