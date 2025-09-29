package d01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Test001 {

    WebDriver driver;

    @Test(priority = 0)
    void openApp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        Thread.sleep(3000);
    }

    @Test(priority = 1)
    void login() throws InterruptedException {
        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);
    }

    @Test(priority = 2)
    void teardown() {
        driver.quit();
    }
}

/*
* XML
* 1. Right click on Java test file
* 2. Select 'Create TestNG XML'
* 3. Make sure that 'Use default reporters' box is checked in 'Test configuration'
* */
