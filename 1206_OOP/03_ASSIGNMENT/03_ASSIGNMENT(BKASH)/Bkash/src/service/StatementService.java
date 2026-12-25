package service;

import model.Account;
import model.Transaction;

public class StatementService {
    public void show(Account account){
        if(account.getTransactions().isEmpty()) {
            System.out.println("Failed : No Transactions yet.");
            return;
        }
        for (Transaction transaction : account.getTransactions()){
            System.out.println(transaction.getSummary());
        }
    }
}
