    package com.smartbank.savings;

    import com.smartbank.accounts.BankAccount;

    public class SavingsAccount extends BankAccount {
        public SavingsAccount(String accountNumber, String accountHolderName, String gender, double startingDeposit, int pin, double annualInterestRate){
            super(accountNumber, accountHolderName, gender, startingDeposit, pin, annualInterestRate);
        }
        public double calculateAnnualInterest(){
            return getBalance()*annualInterestRate/100.0;
        }

        public void showAnnualInterest(int enteredPin) {
            if(checkPin(enteredPin)){
                System.out.println("------ SAVINGS INTEREST ------");
                System.out.println("Account Holder : " + getAccountHolderName());
                System.out.println("Current Balance: " + getBalance());
                System.out.println("Interest Rate   : " + getAnnualInterestRate());
                System.out.println("Annual Interest : " + calculateAnnualInterest());
                System.out.println("------------------------------");
            } else {
                System.out.println("Invalid PIN.");     
            }
        }

    }

