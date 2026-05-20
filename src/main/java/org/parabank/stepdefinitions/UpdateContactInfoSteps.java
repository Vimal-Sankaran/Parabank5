package org.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import org.parabank.helpers.Customer;
import org.parabank.helpers.EntityHelper;
import org.parabank.pages.LoginPage;
import org.parabank.pages.UpdateContactPage;
import org.parabank.utilities.BaseClass;

import static org.parabank.utilities.BaseClass.attachScreenshotToReport;
import static org.parabank.utilities.BaseClass.driver;

public class UpdateContactInfoSteps extends BaseClass {
    UpdateContactPage updateContactPage;
    EntityHelper entityHelper;

    public UpdateContactInfoSteps() {

        updateContactPage = new UpdateContactPage(driver);

        entityHelper = new EntityHelper();
    }
    @Given("I click on Update contact info menu in the left side")
    public void updateContactMenu(){
        updateContactPage.setUpdateContactPageMenu();
}
    @Given("I enter first Name as {string} in the update Contact Info page")
    public void updateFirstName(String firstName){
        updateContactPage.setFirstName(firstName);
    }
    @Given("I enter last Name as {string} in the update Contact Info page")
    public void updateLastName(String lastName){
        updateContactPage.setLastName(lastName);
    }
    @Given("I enter address as {string} in the update Contact Info page")
    public void updateAddress(String address){
        updateContactPage.setAddress(address);
    }
    @Given("I enter city as {string} in the update Contact Info page")
    public void updateCity(String city){
        updateContactPage.setCity(city);
    }
    @Given("I enter state as {string} in the update Contact Info page")
    public void updateState(String state){
        updateContactPage.setState(state);
    }
    @Given("I enter zip code as {string} in the update Contact Info page")
    public void updateZipCode(String zipCode){
        updateContactPage.setZipCode(zipCode);
        System.out.println(updateContactPage.getZipCode());
    }
    @Given("I enter phone number as {string} in the update Contact Info page")
    public void updatePhoneNumber(String phoneNumber){
        updateContactPage.setPhoneNumber(phoneNumber);
    }

    @Given("I click on Update profile button")
    public void updateProfile(){
        updateContactPage.setClickUpdateProfile();
    }
    @Given("I update the updated customer details into json {string}")
    public void setCustomerDetail(String id){
        Customer customer = new Customer();
        customer.setFirstName(updateContactPage.getFirstName());
        customer.setLastName(updateContactPage.getLastName());
        customer.setAddress(updateContactPage.getAddress());
        customer.setCity(updateContactPage.getCity());
        customer.setState(updateContactPage.getState());
        customer.setZipCode(updateContactPage.getZipCode());
        customer.setPhoneNumber(updateContactPage.getPhoneNumber());
        System.out.println(customer.getZipCode());
        entityHelper.updateCustomerDetails(id,customer);
    }


}