package com.smartbank.application;

import com.smartbank.savings.SavingsAccount;
import com.smartbank.accounts.AccountService;

import java.util.Scanner;

public class AccountManagement {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Set PIN for account 1 (4 digits): ");
        int pin1 = scanner.nextInt();
        System.out.print("Set PIN for account 2 (4 digits): ");
        int pin2 = scanner.nextInt();

        SavingsAccount account1 = new SavingsAccount("1001", "Maryam Saeed", "Female", 10000.0, pin1, 5.0);
        SavingsAccount account2 = new SavingsAccount("1002", "Khaled", "Male", 50000.0, pin2, 5.0);



        System.out.println(account1.getAccountSummary(pin1));
        System.out.println();
        System.out.println(account2.getAccountSummary(pin2));

        account1.deposit(3500.0, pin1);
        account1.withdraw(1500.0, pin1);
        account1.transfer(account2, 2000.0, pin1);

        System.out.println(account1.getBalance(pin1));
        System.out.println(account2.getBalance(pin2));

        account1.printMiniStatement(pin1);
        account2.printMiniStatement(pin2);

        AccountService service = new AccountService();
        service.performInternalCheck(account1);
        service.performInternalCheck(account2);

        System.out.println("\n===== REJECTED TRANSACTION TESTS =====");
        account1.deposit(-500.0, pin1);                         
        account1.deposit(25000.0, pin1);                        
        account1.withdraw(6000.0, pin1);                        
        account1.withdraw(12000.0, pin1);                      
        account1.transfer(account2, 6000.0, pin1);             
        account1.withdraw(500.0, pin1 == 9999 ? 1111 : 9999);   
        System.out.println("Balance check after failed transactions:");
        System.out.println(account1.getAccountHolderName()+ ": " + account1.getBalance(pin1));
        System.out.println(account2.getAccountHolderName()+ ": " + account2.getBalance(pin2));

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

            if (choice == 0) {
                break;
            }
            if (choice < 1 || choice > 8) {
                System.out.println("Invalid choice.");
                continue;
            }
            System.out.print("Enter PIN: ");
            int pin = scanner.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter amount to deposit: ");
                    double amount = scanner.nextDouble();
                    account1.deposit(amount, pin);
                    break;
                }
                case 2: {
                    System.out.print("Enter amount to withdraw: ");
                    double amount = scanner.nextDouble();
                    account1.withdraw(amount, pin);
                    break;
                }
                case 3: {
                    System.out.print("Enter amount to transfer: ");
                    double amount = scanner.nextDouble();
                    account1.transfer(account2, amount, pin);
                    break;
                }
                case 4: {
                    double bal = account1.getBalance(pin);
                    if(bal >= 0) System.out.println("Balance: " + bal);
                    break;
                }
                case 5: {
                    System.out.println(account1.getAccountSummary(pin));
                    break;
                }
                case 6: {
                    System.out.print("Enter new PIN: ");
                    int newPin = scanner.nextInt();
                    account1.changePin(pin, newPin);
                    break;
                }
                case 7: {
                    account1.printMiniStatement(pin);
                    break;
                }
                case 8: {
                    account1.showAnnualInterest();
                    break;
                }
            }
        }
        scanner.close();
    }
}
