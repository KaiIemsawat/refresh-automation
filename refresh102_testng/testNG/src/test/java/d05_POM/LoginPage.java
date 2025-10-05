package d05_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    // POM Page Object Model

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By usernameInput = By.xpath("//input[@placeholder='Username']");
    By passwordInput = By.xpath("//input[@placeholder='Password']");
    By submitBtn = By.xpath("//button[@type='submit']");
    By banner = By.xpath("//img[@alt='client brand banner']");


    // Action Methods
    public void setUserName(String user) {
        driver.findElement(usernameInput).sendKeys(user);
    }

    public void setPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(submitBtn).click();
    }

    public WebElement getBanner() {
        return driver.findElement(banner);
    }
}
