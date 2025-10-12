package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.DashboardPage;
import pageObjects.HomePage;
import utilities.DataProviders;

import java.util.Properties;

public class TC003_LoginDDT extends BaseClass {

    Properties properties;

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class) // Getting data provider from different class
    // If this part 'dataProvider = "LoginData"' is in the same class, the 'dataProviderClass = DataProviders.class'  is not required
    public void verify_loginDDT (String username, String password) {
        logger.info("**** STARTING TC003_LOGIN_DDT ****");

        try {
            HomePage homePage = new HomePage(driver);

            // get credentials from config.properties
            homePage.inputUsername(username);
            homePage.inputPassword(password);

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
