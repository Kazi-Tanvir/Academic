package com.smartbank.accounts;

public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private String gender;
    private double balance;
    private double transactionLimit;
    private int pin;
    protected double annualInterestRate;

    public BankAccount(String accountNumber, String accountHolderName, String gender, double startingDeposit, int pin, double annualInterestRate){
        if (startingDeposit >= 100.0) {
            this.balance = startingDeposit;
        } else{
            System.out.println("Warning : minimum starting deposit should be $100. Starting balance set to $0.00 ");
            this.balance = 0.00;
        }

        this.gender = gender;

        if (gender.equalsIgnoreCase("Female")) {
            this.transactionLimit = 5000.0;
        } else {
            this.transactionLimit = 4500.0;
        }

        if (pin >= 1000 && pin <= 9999) {
            this.pin = pin;
        } else{
            System.out.println("Warning: pin must be a 4 digit number");
            System.out.println("Defaulting pin to 1000")
            this.pin = 1000;
        }

        this.accountHolderName = accountHolderName;
        if (accountNumber == null || accountNumber.isBlank()) {
            System.out.println("Warning: account number cannot be blank");
        }

        this.accountNumber = accountNumber;
        if (accountHolderName == null || accountHolderName.isBlank()) {
            System.out.println("Warning: account holder name cannot be blank");
        }

        this.annualInterestRate = annualInterestRate;
    }

    private TransactionRecord[] history = new TransactionRecord[50];
    private int recordCount = 0;



    private void addRecord(String type, double amount) {
        if(recordCount <50){
            history[recordCount] = new TransactionRecord(type, amount, balance);
            recordCount++;
        } 
    }

    public String getAccountSummary(int enteredPin) {
        if (enteredPin == pin) {
            return "------- ACCOUNT SUMMARY -------\n"
                    + "Account Number      : " + accountNumber + "\n"
                    + "Account Holder Name : " + accountHolderName + "\n"
                    + "Gender              : " + gender + "\n"
                    + "Balance             : " + balance + "\n"
                    + "Transaction Limit   : " + transactionLimit + "\n"
                    + "-------------------------------";
        }
        return "Warning : please enter a valid pin";
    }

    public double getBalance(int enteredPin){
        if (enteredPin == pin) {
            return  balance;
        }
        System.out.println("Warning : please enter a valid pin");
        return -1;
    }
    public void deposit(double amount, int enteredPin){
        if(enteredPin != pin){
            System.out.println("Warning : please enter a valid pin");
        } else if (amount <= 0.00){
            System.out.println("Transaction Failed: amount must be greater than $0.00");
        } else if (amount > 20000.0) {
            System.out.println("Transaction Failed: amount must be less than $20000.0");
        } else {
            balance += amount;
            System.out.println("Success: Deposited $" + amount);
            addRecord("Deposit",amount);
        }
    }
    public void withdraw(double amount, int enteredPin){
        if(enteredPin != pin){
            System.out.println("Warning : please enter a valid pin");
        } else if (amount <= 0.00){
            System.out.println("Transaction Failed: amount must be greater than $0.00");
        } else if (amount > balance) {
            System.out.println("Transaction Failed: insufficient balance (current balance : $" + balance + ")");
        } else if (amount > transactionLimit) {
            System.out.println("Transaction Failed: Single transaction cannot be greater than : $"+transactionLimit);
        } else {
            balance -= amount;
            System.out.println("Success: Withdrew $" + amount);
            addRecord("Withdraw",amount);
        }
    }
    public void transfer(BankAccount receiver, double amount, int enteredPin){
        if(enteredPin != pin){
            System.out.println("Warning : please enter a valid pin");
        } else if (receiver == null ) {
            System.out.println("Transaction Failed: receiver cannot be empty");
        } else if (receiver == this) {
            System.out.println("Transaction Failed: Receiver is same as the sender");
        } else if (amount <= 0.00){
            System.out.println("Transaction Failed: amount must be greater than $0.00");
        } else if (amount > balance) {
            System.out.println("Transaction Failed: insufficient balance (current balance : $" + balance + ")");
        } else if (amount > transactionLimit) {
            System.out.println("Transaction Failed: Single transaction cannot be greater than : $"+transactionLimit);
        } else {
            receiver.balance += amount;
            this.balance -= amount;
            System.out.println("Success: Account " + this.accountNumber + " sent $" + amount);
            System.out.println("Success: Account " + receiver.accountNumber + " received $" + amount);
            this.addRecord("Transfer Out (to " + receiver.accountNumber + ")", amount);
            receiver.addRecord("Transfer In (from " + this.accountNumber + ")", amount);
        }
    }
    public void changePin(int oldPin, int newPin){
        if(oldPin == pin){
            if (newPin >= 1000 && newPin <= 9999) {
                pin = newPin;
                System.out.println("Success: PIN updated.");
            } else{
                System.out.println("Warning: pin must be a 4 digit number");
            }
        } else {
            System.out.println("Warning : please enter a valid pin");
        }
    }
    public void printMiniStatement(int enteredPin) {
        if (enteredPin == pin) {
            System.out.println("===== MINI STATEMENT: " + accountNumber + " (" + accountHolderName + ") =====");

            if (recordCount == 0) {
                System.out.println("No transactions yet.");
                return;
            }

            for (int i = 0; i < recordCount; i++) {
                System.out.println(history[i].history());
            }
        } else {
            System.out.println("Warning : please enter a valid pin");
        }

    }

    protected double getBalance(){
        return balance;
    }
    public String getAccountNumber(){
        return accountNumber;
    }

    public String getAccountHolderName(){
        return accountHolderName;
    }
    protected double getAnnualInterestRate(){
        return annualInterestRate;
    }

    String getInternalInfo() {
        return "Account " + accountNumber + " | Holder: " + accountHolderName + " | Limit: " + transactionLimit;
    }
    public boolean checkPin(int enteredPin){
        if (enteredPin == pin) {
            return true;
        } else{
            return false;
        }
    }


}
