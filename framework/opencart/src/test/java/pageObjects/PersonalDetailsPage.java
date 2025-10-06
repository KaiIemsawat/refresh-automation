package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PersonalDetailsPage extends BasePage{
    public PersonalDetailsPage(WebDriver driver) {super(driver);}

    @FindBy(xpath = "//div[@class='orangehrm-edit-employee-name']/h6")
    WebElement employeeName;

    // Action
    public String getEmployeeName() {return employeeName.getText();}
}
