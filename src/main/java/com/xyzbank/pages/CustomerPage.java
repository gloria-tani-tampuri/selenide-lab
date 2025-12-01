package com.xyzbank.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.$$;

public class CustomerPage {
    // Selectors adapted for the GlobalsQA BankingProject
    public SelenideElement accountSelect() { return $("select#userSelect"); }
    public SelenideElement loginButton() { return $x("//button[text()='Login']"); }

    public SelenideElement depositTab() { return $x("//button[contains(.,'Deposit')]"); }
    public SelenideElement depositAmount() { return $("[ng-model='amount']"); }
    public SelenideElement depositSubmit() { return $x("//button[text()='Deposit']"); }

    public SelenideElement withdrawTab() { return $x("//button[contains(.,'Withdraw')]"); }
    public SelenideElement withdrawAmount() { return $("[ng-model='amount']"); }
    public SelenideElement withdrawSubmit() { return $x("//button[text()='Withdraw']"); }

    public SelenideElement balanceField() { return $x("//strong[contains(.,'Balance')]/following-sibling::span | //strong[contains(.,'Balance')]"); }
    public SelenideElement logoutButton() { return $x("//button[contains(.,'Logout')]"); }

    public void loginAs(String accountName) {
        accountSelect().selectOption(accountName);
        loginButton().click();
    }

    public void deposit(String amount) {
        depositTab().click();
        depositAmount().setValue(amount);
        depositSubmit().click();
        // wait for success message if present
        ElementsCollection msgs = $$(".error, .message, .ng-binding");
        msgs.findBy(Condition.text("Deposit Successful")).shouldBe(Condition.exist);
    }

    public void withdraw(String amount) {
        withdrawTab().click();
        withdrawAmount().setValue(amount);
        withdrawSubmit().click();
    }

    public String balance() {
        String txt = balanceField().getText();
        return txt;
    }
}
