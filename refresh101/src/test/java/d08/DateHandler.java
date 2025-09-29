package d08;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DateHandler {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/datepicker/");
        Thread.sleep(1000);

        driver.switchTo().frame(0);

        // First approach
        driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("09/30/2026");

        Thread.sleep(3000);


//        // Second approach
//        driver.get("https://jqueryui.com/datepicker/");
//        Thread.sleep(1000);
//        driver.switchTo().frame(0);
//
//        driver.findElement(By.xpath("//input[@id='datepicker']")).click();
//        Thread.sleep(1000);
//
//        String year = "2026";
//        String month = "August";
//        String date = "14";
//
//
//        WebElement nextMonthBtn = driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']"));
//
//        while (true) {
//            String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
//            String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
//
//            if (currentMonth.equals(month) && currentYear.equals(year)) break;
//            Thread.sleep(1000);
//
//            nextMonthBtn.click();
//
//        }



        driver.quit();
    }
}
