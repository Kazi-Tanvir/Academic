package service;


import exception.DuplicateUserException;
import exception.InvalidOtpException;
import exception.InvalidPinException;
import exception.UserNotFoundException;
import model.Account;
import model.Gender;
import model.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AuthService {
    private final UserRepository repository;
    private final OtpService otpService;

    public AuthService(UserRepository repository, OtpService otpService){
        this.repository = repository;
        this.otpService = otpService;
    }

    public void register(String name, String phone, String nid, Gender gender, String pin, Scanner scanner) throws DuplicateUserException, InvalidOtpException {
        if (repository.exists(phone)) {
            throw new DuplicateUserException("Failed : This number is already registered.");
        }

        User user = new User(name, phone, nid, gender,pin);
        otpService.verify(scanner);
        repository.save(new Account(user));
    }

    public Account login(String phone, String pin)
            throws UserNotFoundException, InvalidPinException {
        Account account = repository.findByPhone(phone);
        if (account == null) {
            throw new UserNotFoundException("No account with this number.");
        }
        if (account.isLocked()) {
            throw new InvalidPinException("Account is locked.");
        }
        if (!account.getOwner().verifyPin(pin)) {
            account.recordFailedAttempt();
            throw new InvalidPinException(
                    "Wrong PIN. Attempts left: " + account.getAttemptsLeft());
        }
        account.resetFailedAttempts();
        return account;
    }
}
