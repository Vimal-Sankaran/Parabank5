package org.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.parabank.utilities.BaseClass;

public class FindTransactionsPage extends BaseClass {
    public WebDriver driver;
    @FindBy(xpath="//*[contains(text(),'Find Transactions')]")
    private WebElement findTransactionsPageMenu;

    @FindBy(id="accountId")
    private WebElement selectAccount;

    @FindBy(id="transactionId")
    private WebElement transactionId;

    @FindBy(id="findById")
    private WebElement findByIdButton;

    @FindBy(id="transactionDate")
    private WebElement findByDate;

    @FindBy(id="findByDate")
    private WebElement findByDateButton;

    @FindBy(id="fromDate")
    private WebElement fromDate;

    @FindBy(id="toDate")
    private WebElement toDate;

    @FindBy(id="findByDateRange")
    private WebElement findByDateRangeButton;

    @FindBy(id="amount")
    private WebElement amount;

    @FindBy(id="findByAmount")
    private WebElement findByAmountButton;

    public FindTransactionsPage(WebDriver driver1) {
        this.driver = driver1;
        PageFactory.initElements(driver, this);
    }

    public void setFindTransactionsPageMenu() {
        clickOnElement(findTransactionsPageMenu);
    }
    public void setSelectAccount() {
        clickOnElement(selectAccount);
    }
    public void setTransactionId(String value) {
        sendValueToTextBox(transactionId, value);
    }
    public void setFindByIdButton() {
        clickOnElement(findByIdButton);
    }

    public void setFindByDate(String value) {
        sendValueToTextBox(findByDate, value);
    }
    public void setFindByDateButton() {
        clickOnElement(findByDateButton);
    }

    public void setFromDate(String value) {
        sendValueToTextBox(fromDate, value);
    }

    public void setToDate(String value) {
        sendValueToTextBox(toDate, value);
    }
    public void setFindByDateRangeButton() {
        clickOnElement(findByDateRangeButton);
    }
    public void setAmount(String value) {
        sendValueToTextBox(amount, value);
    }
    public void setFindByAmountButton() {
        clickOnElement(findByAmountButton);
    }

}
