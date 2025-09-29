package d08;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class DropdownSelections {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        Thread.sleep(1000);

        WebElement countries = driver.findElement(By.xpath("//select[@id='country']"));
        Select selectCountry = new Select(countries);

//        selectCountry.selectByVisibleText(" Canada "); // This will work

        List<WebElement> options = selectCountry.getOptions(); // Get all available options

        for (WebElement option : options) {
            System.out.println(option.getText());
            if (option.getText().contains("France")) {
                option.click();
            }
        }

        Thread.sleep(3000);

        WebElement colors = driver.findElement(By.xpath("//select[@id='colors']"));
        Select selectColors = new Select(colors);

        // Select multiple options (in case that the option allow)
        List<WebElement> colorOptions = selectColors.getOptions();
        for (WebElement color : colorOptions) {
            if (color.getText().contains("Red") || color.getText().contains("Green")) {
                color.click();
                Thread.sleep(2000);
            }
        }
        Thread.sleep(3000);

        /* HIDDEN DROPDOWN HANDLING */
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//a[@href='/web/index.php/pim/viewPimModule']")).click();

        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[6]/div/div[2]/div/div/div[2]")).click();
        Thread.sleep(3000);

        driver.findElement(By.xpath("//span[normalize-space()='Content Specialist']")).click();
        Thread.sleep(1000);
        System.out.println("........");

        // click on the dropdown again to display options before print
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[6]/div/div[2]/div/div/div[2]")).click();

        List<WebElement> roles =  driver.findElements(By.xpath("//div[@role='listbox']//span"));
        System.out.println("Number of roles : " + roles.size());
        for (WebElement role : roles) {
            System.out.println(role.getText());
        }





        driver.quit();
    }
}
