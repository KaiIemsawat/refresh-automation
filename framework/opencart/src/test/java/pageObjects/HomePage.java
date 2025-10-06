package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//span[contains(text(),'My Account')]/parent::a")
    WebElement myAccountDropMenu;

    @FindBy(xpath = "//a[contains(text(),'Register')]")
    WebElement registerBtn;

    // Actions
    public void clickMyAccountDropMenu() {myAccountDropMenu.click();}

    public void clickRegister() {registerBtn.click();}
}
