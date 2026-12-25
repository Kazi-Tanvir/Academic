package model;

import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import util.Validator;

import java.util.List;
import java.util.ArrayList;

public class  Account {
    private static final double SIGN_UP_BONUS = 100.0;

    private final User owner;
    private double balance;
    private final List<Transaction> transactions;

    public Account(User owner){
        if (owner == null){
            throw new IllegalArgumentException("Failed : Owner is required.");
        }
        this.owner = owner;
        this.balance = SIGN_UP_BONUS;
        this.transactions = new ArrayList<>();
    }

    public User getOwner() {
        return owner;
    }
    public String getAccountNumber(){
        return owner.getPhoneNumber();
    }
    public double getBalance(){
        return balance;
    }


    public void credit(double amount) throws InvalidAmountException{
        if(!Validator.isPositiveAmount(amount)){
            throw new InvalidAmountException("Failed : Amount must be greater than 0.");
        }
        balance += amount;
    }

    public void debit(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if(!Validator.isPositiveAmount(amount)){
            throw new InvalidAmountException("Failed : Amount must be greater than 0.");
        }
        if (amount > balance){
            throw new InsufficientBalanceException("Failed : Insufficient balance.");
        }
        balance -= amount;
    }

    public void addTransactions(Transaction transaction){
        if (transaction != null){
            transactions.add(transaction);
        }
    }
    public List<Transaction> getTransactions(){
        return new ArrayList<>(transactions);
    }

    private int failedAttempts;
    public boolean isLocked() {
        return failedAttempts >= 3;
    }
    public void recordFailedAttempt() {
        failedAttempts++;
    }
    public void resetFailedAttempts() {
        failedAttempts = 0;
    }
    public int getAttemptsLeft() {
        return 3 - failedAttempts;
    }
}
