class BankAccount {
    private String accountHolder;
    private String accountNumber;
    private double balance;

    BankAccount(String name, double initialBalance) {
        this(name, "", initialBalance);
    }

    BankAccount(String name, String accountNumber, double initialBalance) {
        accountHolder = name;
        this.accountNumber = accountNumber;
        balance = initialBalance >= 0 ? initialBalance : 0;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(accountHolder + " deposited $" + amount);
        } else {
            System.out.println("Deposit amount must be greater than $0.");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than $0.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds. Current balance: $" + balance);
        } else {
            balance -= amount;
            System.out.println(accountHolder + " withdrew $" + amount);
        }
    }

    void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        if (!accountNumber.isEmpty()) {
            System.out.println("Account Number: " + accountNumber);
        }
        System.out.println("Current Balance: $" + balance);
        System.out.println("---------------------------");
    }

    void displayDetails() {
        displayBalance();
    }
}
