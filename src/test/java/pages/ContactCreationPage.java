package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.FluentWait;
import utils.Utils;

public class ContactCreationPage extends BasePage {

    private By userNameField = By.name("userName");
    private By passwordField = By.name("password");
    private By firstNameField = By.name("firstName");
    private By lastNameField = By.name("lastName");
    private By phoneNumberField = By.name("phoneNumber");
    private By companyField = By.name("company");
    private By emailField = By.name("email");
    private By saveButton = By.id("save");

    public ContactCreationPage(WebDriver driver, FluentWait<WebDriver> wait, Utils utils) {
        super(driver, wait, utils);
    }

    public void enterUserName(String userName) throws Exception {
        utils.clearAndInputText(userNameField, userName);
    }

    public void enterPassword(String password) throws Exception {
        utils.clearAndInputText(passwordField, password);
    }

    public void enterFirstName(String firstName) throws Exception {
        utils.clearAndInputText(firstNameField, firstName);
    }

    public void enterLastName(String lastName) throws Exception {
        utils.clearAndInputText(lastNameField, lastName);
    }

    public void enterPhoneNumber(String phoneNumber) throws Exception {
        utils.clearAndInputText(phoneNumberField, phoneNumber);
    }

    public void enterCompany(String company) throws Exception {
        utils.clearAndInputText(companyField, company);
    }

    public void enterEmail(String email) throws Exception {
        utils.clearAndInputText(emailField, email);
    }

    public void clickSaveButton() throws Exception {
        utils.clickElement(saveButton);
    }

    public boolean isContactSavedMessageDisplayed() throws Exception {
        // Assuming there's a message element to verify after saving
        By messageLocator = By.id("contactSavedMessage");
        return utils.isElementVisible(messageLocator);
    }
}