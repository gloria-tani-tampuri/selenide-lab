package com.xyzbank.pages;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
import com.codeborne.selenide.SelenideElement;

public class LoginPage {
    private final String baseUrl = System.getProperty("xyz.bank.url", "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");

    public void openHome() {
        open(baseUrl);
    }

    // Use text-based locators to match the GlobalsQA BankingProject
    public SelenideElement customerLoginButton() { return $x("//button[contains(.,'Customer Login')]"); }
    public SelenideElement managerLoginButton() { return $x("//button[contains(.,'Bank Manager Login')]"); }

    public void goToCustomerLogin() { customerLoginButton().click(); }
    public void goToManagerLogin() { managerLoginButton().click(); }
}
