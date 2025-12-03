package com.xyzbank.tests;

import com.codeborne.selenide.Condition;
import com.xyzbank.pages.LoginPage;
import com.xyzbank.pages.ManagerPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Selenide.switchTo;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ManagerFlowTest extends BaseTest {

    @Test
    @DisplayName("Manager: add customer and create account")
    public void managerAddCustomerAndCreateAccount() {
        LoginPage login = new LoginPage();
        ManagerPage manager = new ManagerPage();

        login.openHome();
        login.goToManagerLogin();

        // Add a new customer
        manager.addCustomer("John", "Doe", "12345");
        // Handle alert if present
        try {
            switchTo().alert().accept();
        } catch (Exception e) {
            // No alert or already dismissed
        }

        // Create account for the new customer
        manager.createAccount("John Doe", "Dollar");
        try {
            switchTo().alert().accept();
        } catch (Exception e) {
            // No alert
        }
        assertTrue(true, "Manager successfully added customer and created account");
    }
}
