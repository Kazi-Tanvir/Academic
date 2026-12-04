package com.smartbank.accounts;

public class TransactionRecord {
    private final String type;
    private final double amount;
    private final double balance;

    public TransactionRecord(String type, double amount, double balance) {
        this.type = type;
        this.amount = amount;
        this.balance = balance;
    }


    public String history() {
        return  type+ " : " + amount + " : " + balance ;
    }
}