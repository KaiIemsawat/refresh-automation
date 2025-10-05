package d05_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage_2 {

    // POM Page Object Model

    WebDriver driver;

    // Constructor
    public LoginPage_2(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locators
//    By usernameInput = By.xpath("//input[@placeholder='Username']");
//    By passwordInput = By.xpath("//input[@placeholder='Password']");
//    By submitBtn = By.xpath("//button[@type='submit']");
//    By banner = By.xpath("//img[@alt='client brand banner']");

    @FindBy(xpath = "//input[@placeholder='Username']")
    WebElement usernameInput;

    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement passwordInput;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement submitBtn;

    @FindBy(xpath = "//img[@alt='client brand banner']")
    WebElement banner;


    // Action Methods
    public void setUserName(String user) {
        usernameInput.sendKeys(user);
    }

    public void setPassword(String password) {
        passwordInput.sendKeys(password);
    }

    public void clickLogin() {
        submitBtn.click();
    }
}
