package com.xyzbank.tests;

import com.xyzbank.pages.LoginPage;
import com.xyzbank.pages.ManagerPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ManagerFlowTest extends BaseTest {

    @Test
    @DisplayName("Manager: add customer and create account")
    public void managerAddCustomerAndCreateAccount() {
        LoginPage login = new LoginPage();
        ManagerPage manager = new ManagerPage();

        login.openHome();
        login.goToManagerLogin();

        manager.addCustomer("John","Doe","12345");
        // Accept alert or confirmation if the application shows one (update as needed)

        manager.createAccount("John Doe","Dollar");
        // further assertions or checks may be added after selecting the correct selectors
    }
}
