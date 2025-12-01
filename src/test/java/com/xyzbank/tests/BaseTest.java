package com.xyzbank.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {
    @BeforeAll
    public static void setup() {
        String baseUrl = System.getProperty("xyz.bank.url", "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");
        Configuration.baseUrl = baseUrl;
        Configuration.browserSize = "1920x1080";

        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
    }
}
