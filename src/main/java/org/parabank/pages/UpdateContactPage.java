package org.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.parabank.utilities.BaseClass;

import javax.swing.text.Element;
import javax.xml.xpath.XPath;

public class UpdateContactPage extends BaseClass {
    public WebDriver driver;

    @FindBy(xpath="//*[contains(text(),'Update Contact Info')]")
    private WebElement UpdateContactPageMenu;

    @FindBy(id="customer.firstName")
    private WebElement firstName;

    @FindBy(id = "customer.lastName")
    private WebElement lastName;

    @FindBy(id = "customer.address.street")
    private WebElement address;

    @FindBy(id = "customer.address.city")
    private WebElement city;

    @FindBy(id = "customer.address.state")
    private WebElement state;

    @FindBy(id = "customer.address.zipCode")
    private WebElement zipCode;
    @FindBy(id = "customer.phoneNumber")
    private WebElement phoneNumber;

    @FindBy(xpath = "//input[@value='Update Profile']")
    private WebElement clickUpdateProfile;

    public UpdateContactPage(WebDriver driver1) {
        this.driver = driver1;
        PageFactory.initElements(driver, this);
    }
    public void setUpdateContactPageMenu() {
        clickOnElement(UpdateContactPageMenu);
    }

    public void setFirstName(String value) {
        sendValueToTextBox(firstName, value);
    }

    public void setLastName(String value) {
        sendValueToTextBox(lastName, value);
    }

    public void setAddress(String value) {
        sendValueToTextBox(address, value);
    }

    public void setCity(String value) {
        sendValueToTextBox(city, value);
    }

    public void setState(String value) {
        sendValueToTextBox(state, value);
    }

    public void setZipCode(String value) {
        sendValueToTextBox(zipCode, value);
    }

    public void setPhoneNumber(String value) {
        sendValueToTextBox(phoneNumber, value);
    }

    public void setClickUpdateProfile() {
        clickOnElement(clickUpdateProfile);
    }

    public  String getFirstName()
    {
        return getAttribute(firstName,"value");
    }
    public  String getLastName()
    {
        return getAttribute(lastName,"value");
    }
    public  String getAddress()
    {
        return getAttribute(address,"value");
    }
    public  String getCity()
    {
        return getAttribute(city,"value");
    }
    public  String getState()
    {
        return getAttribute(state,"value");
    }
    public  String getZipCode()
    {
        return getAttribute(zipCode,"value");
    }
    public  String getPhoneNumber()
    {
        return getAttribute(phoneNumber,"value");
    }

}
