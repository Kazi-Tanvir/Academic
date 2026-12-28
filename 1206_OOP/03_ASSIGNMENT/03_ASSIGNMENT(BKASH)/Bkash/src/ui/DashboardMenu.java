package ui;

import model.*;
import service.*;
import operation.*;

import java.util.Scanner;

public class DashboardMenu {
    private final Scanner scanner;
    private final UserRepository repository;
    private final StatementService statements = new StatementService();

    public DashboardMenu(Scanner scanner, UserRepository repository) {
        this.scanner = scanner;
        this.repository = repository;
    }

    private String ask(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }

    private TransactionType choose(TransactionType... types) {
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i]);
        }
        int choice = Integer.parseInt(ask("Choice"));
        if (choice < 1 || choice > types.length) {
            throw new IllegalArgumentException("Failed: Invalid choice.");
        }
        return types[choice - 1];
    }

    public void start(Account account) {
        while (true) {
            System.out.println("\n1. Balance  2. Send  3. Add  4. Payment"
                    + "\n5. Statements  6. Change PIN  0. Logout");
            try {
                switch (ask("Choice")) {
                    case "1" -> System.out.println("Balance: " + account.getBalance());
                    case "2" -> send(account);
                    case "3" -> add(account);
                    case "4" -> pay(account);
                    case "5" -> statements.show(account);
                    case "6" -> {
                        account.getOwner().changePin(ask("Old PIN"), ask("New PIN"));
                        System.out.println("PIN changed.");
                    }
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void send(Account account) throws Exception {
        TransactionType type = choose(TransactionType.SEND_MONEY,
                TransactionType.CASH_OUT, TransactionType.BKASH_TO_BANK);
        String detail = ask(type.getPrompt());
        Account receiver = type == TransactionType.BKASH_TO_BANK
                ? null : repository.findByPhone(detail);
        double amount = Double.parseDouble(ask("Amount"));
        new SendTransaction(account, type, amount, detail, receiver).execute(ask("PIN"));
    }

    private void add(Account account) throws Exception {
        TransactionType type = choose(TransactionType.ADD_MONEY,
                TransactionType.CASH_IN);
        String detail = ask(type.getPrompt());
        Account agent = type == TransactionType.CASH_IN
                ? repository.findByPhone(detail) : null;
        double amount = Double.parseDouble(ask("Amount"));
        new AddTransaction(account, type, amount, detail, agent).execute(ask("PIN"));
    }

    private void pay(Account account) throws Exception {
        TransactionType type = choose(TransactionType.MOBILE_RECHARGE,
                TransactionType.MERCHANT_PAYMENT, TransactionType.PAY_BILL,
                TransactionType.EDUCATION_FEE);
        String detail = ask(type.getPrompt());
        double amount = Double.parseDouble(ask("Amount"));
        new Payment(account, type, amount, detail).execute(ask("PIN"));
    }
}