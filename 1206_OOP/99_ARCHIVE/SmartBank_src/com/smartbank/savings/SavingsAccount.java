package com.smartbank.savings;

import com.smartbank.accounts.BankAccount;
import java.util.Locale;

/**
 * A specialised account in a DIFFERENT package from BankAccount.
 *
 * Through inheritance it may use BankAccount's protected members:
 *   - the protected field annualInterestRate
 *   - the protected methods readHolderName(), readBalance(), isPinCorrect()
 * It can NOT touch the private fields (balance, pin, ...) or the default-access
 * methods, because it is outside com.smartbank.accounts.
 */
public class SavingsAccount extends BankAccount {

    public SavingsAccount(String accountNumber, String accountHolderName, String gender,
                          double startingDeposit, int pin, double annualInterestRate) {
        super(accountNumber, accountHolderName, gender, startingDeposit, pin, annualInterestRate);
    }

    /** Annual interest = balance x rate / 100, using the inherited protected members. */
    protected double calculateAnnualInterest() {
        return readBalance() * annualInterestRate / 100.0;
    }

    /**
     * Required method. Displays holder name, balance, rate and interest.
     * NOTE: this no-argument version does not ask for a PIN, so callers should
     * authenticate first. The menu uses the PIN-protected overload below.
     */
    public void showAnnualInterest() {
        System.out.println("------ SAVINGS INTEREST ------");
        System.out.println("Account Holder : " + readHolderName());
        System.out.println(String.format(Locale.US, "Current Balance: %,.1f", readBalance()));
        System.out.println(String.format(Locale.US, "Interest Rate   : %.2f%%", annualInterestRate));
        System.out.println(String.format(Locale.US, "Annual Interest : %,.2f", calculateAnnualInterest()));
        System.out.println("------------------------------");
    }

    /** PIN-protected overload: authenticates, then shows the interest. */
    public void showAnnualInterest(int enteredPin) {
        if (!isPinCorrect(enteredPin)) {
            System.out.println("[AUTHENTICATION FAILED] Incorrect PIN. Interest display cancelled.");
            return;
        }
        showAnnualInterest();
    }
}
