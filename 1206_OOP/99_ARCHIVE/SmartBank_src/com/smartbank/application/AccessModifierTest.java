package com.smartbank.application;

import com.smartbank.accounts.AccountService;
import com.smartbank.accounts.BankAccount;
import com.smartbank.savings.SavingsAccount;

/**
 * Demonstrates what each access modifier allows and forbids.
 *
 * Part 1 (runs): legal access through public methods, through AccountService
 *                (default access, same package) and through SavingsAccount
 *                (protected access, inheritance across packages).
 * Part 2 (comments): forbidden direct accesses. Remove the "//" in front of ONE
 *                line at a time, compile, and screenshot the error for your report.
 *                Put the comment back afterwards so the project compiles again.
 *
 * Note: this class is in com.smartbank.application, a different package from
 * BankAccount, and it does NOT extend BankAccount.
 */
public class AccessModifierTest {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("2001", "Test User", "Female", 1000.0, 4321, 3.0);
        SavingsAccount savings = new SavingsAccount("2002", "Test Saver", "Male", 2000.0, 5678, 5.0);
        AccountService service = new AccountService();

        System.out.println("\n--- PUBLIC access: allowed ---");
        System.out.println("Balance via public getBalance(pin): " + account.getBalance(4321));
        account.deposit(500.0, 4321);

        System.out.println("\n--- DEFAULT access: reached only through AccountService ---");
        service.performInternalCheck(account);

        System.out.println("\n--- PROTECTED access: reached only through the subclass ---");
        savings.showAnnualInterest(5678);

        System.out.println("\nNow uncomment the forbidden lines below, one at a time, and compile.");

        // ---------------- FORBIDDEN ACCESS ATTEMPTS ----------------

        // 1) private field, read directly:
        // System.out.println(account.balance);
        //    javac: error: balance has private access in BankAccount

        // 2) private field, modified directly:
        // account.balance = 1_000_000.0;
        //    javac: error: balance has private access in BankAccount

        // 3) private PIN, read directly:
        // System.out.println(account.pin);
        //    javac: error: pin has private access in BankAccount

        // 4) private transaction limit, modified directly:
        // account.transactionLimit = 99999.0;
        //    javac: error: transactionLimit has private access in BankAccount

        // 5) protected field, from a non-subclass in another package:
        // System.out.println(account.annualInterestRate);
        //    javac: error: annualInterestRate has protected access in BankAccount

        // 6) default (package-private) method, from another package:
        // account.verifyInternalAccount();
        //    javac: error: verifyInternalAccount() is not public in BankAccount;
        //           cannot be accessed from outside package

        // 7) private helper method:
        // account.authenticate(4321, "test");
        //    javac: error: authenticate(int,String) has private access in BankAccount
    }
}
