package testCases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {

    public WebDriver driver;
    public Logger logger;

    Properties properties;


    @BeforeClass
    void setup() throws IOException {

        // Loading config.properties
        try (FileReader file = new FileReader("./src/test/resources/config.properties")) {
            properties = new Properties();
            properties.load(file);
        }


        logger = LogManager.getLogger(this.getClass());

        driver = new ChromeDriver();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.get(properties.getProperty("appURL")); // Reading from properties file
        driver.manage().window().maximize();
    }

    @AfterClass
    void tearDown() {
        driver.quit();
    }
}
