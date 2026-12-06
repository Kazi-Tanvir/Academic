package com.smartbank.accounts;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Central blueprint for every bank account.
 *
 * Access modifiers used here:
 *   private   - accountNumber, accountHolderName, gender, balance,
 *               transactionLimit, pin, history, helper methods
 *   default   - verifyInternalAccount(), internalReference()  (same package only)
 *   protected - annualInterestRate, readHolderName(), readBalance(), isPinCorrect()
 *   public    - constructor and the controlled banking operations
 *
 * PIN POLICY (account opening): a PIN must be a four-digit number, 1000-9999.
 * An invalid PIN is REJECTED: the constructor throws IllegalArgumentException,
 * so no account is ever created with a weak or undefined PIN. The same applies
 * to a blank account number or holder name. (Leading-zero PINs such as 0123
 * cannot be represented by an int, so they are not supported.)
 *
 * LAB NOTE: storing a PIN as a plain int is only a programming exercise. A real
 * bank would never store a PIN like this (it would use salted hashing, lockouts,
 * hardware security modules, etc.).
 */
public class BankAccount {

    // ----- constants -----
    public static final double MIN_OPENING_DEPOSIT = 100.0;
    public static final double MAX_DEPOSIT = 20000.0;
    /** Returned by getBalance() when authentication fails. */
    public static final double BALANCE_UNAVAILABLE = -1.0;

    private static final double FEMALE_LIMIT = 5000.0;
    private static final double DEFAULT_LIMIT = 4500.0;
    private static final int MAX_STATEMENT_ROWS = 10;

    // ----- fields -----
    private final String accountNumber;
    private final String accountHolderName;
    private final String gender;
    private double balance;
    private final double transactionLimit;
    private int pin;
    protected double annualInterestRate;
    private final List<TransactionRecord> history = new ArrayList<>();

    // ----- constructor -----
    public BankAccount(String accountNumber, String accountHolderName, String gender,
                       double startingDeposit, int pin, double annualInterestRate) {

        if (isBlank(accountNumber)) {
            throw new IllegalArgumentException("Account number must not be blank.");
        }
        if (isBlank(accountHolderName)) {
            throw new IllegalArgumentException("Account holder name must not be blank.");
        }
        if (!isValidPinFormat(pin)) {
            throw new IllegalArgumentException("PIN must be a four-digit number (1000-9999).");
        }
        if (Double.isNaN(annualInterestRate) || Double.isInfinite(annualInterestRate)
                || annualInterestRate < 0) {
            throw new IllegalArgumentException("Annual interest rate must be 0 or greater.");
        }

        this.accountNumber = accountNumber.trim();
        this.accountHolderName = accountHolderName.trim();
        this.gender = isBlank(gender) ? "Not specified" : gender.trim();
        this.pin = pin;
        this.annualInterestRate = annualInterestRate;

        // Female (any letter case) -> 5000.0, every other value -> 4500.0
        this.transactionLimit = this.gender.equalsIgnoreCase("Female") ? FEMALE_LIMIT : DEFAULT_LIMIT;

        // Opening-deposit rule: the account is ALWAYS created, but the balance is
        // only credited when the minimum opening deposit is met.
        if (isFiniteNumber(startingDeposit) && startingDeposit >= MIN_OPENING_DEPOSIT) {
            this.balance = startingDeposit;
            addRecord("OPENING DEPOSIT", startingDeposit, "Account opened");
        } else {
            this.balance = 0.0;
            System.out.println("[WARNING] Account " + this.accountNumber
                    + ": minimum opening deposit of " + money(MIN_OPENING_DEPOSIT)
                    + " was not met. Account created with balance 0.0.");
        }

        System.out.println("[ACCOUNT CREATED] " + this.accountNumber + " | "
                + this.accountHolderName + " | " + this.gender
                + " | Transaction limit: " + money(this.transactionLimit));
    }

    // =====================================================================
    //  PUBLIC OPERATIONS (all require the PIN)
    // =====================================================================

    /** Authenticated, read-only summary. Never contains the PIN. */
    public String getAccountSummary(int enteredPin) {
        if (!authenticate(enteredPin, "Account summary")) {
            return "Access denied: authentication failed.";
        }
        return String.format(Locale.US,
                "------ ACCOUNT SUMMARY ------%n"
              + "Account Number    : %s%n"
              + "Account Holder    : %s%n"
              + "Gender            : %s%n"
              + "Balance           : %,.1f%n"
              + "Transaction Limit : %,.1f%n"
              + "-----------------------------",
                accountNumber, accountHolderName, gender, balance, transactionLimit);
    }

    /** Returns only the balance (BALANCE_UNAVAILABLE if the PIN is wrong). Does not modify anything. */
    public double getBalance(int enteredPin) {
        if (!authenticate(enteredPin, "Balance inquiry")) {
            return BALANCE_UNAVAILABLE;
        }
        return balance;
    }

    public boolean deposit(double amount, int enteredPin) {
        if (!authenticate(enteredPin, "Deposit")) {
            return false;
        }
        if (!isPositiveAmount(amount)) {
            decline("Deposit", "invalid amount. The amount must be greater than 0.0.");
            return false;
        }
        if (amount > MAX_DEPOSIT) {
            decline("Deposit", "amount " + money(amount) + " exceeds the single-deposit maximum of "
                    + money(MAX_DEPOSIT) + ".");
            return false;
        }
        balance += amount;
        addRecord("DEPOSIT", amount, "Deposit");
        System.out.println("[SUCCESS] Deposited " + money(amount) + " into account " + accountNumber
                + ". New balance: " + money(balance));
        return true;
    }

