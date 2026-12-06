package com.smartbank.application;
// ami kori nai 
import com.smartbank.accounts.AccountService;
import com.smartbank.accounts.BankAccount;
import com.smartbank.savings.SavingsAccount;

public class AccessModifierTest {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("1001", "Maryam Saeed", "Female", 10000.0, 1234, 5.0);
        SavingsAccount savings = new SavingsAccount("1002", "Khaled", "Male", 50000.0, 5678, 5.0);
        AccountService service = new AccountService();

        // 1. PUBLIC ACCESS 
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolderName());
        account.deposit(500.0, 1234);
        service.performInternalCheck(account);
        System.out.println("Calculated Interest: " + savings.calculateAnnualInterest());

        // 2. PRIVATE ACCESS 
        // compilation error: "balance has private access in BankAccount"
        // account.balance = 99999.0;

        // compilation error: "pin has private access in BankAccount"
        // System.out.println(account.pin);

        // compilation error: "transactionLimit has private access in BankAccount"
        // account.transactionLimit = 50000.0;

        // 3. DEFAULT
        // compilation error: "getInternalInfo() is not public in BankAccount; cannot be accessed from outside package"
        // System.out.println(account.getInternalInfo());

        // 4. PROTECTED ACCESS 
        // compilation error: "annualInterestRate has protected access in BankAccount"
        // System.out.println(account.annualInterestRate);
        // System.out.println(savings.annualInterestRate);

        // compilation error: "getBalance() has protected access in BankAccount"
        // System.out.println(account.getBalance());
    }
}