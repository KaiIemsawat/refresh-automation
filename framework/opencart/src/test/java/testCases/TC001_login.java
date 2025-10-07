package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.DashboardPage;
import pageObjects.HomePage;

import java.time.Duration;

public class TC001_login extends BaseClass {

    @Test
    public void verifyAccountRegistration() {
        HomePage homePage = new HomePage(driver);

        homePage.inputUsername("Admin");
        homePage.inputPassword("admin123");
        homePage.login();

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.getAdminSideBtn().isDisplayed());
    }
}
