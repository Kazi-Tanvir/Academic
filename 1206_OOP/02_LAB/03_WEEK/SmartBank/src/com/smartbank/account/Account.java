package com.smartbank.account;

public class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private int pin;

    public Account(String accountNumber, String accountHolder,
                   double balance, int pin) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.pin = pin;
    }

    public Account(double balance) {
        this.balance = balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance(int enteredPin) {
        if (enteredPin == pin) {
            return balance;
        }

        System.out.println("Invalid PIN!");
        return -1;
    }
    public double getBalance() {
        return balance;
    }

    public void changePin(int oldPin, int newPin) {
        if (oldPin == pin && newPin >= 1000 && newPin <= 9999) {
            pin = newPin;
            System.out.println("PIN changed successfully.");
        } else {
            System.out.println("Invalid PIN or new PIN.");
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    void verifyAccount() {
        System.out.println("Account verification completed.");
    }

    protected double calculateInterest(double rate) {
        return balance * rate / 100;
    }

}
