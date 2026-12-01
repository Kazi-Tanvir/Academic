package com.smartbank.application;

import com.smartbank.account.Account;

public class MobileBankingApp {
    public static void main(String[] args) {
        Account account = new Account(50000);
        account.deposit(10000);

        System.out.println(account.getBalance());
    }
}