    public boolean withdraw(double amount, int enteredPin) {
        if (!authenticate(enteredPin, "Withdrawal")) {
            return false;
        }
        if (!isPositiveAmount(amount)) {
            decline("Withdrawal", "invalid amount. The amount must be greater than 0.0.");
            return false;
        }
        if (amount > transactionLimit) {
            decline("Withdrawal", "amount " + money(amount) + " exceeds the single-transaction limit of "
                    + money(transactionLimit) + ".");
            return false;
        }
        if (amount > balance) {
            decline("Withdrawal", "insufficient funds. Available balance is " + money(balance) + ".");
            return false;
        }
        balance -= amount;
        addRecord("WITHDRAWAL", amount, "Withdrawal");
        System.out.println("[SUCCESS] Withdrew " + money(amount) + " from account " + accountNumber
                + ". New balance: " + money(balance));
        return true;
    }

    /**
     * Transfers money to another account. The SENDER's PIN authorises the transfer;
     * the receiver's PIN is never requested. All checks run before any balance changes,
     * so a declined transfer leaves both accounts untouched.
     */
    public boolean transfer(BankAccount receiver, double amount, int enteredPin) {
        if (!authenticate(enteredPin, "Transfer")) {
            return false;
        }
        if (receiver == null) {
            decline("Transfer", "receiver account does not exist (null).");
            return false;
        }
        if (receiver == this || receiver.accountNumber.equals(this.accountNumber)) {
            decline("Transfer", "sender and receiver cannot be the same account.");
            return false;
        }
        if (!isPositiveAmount(amount)) {
            decline("Transfer", "invalid amount. The amount must be greater than 0.0.");
            return false;
        }
        if (amount > transactionLimit) {
            decline("Transfer", "amount " + money(amount) + " exceeds the single-transaction limit of "
                    + money(transactionLimit) + ".");
            return false;
        }
        if (amount > balance) {
            decline("Transfer", "insufficient funds. Available balance is " + money(balance) + ".");
            return false;
        }

        // All rules passed: debit sender, credit receiver with exactly the same amount.
        this.balance -= amount;
        receiver.balance += amount;   // allowed: same class, so private access is legal

        this.addRecord("TRANSFER OUT", amount, "To account " + receiver.accountNumber);
        receiver.addRecord("TRANSFER IN", amount, "From account " + this.accountNumber);

        System.out.println("[SUCCESS] Transferred " + money(amount) + " from account " + accountNumber
                + " to account " + receiver.accountNumber + ".");
        return true;
    }

    public boolean changePin(int oldPin, int newPin) {
        if (!authenticate(oldPin, "PIN change")) {
            return false;
        }
        if (!isValidPinFormat(newPin)) {
            decline("PIN change", "the new PIN must be a four-digit number (1000-9999).");
            return false;
        }
        if (newPin == pin) {
            decline("PIN change", "the new PIN must be different from the current PIN.");
            return false;
        }
        pin = newPin;
        System.out.println("[SUCCESS] PIN changed for account " + accountNumber + ".");
        return true;
    }

    public void printMiniStatement(int enteredPin) {
        if (!authenticate(enteredPin, "Mini statement")) {
            return;
        }
        System.out.println("------ MINI STATEMENT: " + accountNumber + " (" + accountHolderName + ") ------");
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            int start = Math.max(0, history.size() - MAX_STATEMENT_ROWS);
            for (int i = start; i < history.size(); i++) {
                System.out.println(history.get(i));
            }
        }
        System.out.println("------------------------------------------------------------");
    }

    // =====================================================================
    //  PUBLIC HELPERS (expose no sensitive data)
    // =====================================================================

    /** Lets the driver locate an account without a getter for the number. */
    public boolean hasAccountNumber(String number) {
        return number != null && accountNumber.equals(number.trim());
    }

    /** Format check only; says nothing about any stored PIN. */
    public static boolean isValidPinFormat(int candidate) {
        return candidate >= 1000 && candidate <= 9999;
    }

    // =====================================================================
    //  DEFAULT (package-private) ACCESS: visible only inside com.smartbank.accounts
    // =====================================================================

    /** Internal integrity check used by AccountService. */
    boolean verifyInternalAccount() {
        return !isBlank(accountNumber) && !isBlank(accountHolderName)
                && balance >= 0.0 && transactionLimit > 0.0;
    }

    /** Internal label used by AccountService in its log lines. */
    String internalReference() {
        return accountNumber + " - " + accountHolderName;
    }

    // =====================================================================
    //  PROTECTED ACCESS: for subclasses (e.g. SavingsAccount in another package)
    // =====================================================================

    protected String readHolderName() {
        return accountHolderName;
    }

    protected double readBalance() {
        return balance;
    }

    /** Silent PIN check for subclasses. The PIN itself is never returned. */
    protected boolean isPinCorrect(int enteredPin) {
        return enteredPin == pin;
    }

    // =====================================================================
    //  PRIVATE HELPERS
    // =====================================================================

    private boolean authenticate(int enteredPin, String operation) {
        if (enteredPin != pin) {
            System.out.println("[AUTHENTICATION FAILED] Incorrect PIN for account " + accountNumber
                    + ". " + operation + " cancelled.");
            return false;
        }
        return true;
    }

    private void decline(String operation, String reason) {
        System.out.println("[DECLINED] " + operation + " on account " + accountNumber + ": " + reason);
    }

    private void addRecord(String type, double amount, String details) {
        history.add(new TransactionRecord(type, amount, balance, details));
    }

    private static boolean isPositiveAmount(double amount) {
        return isFiniteNumber(amount) && amount > 0.0;
    }

    private static boolean isFiniteNumber(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }

    private static boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }

    private static String money(double value) {
        return String.format(Locale.US, "%,.1f", value);
    }
}
