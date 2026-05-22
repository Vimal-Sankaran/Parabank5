package org.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import org.parabank.pages.BillPayPage;
import org.parabank.utilities.BaseClass;

public class BillPaySteps extends BaseClass {

    BillPayPage billPayPage;

    public BillPaySteps() {

        billPayPage =
                new BillPayPage(driver);
    }

    @Given("I click bill pay menu")
    public void clickBillPayMenu() {

        billPayPage.clickBillPayMenu();
    }

    @Given("I enter payee name {string} in bill pay page")
    public void enterPayeeName(String value) {

        billPayPage.enterPayeeName(value);
    }

    @Given("I enter address {string} in bill pay page")
    public void enterAddress(String value) {

        billPayPage.enterAddress(value);
    }

    @Given("I enter city {string} in bill pay page")
    public void enterCity(String value) {

        billPayPage.enterCity(value);
    }

    @Given("I enter state {string} in bill pay page")
    public void enterState(String value) {

        billPayPage.enterState(value);
    }

    @Given("I enter zip code {string} in bill pay page")
    public void enterZipCode(String value) {

        billPayPage.enterZipCode(value);
    }

    @Given("I enter phone number {string} in bill pay page")
    public void enterPhoneNumber(String value) {

        billPayPage.enterPhoneNumber(value);
    }

    @Given("I enter account number {string} in bill pay page")
    public void enterAccountNumber(String value) {

        billPayPage.enterAccountNumber(value);
    }

    @Given("I enter verify account number {string} in bill pay page")
    public void enterVerifyAccount(String value) {

        billPayPage.enterVerifyAccount(value);
    }

    @Given("I enter amount {string} in bill pay page")
    public void enterAmount(String value) {

        billPayPage.enterAmount(value);
    }

    @Given("I select first account in bill pay page")
    public void selectFromAccount() {
        billPayPage.selectFromAccount();
    }

    @Given("I click send payment button in bill pay page")
    public void clickSendPaymentButton() {

        billPayPage.clickSendPaymentButton();
    }
}