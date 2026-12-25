package operation;

import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import exception.UserNotFoundException;
import model.Account;
import model.Transaction;
import model.TransactionType;
import util.IdGenerator;

public class SendTransaction extends Operation{
    private final Account receiver;

    public SendTransaction(Account account, TransactionType type, double amount, String detail, Account receiver){
        super(account, type, amount, detail);
        this.receiver = receiver;
    }

    @Override
    protected void process() throws InvalidAmountException, InsufficientBalanceException, UserNotFoundException {
        if (type == TransactionType.SEND_MONEY && (receiver == null || receiver == account)){
            throw new UserNotFoundException("Failed : Invalid receiver.");
        }
        account.debit(amount);
        if (type == TransactionType.SEND_MONEY) {
            receiver.credit(amount);
            receiver.addTransactions(new Transaction(IdGenerator.nextId(), type, amount, 0, account.getAccountNumber(), receiver.getAccountNumber()));
        }
    }

    @Override
    protected String message(){
        return type + " of " + amount + " TK to " + detail + " successful.";
    }
}
