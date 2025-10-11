package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.DashboardPage;
import pageObjects.HomePage;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class TC001_login extends BaseClass {

    Properties properties;

    @Test
    public void verifyAccountRegistration() throws IOException {

        logger.info("**** STARTING TC001_LOGIN ****");

        try (FileReader file = new FileReader("./src/test/resources/config.properties")) {
            properties = new Properties();
            properties.load(file);
        }

        try {

            HomePage homePage = new HomePage(driver);

            // get credentials from config.properties
            homePage.inputUsername(properties.getProperty("username"));
            homePage.inputPassword(properties.getProperty("password"));

            homePage.login();
            logger.info("**** INPUT CREDENTIALS AND SUBMITTING LOG IN ****");

            logger.info("**** LOGGING IN ****");

            DashboardPage dashboardPage = new DashboardPage(driver);

            logger.info("**** VALIDATING ****");
            Assert.assertTrue(dashboardPage.getAdminSideBtn().isDisplayed());
        } catch (Exception e) {
            logger.error("Test Failed...");
            logger.debug("Debug logs..");
            Assert.fail();
        }
    }
}
