package d11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class UploadFiles {

    /* SELENIUM WON'T BE ABLE TO HANDLE UPLOADING FILE DIRECTLY */
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");

        Thread.sleep(1000);

        // To complete the requirement, use .sendKey() with the String of file location
        driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("/Users/kaiiemsawat/Documents/resume/phone/SDET-Streaming Mar 10/Kai Resume.pdf");

        WebElement resultFileName = driver.findElement(By.xpath("//ul[@id='fileList']/li"));

        if (resultFileName.getText().equals("Kai Resume.pdf")) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED!!!");
        }
        Thread.sleep(2000);

        driver.navigate().refresh();
        Thread.sleep(1000);

        /* HANDLE MULTIPLE FILES */
        // Store file paths in String variables
        String file1 = "/Users/kaiiemsawat/Documents/resume/phone/SDET-Streaming Mar 10/Kai Resume.pdf";
        String file2 = "/Users/kaiiemsawat/Documents/resume/CustomerService/Sep10_2025/Customer service resume.pdf";

        // Concatenate files with "\n" in between. Then send in sendKey();
        driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1 + "\n" + file2);
        Thread.sleep(1000);

        // Verify
        List<WebElement> elements = driver.findElements(By.xpath("//ul[@id='fileList']/li"));
        // verify number
        System.out.println(elements.size());

        // verify file name
        for (WebElement element : elements) {
            System.out.println(element.getText());
        }
        Thread.sleep(2000);

        driver.quit();
    }
}
