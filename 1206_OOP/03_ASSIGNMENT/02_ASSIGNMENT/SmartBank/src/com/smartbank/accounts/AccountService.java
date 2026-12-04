package com.smartbank.accounts;

public class AccountService {
    public void performInternalCheck(BankAccount account) {
        if (account == null) {
            System.out.println("Error: no account found");
        } else {
            System.out.println("Account found: " + account.getInternalInfo());
        }
    }
}
