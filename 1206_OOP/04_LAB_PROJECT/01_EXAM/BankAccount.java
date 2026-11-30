
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String gender;
    private double balance;
    private double limit;

    BankAccount(String accNo, String name, String gender, double initialBalance) {
        accountNumber = accNo;
        accountHolder = name;
        this.gender = gender;

        if (initialBalance >= 100.0) {
            balance = initialBalance;
        } else {
            balance = 0.0;
            System.out.println("Warning: Minimum opening deposit is $100. Starting balance set to $0.0");
        }

        if (gender.equals("Female")) {
            limit = 5000;
        } else if (gender.equals("Male")) {
            limit = 4500; 
        } else{
            System.out.println("Enter a valid gender!!");
        }
    }

    // Deposit
    void deposit(double amount) {
        if (amount > 0 && amount <= 20000.0) {
            balance += amount;
            System.out.println("Deposited $" + amount);
        } else {
            System.out.println("Deposit must be between $0 < x < $20000");
        }
    }

    // Withdraw
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount > limit) {
            System.out.println("Transaction limit exceeded!" );
        } else if (amount > balance) {
            System.out.println("Insufficient balance!\n Current balance: $" + balance);
        } else {
            balance -= amount;
            System.out.println("Withdraw $" + amount);
        }
    }

    //transfer
    void transfer(BankAccount receiver, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount > limit) {
            System.out.println("Transaction limit exceeded.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            receiver.balance += amount;
            System.out.println("Transferred $" + amount + " to " + receiver.accountHolder);
        }
    }

    // Check balance 
    double getBalance() {
        return balance;
    }

    // Account details
    String getDetails() {
        return "Account Number: " + accountNumber
                + "\nAccount Holder: " + accountHolder
                + "\nGender: " + gender
                + "\nCurrent Balance: $" + balance;
    }
}
