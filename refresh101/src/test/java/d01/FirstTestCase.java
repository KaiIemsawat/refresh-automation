package d01;

import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {

    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.opencart.com/index.php?route=cms/demo");
        Thread.sleep(2000);

        String actualTitle = driver.getTitle();

        if (actualTitle.equals("OpenCart - Demo")) {
            System.out.println("Passed");
        } else {
            System.out.println("Failed!!");
        }
        driver.quit();
    }
}
