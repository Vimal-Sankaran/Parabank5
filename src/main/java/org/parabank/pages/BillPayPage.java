package org.parabank.pages;

import org.parabank.utilities.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BillPayPage extends BaseClass {

    public WebDriver driver;

    public BillPayPage(WebDriver driver1) {

        this.driver = driver1;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Bill Pay")
    private WebElement billPayMenu;

    @FindBy(name = "payee.name")
    private WebElement payeeName;

    @FindBy(name = "payee.address.street")
    private WebElement address;

    @FindBy(name = "payee.address.city")
    private WebElement city;

    @FindBy(name = "payee.address.state")
    private WebElement state;

    @FindBy(name = "payee.address.zipCode")
    private WebElement zipCode;

    @FindBy(name = "payee.phoneNumber")
    private WebElement phoneNumber;

    @FindBy(name = "payee.accountNumber")
    private WebElement accountNumber;

    @FindBy(name = "verifyAccount")
    private WebElement verifyAccount;

    @FindBy(name = "amount")
    private WebElement amount;

    @FindBy(name = "fromAccountId")
    private WebElement fromAccount;

    @FindBy(xpath = "//input[@value='Send Payment']")
    private WebElement sendPaymentBtn;

    public void clickBillPayMenu() {

        clickOnElement(billPayMenu);
    }

    public void enterPayeeName(String value) {

        sendValueToTextBox(payeeName, value);
    }

    public void enterAddress(String value) {

        sendValueToTextBox(address, value);
    }

    public void enterCity(String value) {

        sendValueToTextBox(city, value);
    }

    public void enterState(String value) {

        sendValueToTextBox(state, value);
    }

    public void enterZipCode(String value) {

        sendValueToTextBox(zipCode, value);
    }

    public void enterPhoneNumber(String value) {

        sendValueToTextBox(phoneNumber, value);
    }

    public void enterAccountNumber(String value) {

        sendValueToTextBox(accountNumber, value);
    }

    public void enterVerifyAccount(String value) {

        sendValueToTextBox(verifyAccount, value);
    }

    public void enterAmount(String value) {

        sendValueToTextBox(amount, value);
    }

    public void selectFromAccount() {
        selectDropDownByIndex(fromAccount, 0);
    }

    public void clickSendPaymentButton() {

        clickOnElement(sendPaymentBtn);
    }
}