package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddEmployeePage extends BasePage{
    public AddEmployeePage(WebDriver driver) {
        super(driver);
    }

    // Element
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

    @FindBy(xpath = "//h6[@class='oxd-text oxd-text--h6 orangehrm-main-title']")
    WebElement addEmployeeHeader;

    // Action
    public void inputFirstname(String firstname){firstnameInputField.sendKeys(firstname);}
    public void inputMiddleName(String middleName) {middleNameInputField.sendKeys(middleName);}
    public void inputLastname(String lastname) {lastnameInputField.sendKeys(lastname);}
    public void inputEmployeeId(String id) {employeeIdField.sendKeys(id);}
    public void cancelAddingEmployee() {cancelBtn.click();}
    public void saveEmployee() {saveBtn.click();}
    public String getAddEmployeeHeader() {return addEmployeeHeader.getText();}

}
