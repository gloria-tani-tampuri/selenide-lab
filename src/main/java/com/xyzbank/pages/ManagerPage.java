package com.xyzbank.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class ManagerPage {
    // Selectors adapted for GlobalsQA BankingProject manager screens
    public SelenideElement addCustomerButton() { return $x("//button[contains(.,'Add Customer')]"); }
    public SelenideElement firstNameInput() { return $("input[ng-model='fName']"); }
    public SelenideElement lastNameInput() { return $("input[ng-model='lName']"); }
    public SelenideElement postCodeInput() { return $("input[ng-model='postCd']"); }
    public SelenideElement submitAddCustomer() { return $x("//button[text()='Add Customer']"); }

    public SelenideElement openAccountButton() { return $x("//button[contains(.,'Open Account')]"); }
    public SelenideElement customerSelect() { return $("select#userSelect"); }
    public SelenideElement currencySelect() { return $("select#currency"); }
    public SelenideElement processButton() { return $x("//button[text()='Process']"); }

    public void addCustomer(String first, String last, String postCode) {
        addCustomerButton().click();
        firstNameInput().setValue(first);
        lastNameInput().setValue(last);
        postCodeInput().setValue(postCode);
        submitAddCustomer().click();
    }

    public void createAccount(String customerName, String currency) {
        openAccountButton().click();
        customerSelect().selectOption(customerName);
        currencySelect().selectOption(currency);
        processButton().click();
    }
}
