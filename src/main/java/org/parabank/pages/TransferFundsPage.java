package org.parabank.pages;

import org.parabank.utilities.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TransferFundsPage extends BaseClass {

    public WebDriver driver;

    public TransferFundsPage(WebDriver driver1) {

        this.driver = driver1;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Transfer Funds")
    private WebElement transferFundsMenu;

    @FindBy(id = "amount")
    private WebElement amount;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccount;

    @FindBy(id = "toAccountId")
    private WebElement toAccount;

    @FindBy(xpath = "//input[@value='Transfer']")
    private WebElement transferBtn;

    public void clickTransferFundsMenu() {

        clickOnElement(transferFundsMenu);

        waitForElementVisible(amount, 10);
    }

    public void enterAmount(String value) {

        waitForElementVisible(amount, 10);

        sendValueToTextBox(amount, value);
    }

    public void selectFromAccount() {

        waitForElementVisible(fromAccount, 10);

        selectDropDownByIndex(fromAccount, 0);
    }

    public void selectToAccount() {

        waitForElementVisible(toAccount, 10);

        selectDropDownByIndex(toAccount, 0);
    }
    public void clickTransferButton() {

        waitForElementVisible(transferBtn, 10);

        clickOnElement(transferBtn);
    }
}