package service;

import model.Account;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private final List<Account> accounts = new ArrayList<>();

    public void save(Account account){
        accounts.add(account);
    }

    public Account findByPhone(String phone){
        for (Account account : accounts){
            if (account.getAccountNumber().equals(phone)){
                return account;
            }
        }
        return null;
    }
    public boolean exists(String phone){
        return findByPhone(phone) != null;
    }
}
