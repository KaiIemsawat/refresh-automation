package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage{
    public DashboardPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//a[@href='/web/index.php/admin/viewAdminModule']")
    WebElement adminSideBtn;

    // actions
    public WebElement getAdminSideBtn() {
        return adminSideBtn;
    }
}
