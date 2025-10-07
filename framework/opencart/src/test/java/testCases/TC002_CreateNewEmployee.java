package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pageObjects.AddEmployeePage;
import pageObjects.HomePage;
import pageObjects.PersonalDetailsPage;
import pageObjects.PimPage;

import java.time.Duration;

public class TC002_CreateNewEmployee extends BaseClass {

    HomePage homePage;
    PimPage pimPage;
    AddEmployeePage addEmployeePage;
    PersonalDetailsPage personalDetailsPage;

    @Test
    public void validatePimDisplayed() throws InterruptedException {

        homePage = new HomePage(driver);
        homePage.inputUsername("Admin");
        homePage.inputPassword("admin123");
        homePage.login();

        pimPage = new PimPage(driver);
        Assert.assertTrue(pimPage.getPimSideBtn().isDisplayed());
    }

    @Test(dependsOnMethods = "validatePimDisplayed")
    public void validateAddEmployeeBtnDisplayed() throws InterruptedException {
        pimPage.clickPimBtn();
        Thread.sleep(3000);
        Assert.assertTrue(pimPage.getAddEmployeeBtn().isDisplayed());
    }

    @Test(dependsOnMethods = "validateAddEmployeeBtnDisplayed")
    public void validateAddEmployeePage() throws InterruptedException {
        pimPage.clickAddEmployeeBtn();
        addEmployeePage = new AddEmployeePage(driver);

        System.out.println(addEmployeePage.getAddEmployeeHeader());
        Assert.assertEquals(addEmployeePage.getAddEmployeeHeader(), "Add Employee");
    }

    @Test(dependsOnMethods = "validateAddEmployeePage")
    public void validateAddEmployee() throws InterruptedException {
        addEmployeePage.inputFirstname("Titann");
        addEmployeePage.inputMiddleName("T");
        addEmployeePage.inputLastname("Iem");
        addEmployeePage.inputEmployeeId("9231");
        addEmployeePage.saveEmployee();

        Thread.sleep(5000);

        personalDetailsPage = new PersonalDetailsPage(driver);

        System.out.println(personalDetailsPage.getEmployeeName());

        Assert.assertEquals(personalDetailsPage.getEmployeeName(), "Titann Iem");
    }

}
