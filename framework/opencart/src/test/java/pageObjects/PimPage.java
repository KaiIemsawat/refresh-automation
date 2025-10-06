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

    @FindBy(xpath = "//a[contains(.,'Add Employee')]")
    WebElement addEmployeeBtn;

    @FindBy(xpath = "//a[contains(.,'Employee List')]")
    WebElement employeeListBtn;

    @FindBy(xpath = "//input[@name='firstName']")
    WebElement firstnameInputField;

    @FindBy(xpath = "//input[@name='middleName']")
    WebElement middleNameInputField;

    @FindBy(xpath = "//input[@name='lastName']")
    WebElement lastnameInputField;

    @FindBy(xpath = "//label[contains(.,'Employee Id')]/parent::div/parent::div//input")
    WebElement employeeIdField;

    @FindBy(xpath = "//button[contains(.,' Cancel '")
    WebElement cancelBtn;

    @FindBy(xpath = "//button[contains(.,' Save ')]")
    WebElement saveBtn;

    // Actions
    public void clickPimBtn() {pimSideBtn.click();}
    public void clickAddEmployeeBtn() {addEmployeeBtn.click();}
    public void clickEmployeeList() {employeeListBtn.click();}
    public void inputFirstname(String firstname){firstnameInputField.sendKeys(firstname);}
    public void inputMiddleName(String middleName) {middleNameInputField.sendKeys(middleName);}
    public void inputLastname(String lastname) {lastnameInputField.sendKeys(lastname);}
    public void inputEmployeeId(String id) {employeeIdField.sendKeys(id);}
    public void cancelAddingEmployee() {cancelBtn.click();}
    public void saveEmployee() {saveBtn.click();}
}
