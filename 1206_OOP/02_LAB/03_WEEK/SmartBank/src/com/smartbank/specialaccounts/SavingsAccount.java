package com.smartbank.specialaccounts;

import com.smartbank.account.Account;

public class SavingsAccount extends Account {
    public SavingsAccount(double balance){
        super(balance);
    }

    public void displayInterest(){
        double interest = calculateInterest(5);

        System.out.println("Account Balance: " + getBalance());
        System.out.println("Annual Interest: " + interest);
    }
}
