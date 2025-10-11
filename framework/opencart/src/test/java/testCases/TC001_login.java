package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.DashboardPage;
import pageObjects.HomePage;

public class TC001_login extends BaseClass {

    @Test
    public void verifyAccountRegistration() {

        logger.info("**** STARTING TC001_LOGIN ****");

        try {

            HomePage homePage = new HomePage(driver);

            homePage.inputUsername("Admin");
            homePage.inputPassword("admin123");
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
