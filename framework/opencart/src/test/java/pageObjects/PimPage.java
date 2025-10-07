package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PimPage extends BasePage {
    public PimPage(WebDriver driver) {
        super(driver);
    }

    // WebElement
    @FindBy(xpath = "//span[contains(.,'PIM')]/parent::a")
    WebElement pimSideBtn;

    @FindBy(xpath = "//a[text()='Add Employee']") // exact text
    WebElement addEmployeeBtn;

    @FindBy(xpath = "//a[contains(.,'Employee List')]") // contains text
    WebElement employeeListBtn;



    // Actions
    public WebElement getPimSideBtn() {return pimSideBtn;}
    public WebElement getAddEmployeeBtn() {return addEmployeeBtn;}
    public void clickPimBtn() {pimSideBtn.click();}
    public void clickAddEmployeeBtn() {addEmployeeBtn.click();}
    public void clickEmployeeList() {employeeListBtn.click();}

}
