# Selenide Lab — XYZ Bank Automation

This repository contains a starter Selenide automation project for the XYZ Bank app (customer + manager flows) with Allure reporting.

Quick notes:

- Tests expect the application URL to be supplied via the Maven property `-Dxyz.bank.url` or the environment/system property `xyz.bank.url`. A sensible default is set but you should replace it with the lab's URL.
- Page Object selectors are intentionally minimal/placeholders — update them to match your app's HTML.

Run tests (PowerShell):

```powershell
mvn clean test -Dxyz.bank.url="https://your.xyz.bank.url"
# generate and open Allure report (if Allure CLI installed):
allure serve target/allure-results
```
