package d02;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class test002AnnotationDemos {

    WebDriver driver;

    @BeforeTest
    void launch() {
        driver = new ChromeDriver();
        driver.manage().window();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }


    @Test(priority = 1)
    void admin() throws InterruptedException {
        Thread.sleep(1000);
        Assert.assertTrue(driver.findElement(By.xpath("//a[@class='oxd-main-menu-item']")).isDisplayed());
    }

    @Test(priority = 2, dependsOnMethods = "admin") // In case of multiple dependencies, use {"", ""}
    void adminHeader() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(By.xpath("//a[@class='oxd-main-menu-item']")).click();
        Assert.assertEquals(driver.findElement(By.xpath("//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']")).getText(), "Admin");
    }

    @AfterTest
    void teardown() {
        driver.quit();
    }

    /*
    * @BeforeSuit
    * @BeforeTest
    * @BeforeClass
    * @BeforeMethod
    * @Test // Method
    * @AfterMethod
    * @AfterClass
    * @AfterTest
    * @AfterSuit
    */
}
