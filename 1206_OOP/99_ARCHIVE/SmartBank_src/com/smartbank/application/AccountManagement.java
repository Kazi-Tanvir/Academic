package com.smartbank.application;

import com.smartbank.accounts.AccountService;
import com.smartbank.accounts.BankAccount;
import com.smartbank.savings.SavingsAccount;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Console application for Bangladesh Smart Bank.
 *
 * This class never touches account data directly. Every operation goes through
 * the public methods of BankAccount / SavingsAccount, and the default-access check
 * goes through the public AccountService.
 */
public class AccountManagement {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<BankAccount> accounts = new ArrayList<>();
    private static final AccountService service = new AccountService();

    public static void main(String[] args) {
        try {
            run();
        } catch (NoSuchElementException e) {
            System.out.println("\nInput ended. Goodbye.");
        }
    }

    private static void run() {
        System.out.println("========== BANGLADESH SMART BANK ==========");
        System.out.println("Account creation (required demo data shown in brackets)");

        int[] pin = new int[1];

        System.out.println("\n--- Account 1 [1001, Maryam Saeed, Female, 10000.0] ---");
        BankAccount maryam = createAccount(false, pin);
        int pinMaryam = pin[0];

        System.out.println("\n--- Account 2 [1002, Khaled, Male, 50000.0] (use a different PIN) ---");
        BankAccount khaled = createAccount(false, pin);
        int pinKhaled = pin[0];

        System.out.println("\n--- Account 3: SAVINGS account for the interest demo [e.g. 1003, any customer] ---");
        SavingsAccount saver = (SavingsAccount) createAccount(true, pin);
        int pinSaver = pin[0];

        System.out.print("\nRun the automatic demonstration (required sequence, rejected transactions, "
                + "access demos)? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            runRequiredSequence(maryam, pinMaryam, khaled, pinKhaled);
            runRejectionDemo(maryam, pinMaryam, khaled, pinKhaled);
            runAccessDemos(maryam, saver, pinSaver);
        }

        runMenu();
    }

    // ------------------------------------------------------------------
    //  Account creation from console input
    // ------------------------------------------------------------------

    private static BankAccount createAccount(boolean savings, int[] pinOut) {
        String number = readNonBlank("Account number: ");
        String name = readNonBlank("Account holder name: ");
        System.out.print("Gender: ");
        String gender = scanner.nextLine().trim();
        double deposit = readDouble("Opening deposit: ");
        int pin = readPin("Set a four-digit PIN (1000-9999): ");
        double rate = readDouble("Annual interest rate (%): ");
        pinOut[0] = pin;

        BankAccount account = savings
                ? new SavingsAccount(number, name, gender, deposit, pin, rate)
                : new BankAccount(number, name, gender, deposit, pin, rate);
        accounts.add(account);
        return account;
    }

    // ------------------------------------------------------------------
    //  Automatic demonstrations
    // ------------------------------------------------------------------

    private static void runRequiredSequence(BankAccount maryam, int pM, BankAccount khaled, int pK) {
        banner("STEP 1: ACCOUNT SUMMARIES (after PIN authentication)");
        System.out.println(maryam.getAccountSummary(pM));
        System.out.println(khaled.getAccountSummary(pK));

        banner("STEP 2: DEPOSIT 3,500.0 INTO MARYAM'S ACCOUNT");
        maryam.deposit(3500.0, pM);

        banner("STEP 3: WITHDRAW 1,500.0 FROM MARYAM'S ACCOUNT");
        maryam.withdraw(1500.0, pM);

        banner("STEP 4: TRANSFER 2,000.0 FROM MARYAM TO KHALED");
        maryam.transfer(khaled, 2000.0, pM);

        banner("STEP 5: FINAL BALANCES (authenticated inquiries)");
        showBalance("Maryam Saeed", maryam, pM);
        showBalance("Khaled", khaled, pK);

        banner("STEP 6: MINI STATEMENTS");
        maryam.printMiniStatement(pM);
        khaled.printMiniStatement(pK);
    }

    private static void runRejectionDemo(BankAccount maryam, int pM, BankAccount khaled, int pK) {
        banner("REJECTED TRANSACTIONS (balances must not change)");

        double mBefore = maryam.getBalance(pM);
        double kBefore = khaled.getBalance(pK);

        // A throw-away low-balance account (test PIN 1234) to show insufficient funds.
        BankAccount poor = new BankAccount("9999", "Test Customer", "Male", 100.0, 1234, 0.0);
        double pBefore = poor.getBalance(1234);

        int wrong = (pM == 1111) ? 2222 : 1111;

        System.out.println("\n-- Incorrect PIN --");
        maryam.deposit(100.0, wrong);
        maryam.withdraw(100.0, wrong);
        maryam.transfer(khaled, 100.0, wrong);
        maryam.getBalance(wrong);
        System.out.println(maryam.getAccountSummary(wrong));
        maryam.changePin(wrong, 4321);
        maryam.printMiniStatement(wrong);

        System.out.println("\n-- Invalid amounts (zero / negative) --");
        maryam.deposit(0.0, pM);
        maryam.deposit(-50.0, pM);
        maryam.withdraw(-10.0, pM);
        maryam.transfer(khaled, 0.0, pM);

        System.out.println("\n-- Deposit above 20,000.0 --");
        maryam.deposit(25000.0, pM);

        System.out.println("\n-- Withdrawal / transfer above the transaction limit --");
        maryam.withdraw(6000.0, pM);          // Maryam's limit is 5,000.0
        khaled.withdraw(4600.0, pK);          // Khaled's limit is 4,500.0
        maryam.transfer(khaled, 5500.0, pM);
        khaled.transfer(maryam, 4600.0, pK);

        System.out.println("\n-- Insufficient funds --");
        poor.withdraw(500.0, 1234);
        poor.transfer(khaled, 500.0, 1234);

        System.out.println("\n-- Invalid receivers --");
        maryam.transfer(null, 100.0, pM);
        maryam.transfer(maryam, 100.0, pM);

        System.out.println("\n-- Balances after all failed attempts --");
        double mAfter = maryam.getBalance(pM);
        double kAfter = khaled.getBalance(pK);
        double pAfter = poor.getBalance(1234);
        System.out.println(String.format(Locale.US, "Maryam : %,.1f -> %,.1f", mBefore, mAfter));
        System.out.println(String.format(Locale.US, "Khaled : %,.1f -> %,.1f", kBefore, kAfter));
        System.out.println(String.format(Locale.US, "Test   : %,.1f -> %,.1f", pBefore, pAfter));
        boolean unchanged = mBefore == mAfter && kBefore == kAfter && pBefore == pAfter;
        System.out.println(unchanged ? "RESULT: no balance changed. Failed transactions had no effect."
                                     : "RESULT: ERROR - a balance changed!");
    }

