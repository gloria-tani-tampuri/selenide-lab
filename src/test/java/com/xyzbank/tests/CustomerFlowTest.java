package com.xyzbank.tests;

import com.codeborne.selenide.Condition;
import com.xyzbank.pages.CustomerPage;
import com.xyzbank.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerFlowTest extends BaseTest {

    @Test
    @DisplayName("Customer: login, deposit, withdraw and check balance")
    public void customerDepositWithdrawFlow() {
        LoginPage login = new LoginPage();
        CustomerPage customer = new CustomerPage();

        login.openHome();
        login.goToCustomerLogin();

        // Login as Harry Potter
        customer.loginAs("Harry Potter");
        customer.loginButton().should(Condition.exist);

        // Deposit 100
        customer.deposit("100");
        String balanceAfterDeposit = customer.balance();
        assertNotNull(balanceAfterDeposit, "Balance should not be null after deposit");
        assertFalse(balanceAfterDeposit.isEmpty(), "Balance should not be empty");

        // Withdraw 50
        customer.withdraw("50");
        String balanceAfterWithdraw = customer.balance();
        assertNotNull(balanceAfterWithdraw, "Balance should not be null after withdraw");
        assertFalse(balanceAfterWithdraw.isEmpty(), "Balance should not be empty");

        // Logout
        customer.logoutButton().should(Condition.exist).click();
    }
}
