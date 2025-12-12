package gluecode;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.ContactCreationPage;
import utils.Utils;

public class ContactManagementSteps {

    private Shared shared;
    private ContactCreationPage contactCreationPage;

    public ContactManagementSteps(Shared shared) {
        this.shared = shared;
        this.contactCreationPage = new ContactCreationPage(shared.driver, shared.wait, shared.utils);
    }

    @Given("the user is logged into the CRM system")
    public void userIsLoggedIntoTheCRMSystem() throws Exception {
        shared.driver.get(shared.config.getProperty("url"));
        contactCreationPage.enterUserName(shared.config.getProperty("username"));
        contactCreationPage.enterPassword(shared.config.getProperty("password"));
        // Add logic for clicking login button and handling post-login behavior
    }

    @Given("the user navigates to the contact creation screen")
    public void navigateToContactCreationScreen() throws Exception {
        // Logic for navigating to the contact creation screen
    }

    @When("the user enters valid data for userName and Password to do login")
    public void enterValidCredentials() throws Exception {
        contactCreationPage.enterUserName(shared.config.getProperty("username"));
        contactCreationPage.enterPassword(shared.config.getProperty("password"));
        // Add login button click and post-login actions
    }

    @When("enters valid data in firstName, lastName, Phone Number, Company, and valid email format")
    public void enterValidContactData() throws Exception {
        contactCreationPage.enterFirstName("John");
        contactCreationPage.enterLastName("Doe");
        contactCreationPage.enterPhoneNumber("1234567890");
        contactCreationPage.enterCompany("ACME Corp");
        contactCreationPage.enterEmail("john.doe@example.com");
    }

    @When("clicks the 'Save' button")
    public void clickSaveButton() throws Exception {
        contactCreationPage.clickSaveButton();
    }

    @Then("the system displays appropriate message")
    public void verifyAppropriateMessage() throws Exception {
        Assert.assertTrue(contactCreationPage.isContactSavedMessageDisplayed(), "Contact saved message is not displayed.");
    }

    @Then("the new contact is saved in the CRM system")
    public void verifyContactIsSaved() throws Exception {
        // Logic to verify that the contact is actually saved in the system
    }
}