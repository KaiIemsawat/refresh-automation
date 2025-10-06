package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage{

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    // Elements
    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement inputFirstname;

    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement inputLastname;

    @FindBy(xpath = "//input[@id='input-email']")
    WebElement inputEmail;

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement inputPassword;

    @FindBy(xpath = "//button[@type='submit' and @class='btn btn-primary']")
    WebElement submitRegisterBtn;

    @FindBy(xpath = "//b[contains(text(),'Privacy Policy')]/parent::a")
    WebElement privatePolicyBtn;

    @FindBy(xpath = "//div[@id='content']/h1")
    WebElement registerHeaderText;


    // Actions
    public void enterFirstname(String firstname) {inputFirstname.sendKeys(firstname);}

    public void enterLastname(String lastname) {inputLastname.sendKeys(lastname);}

    public void enterEmail(String email) {inputEmail.sendKeys(email);}

    public void enterPassword(String password) {inputPassword.sendKeys(password);}

    public void submitRegister() {submitRegisterBtn.click();}

    public void clickOnPrivatePolicy() {privatePolicyBtn.click();}

    public String getRegisterPageHeader() {
        try {
            return registerHeaderText.getText();
        } catch (Exception e) {
            return e.getMessage();
        }
    }
}
