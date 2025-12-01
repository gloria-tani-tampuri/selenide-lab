package com.xyzbank.tests;

import com.xyzbank.pages.CustomerPage;
import com.xyzbank.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerFlowTest extends BaseTest {

    @Test
    @DisplayName("Customer: deposit, withdraw and check balance")
    public void customerDepositWithdrawFlow() {
        LoginPage login = new LoginPage();
        CustomerPage customer = new CustomerPage();

        login.openHome();
        login.goToCustomerLogin();

        // select a customer/account name that exists in the app
        customer.loginAs("Harry Potter");

        // deposit 100
        customer.deposit("100");

        // simple assertion placeholder — update to check actual element text/format
        String balanceAfterDeposit = customer.balance();
        assertNotNull(balanceAfterDeposit);

        // withdraw 50
        customer.withdraw("50");
        String balanceAfterWithdraw = customer.balance();
        assertNotNull(balanceAfterWithdraw);

        // final action: logout
        customer.logoutButton().click();
    }
}
