package operation;

import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import exception.InvalidPinException;
import exception.UserNotFoundException;
import model.Account;
import model.Transaction;
import model.TransactionType;
import util.IdGenerator;

public abstract class Operation {
    protected final Account account;
    protected final TransactionType type;
    protected final double amount;
    protected final String detail;

    public Operation(Account account, TransactionType type, double amount, String detail){
        this.account = account;
        this.type = type;
        this.amount = amount;
        this.detail = detail;
    }

    public void execute(String pin) throws InvalidPinException, InvalidAmountException, InsufficientBalanceException, UserNotFoundException {
        if (account.isLocked()) {
            throw new InvalidPinException("Failed : Account is locked.");
        }
        if (!account.getOwner().verifyPin(pin)) {
            account.recordFailedAttempt();
            throw new InvalidPinException("Failed : Wrong PIN.");
        }
        account.resetFailedAttempts();
        if (amount > 25000) {
            throw new InvalidAmountException("Failed : Maximum amount is 25000");
        }
        process();
        account.addTransactions(new Transaction(IdGenerator.nextId(), type, amount, 0.185, account.getAccountNumber(), detail));
        System.out.println(message());
    }

    protected abstract void process() throws InvalidAmountException, InsufficientBalanceException, UserNotFoundException;
    protected abstract String message();
}
