package com.smartbank.application;

import com.smartbank.specialaccounts.SavingsAccount;

public class AccountTest {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount(100000);
        savings.displayInterest();
        // Error Code: java: method getBalance in class com.smartbank.account.Account cannot be applied to given types;
        //  required: int
        //  found:    no arguments
        //  reason: actual and formal argument lists differ in length
    }
}


// test until 3rd step
//import com.smartbank.account.Account;
//public static void main(String[] args) {
//    Account account =
//            new Account("SB1001", "Maryam", 75000, 2468);
//
//    //account.verifAccount(); // verifyAccount er access type default baire theke access kora jay na but same package e usable
//    // Error Code : java: cannot find symbol
//    //  symbol:   method verifAccount()
//    //  location: variable account of type com.smartbank.account.Account
//
//    System.out.println(account.getAccountHolder()); // Allowed
//    // System.out.println(account.balance);            // Compilation error
//    // Error Code : java: balance has private access in com.smartbank.account.Account
//}