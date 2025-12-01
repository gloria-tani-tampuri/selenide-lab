# Manual Test Cases — XYZ Bank App

This document lists manual test cases for the XYZ Bank application. Update the steps and selectors as needed for the app version used in your lab.

## Test Data

- Valid customer: use credentials provided in lab environment (or create via manager role)
- Valid manager: use credentials from lab environment

## Customer Role — Login / Deposit / Withdraw / Balance

1. Customer Login - Valid credentials

   - Preconditions: customer exists
   - Steps: open app → navigate to Customer Login → enter credentials → click Login
   - Expected: Customer dashboard opens, account list visible

2. Deposit Funds

   - Preconditions: logged in as customer, an account selected
   - Steps: open Deposit panel → enter an amount → submit
   - Expected: Deposit confirmation shown; balance increases by amount

3. Withdraw Funds

   - Preconditions: logged in as customer, sufficient balance
   - Steps: open Withdraw panel → enter amount → submit
   - Expected: Withdrawal confirmation shown; balance decreases by amount

4. Check Account Balance

   - Steps: view account details or balance element
   - Expected: Displayed balance matches expected after transactions

5. Logout
   - Steps: click Logout
   - Expected: Returned to login or home page

## Bank Manager Role — Add Customer / Create Account / Delete Account

1. Manager Login

   - Steps: open app → Manager Login → enter manager credentials → submit
   - Expected: Manager dashboard opens

2. Add New Customer

   - Steps: open Add Customer form → fill details (first/last/postcode) → submit
   - Expected: Confirmation that customer was added (ID or success message)

3. Create New Account

   - Preconditions: customer exists
   - Steps: open Create Account → select customer → choose currency → submit
   - Expected: Account creation confirmation

4. Delete Account / Manage Accounts
   - Steps: open Customers/Accounts list → select account → delete or manage
   - Expected: Account removed or updated

## Notes

- Before automating, run these manual tests and record any unexpected behavior in the bug tracker.
- Update test data (customer names, accounts) to match the lab environment.
