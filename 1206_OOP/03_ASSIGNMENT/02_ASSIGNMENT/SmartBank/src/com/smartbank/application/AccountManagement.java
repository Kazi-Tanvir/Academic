package com.smartbank.application;

import com.smartbank.accounts.AccountService;
import com.smartbank.savings.SavingsAccount;

import java.util.Scanner;

public class AccountManagement {
    static Scanner scanner = new Scanner(System.in);

    static SavingsAccount findAccount(SavingsAccount[] accounts, int count, String accountNumber) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNumber().equals(accountNumber)) {
                return accounts[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        SavingsAccount[] accounts = new SavingsAccount[20];
        int accountCount = 0;


        while (true) {
            System.out.println("\n1. Create new account");
            System.out.println("2. Continue to banking menu");
            System.out.print("Enter your choice: ");
            int setupChoice = scanner.nextInt();
            scanner.nextLine();

            if (setupChoice == 1) {
                if (accountCount >= accounts.length) {
                    System.out.println("Error: Account storage is full.");
                    continue;
                }
                System.out.print("Account number: ");
                String accNum = scanner.nextLine();
                if (findAccount(accounts, accountCount, accNum) != null) {
                    System.out.println("Error: Account number already exists.");
                    continue;
                }
                System.out.print("Account holder name: ");
                String name = scanner.nextLine();
                System.out.print("Gender: ");
                String gender = scanner.nextLine();
                System.out.print("Starting deposit: ");
                double deposit = scanner.nextDouble();
                System.out.print("Set 4-digit PIN: ");
                int pin = scanner.nextInt();
                scanner.nextLine();

                accounts[accountCount] = new SavingsAccount(accNum, name, gender, deposit, pin, 5.0);
                accountCount++;
                System.out.println("Account created successfully.");
            } else if (setupChoice == 2) {
                if (accountCount == 0) {
                    System.out.println("Error: No accounts found. Please create an account first.");
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid choice.");
            }
        }

        AccountService service = new AccountService();
        for (int i = 0; i < accountCount; i++) {
            service.performInternalCheck(accounts[i]);
        }

        int choice = -1;
        while (choice != 0) {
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
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) {
                break;
            }
            if (choice < 1 || choice > 8) {
                System.out.println("Invalid choice.");
                continue;
            }

            System.out.print("Enter account number: ");
            String accNum = scanner.nextLine();
            SavingsAccount current = findAccount(accounts, accountCount, accNum);
            if (current == null) {
                System.out.println("Error: Account not found.");
                continue;
            }

            int pin = 0;
            if (choice != 8) {
                System.out.print("Enter PIN: ");
                pin = scanner.nextInt();
            }

            switch (choice) {
                case 1: {
                    System.out.print("Enter amount to deposit: ");
                    double amount = scanner.nextDouble();
                    current.deposit(amount, pin);
                    break;
                }
                case 2: {
                    System.out.print("Enter amount to withdraw: ");
                    double amount = scanner.nextDouble();
                    current.withdraw(amount, pin);
                    break;
                }
                case 3: {
                    scanner.nextLine();
                    System.out.print("Enter receiver account number: ");
                    String recvNum = scanner.nextLine();
                    SavingsAccount receiver = findAccount(accounts, accountCount, recvNum);
                    System.out.print("Enter amount to transfer: ");
                    double amount = scanner.nextDouble();
                    current.transfer(receiver, amount, pin);
                    break;
                }
                case 4: {
                    double bal = current.getBalance(pin);
                    if (bal >= 0) {
                        System.out.println("Balance: " + bal);
                    }
                    break;
                }
                case 5: {
                    System.out.println(current.getAccountSummary(pin));
                    break;
                }
                case 6: {
                    System.out.print("Enter new PIN: ");
                    int newPin = scanner.nextInt();
                    current.changePin(pin, newPin);
                    break;
                }
                case 7: {
                    current.printMiniStatement(pin);
                    break;
                }
                case 8: {
                    current.showAnnualInterest();
                    break;
                }
            }
        }
        scanner.close();
    }
}
