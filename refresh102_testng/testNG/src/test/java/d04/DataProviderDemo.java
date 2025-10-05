package d04;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class DataProviderDemo {

    WebDriver driver;

    @BeforeClass
    void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(dataProvider = "dp")
    void testLogin(String username, String password) throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(1000);


        WebElement usernameInput = driver.findElement(By.xpath("//input[@placeholder='Username']"));
        WebElement passwordInput = driver.findElement(By.xpath("//input[@placeholder='Password']"));
        WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));

        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);

        Thread.sleep(1000);
        loginBtn.click();

        Thread.sleep(1000);


        Assert.assertTrue(driver.findElement(By.xpath("//a[@href='/web/index.php/admin/viewAdminModule']")).isDisplayed());

        driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
        driver.findElement(By.xpath("//a[@href='/web/index.php/auth/logout']")).click();

        Thread.sleep(1000);
    }

    @AfterClass
    void teardown() {
        driver.quit();
    }

    @DataProvider(
            name = "dp"
            , indices = {0, 4} // Test only specific data
    )
    public Object[][] loginData() {
        Object[][] data = {
                {"admin","Admin123"},
                {"Admin","admin123"},
                {"admin", "admin123"},
                {"ADMIN", "ADMIN123"},
                {"admin", "admin1234"},
        };
        return data;
    }
}
