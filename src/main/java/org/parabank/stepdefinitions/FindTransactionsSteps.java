package org.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import org.parabank.helpers.EntityHelper;
import org.parabank.pages.FindTransactionsPage;
import org.parabank.pages.UpdateContactPage;
import org.parabank.utilities.BaseClass;

public class FindTransactionsSteps extends BaseClass {

    FindTransactionsPage findTransactionsPage;
    EntityHelper entityHelper;

    public FindTransactionsSteps() {

        findTransactionsPage = new FindTransactionsPage(driver);

        entityHelper = new EntityHelper();
    }

    @Given("I click on Find Transactions menu in the left side")
    public void findTransactionsMenu(){
        findTransactionsPage.setFindTransactionsPageMenu();
    }

    @Given("I enter the date {string} to search a transaction")
    public void updateDate(String date){findTransactionsPage.setFindByDate(date);}

    @Given("I click on Find Transactions button for date search")
    public void findTransactionByDate(){
        findTransactionsPage.setFindByDateButton();
    }
    @Given("I enter the amount {string} to search a transaction")
    public void updateAmount(String amount){findTransactionsPage.setAmount(amount);}

    @Given("I click on Find Transactions button for amount search")
    public void findTransactionByAmount() throws InterruptedException {
        findTransactionsPage.setFindByAmountButton();
        Thread.sleep(3000);
    }

}
