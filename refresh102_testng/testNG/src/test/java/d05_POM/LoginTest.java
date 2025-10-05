package d05_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {
    WebDriver driver;

    @BeforeClass
    void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    void testLogin() throws InterruptedException {
        LoginPage lp = new LoginPage(driver);
        lp.setUserName("Admin");
        lp.setPassword("admin123");
        lp.clickLogin();

        Thread.sleep(3000);

        Assert.assertTrue(lp.getBanner().isDisplayed());
    }

    @AfterClass
    void teardown() {
        driver.quit();
    }
}