    private static void runAccessDemos(BankAccount maryam, SavingsAccount saver, int pSaver) {
        banner("DEFAULT ACCESS: AccountService (same package as BankAccount)");
        service.performInternalCheck(maryam);

        banner("PROTECTED ACCESS: SavingsAccount (different package, via inheritance)");
        saver.showAnnualInterest(pSaver);
    }

    // ------------------------------------------------------------------
    //  Menu-driven interaction
    // ------------------------------------------------------------------

    private static void runMenu() {
        while (true) {
            System.out.println("\n========== BANGLADESH SMART BANK ==========");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer funds");
            System.out.println("4. Check balance");
            System.out.println("5. View account summary");
            System.out.println("6. Change PIN");
            System.out.println("7. View mini statement");
            System.out.println("8. Show savings interest");
            System.out.println("0. Exit");
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> {
                    BankAccount a = askAccount("Account number: ");
                    if (a != null) {
                        int pin = readInt("PIN: ");
                        a.deposit(readDouble("Amount: "), pin);
                    }
                }
                case 2 -> {
                    BankAccount a = askAccount("Account number: ");
                    if (a != null) {
                        int pin = readInt("PIN: ");
                        a.withdraw(readDouble("Amount: "), pin);
                    }
                }
                case 3 -> {
                    BankAccount sender = askAccount("Sender account number: ");
                    if (sender != null) {
                        int pin = readInt("Sender PIN: ");
                        BankAccount receiver = askAccount("Receiver account number: ");
                        if (receiver != null) {
                            sender.transfer(receiver, readDouble("Amount: "), pin);
                        }
                    }
                }
                case 4 -> {
                    BankAccount a = askAccount("Account number: ");
                    if (a != null) {
                        double balance = a.getBalance(readInt("PIN: "));
                        if (balance != BankAccount.BALANCE_UNAVAILABLE) {
                            System.out.println(String.format(Locale.US, "Balance: %,.1f", balance));
                        }
                    }
                }
                case 5 -> {
                    BankAccount a = askAccount("Account number: ");
                    if (a != null) {
                        System.out.println(a.getAccountSummary(readInt("PIN: ")));
                    }
                }
                case 6 -> {
                    BankAccount a = askAccount("Account number: ");
                    if (a != null) {
                        int oldPin = readInt("Current PIN: ");
                        int newPin = readInt("New four-digit PIN: ");
                        a.changePin(oldPin, newPin);
                    }
                }
                case 7 -> {
                    BankAccount a = askAccount("Account number: ");
                    if (a != null) {
                        a.printMiniStatement(readInt("PIN: "));
                    }
                }
                case 8 -> {
                    BankAccount a = askAccount("Account number: ");
                    if (a instanceof SavingsAccount s) {
                        s.showAnnualInterest(readInt("PIN: "));
                    } else if (a != null) {
                        System.out.println("[INFO] That account is not a savings account.");
                    }
                }
                case 0 -> {
                    System.out.println("Thank you for banking with Bangladesh Smart Bank. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please enter a number from 0 to 8.");
            }
        }
    }

    // ------------------------------------------------------------------
    //  Input helpers
    // ------------------------------------------------------------------

    private static BankAccount askAccount(String prompt) {
        System.out.print(prompt);
        String number = scanner.nextLine().trim();
        for (BankAccount account : accounts) {
            if (account.hasAccountNumber(number)) {
                return account;
            }
        }
        System.out.println("[ERROR] No account found with number " + number + ".");
        return null;
    }

    private static String readNonBlank(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("This value must not be blank.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", ""));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static int readPin(String prompt) {
        while (true) {
            int pin = readInt(prompt);
            if (BankAccount.isValidPinFormat(pin)) {
                return pin;
            }
            System.out.println("A PIN must be exactly four digits (1000-9999).");
        }
    }

    private static void showBalance(String label, BankAccount account, int pin) {
        double balance = account.getBalance(pin);
        System.out.println(String.format(Locale.US, "%s balance: %,.1f", label, balance));
    }

    private static void banner(String text) {
        System.out.println("\n=== " + text + " ===");
    }
}
