package org.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import org.parabank.pages.TransferFundsPage;
import org.parabank.utilities.BaseClass;

public class TransferFundsSteps extends BaseClass {

    TransferFundsPage transferFundsPage;

    public TransferFundsSteps() {

        transferFundsPage = new TransferFundsPage(driver);
    }

    @Given("I click transfer funds menu")
    public void clickTransferFundsMenu() {

        transferFundsPage.clickTransferFundsMenu();
    }

    @Given("I enter amount {string} in transfer funds page")
    public void enterAmount(String value) {

        transferFundsPage.enterAmount(value);
    }

    @Given("I select from account in transfer funds page")
    public void selectFromAccount() {

        transferFundsPage.selectFromAccount();
    }

    @Given("I select to account in transfer funds page")
    public void selectToAccount() {

        transferFundsPage.selectToAccount();
    }

    @Given("I click transfer button in transfer funds page")
    public void clickTransferButton() {

        transferFundsPage.clickTransferButton();
    }
}