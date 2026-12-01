package com.smartbank.account;

public class AccountService {
    public void processAccount(){
        Account account = new Account("SB1002", "Maryam", 75000, 2468);

        account.verifyAccount();
        System.out.println("Account processing completed.");
    }
}
