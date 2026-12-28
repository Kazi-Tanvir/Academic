package operation;

import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import exception.UserNotFoundException;
import model.Account;
import model.AgentAccount;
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
    protected void process() throws InvalidAmountException,
            InsufficientBalanceException, UserNotFoundException {
        boolean toPerson = type == TransactionType.SEND_MONEY;
        boolean toAgent = type == TransactionType.CASH_OUT;

        if (toPerson && (receiver == null || receiver == account || receiver instanceof AgentAccount)) {
            throw new UserNotFoundException("Invalid receiver.");
        }
        if (toAgent && (receiver == account || !(receiver instanceof AgentAccount))) {
            throw new UserNotFoundException("Invalid agent number.");
        }

        account.debit(amount);

        if (toPerson || toAgent) {
            receiver.credit(amount);
            receiver.addTransactions(new Transaction(IdGenerator.nextId(), type, amount, 0,
                    account.getAccountNumber(), receiver.getAccountNumber()));
        }
    }

    @Override
    protected String message(){
        return type + " of " + amount + " TK to " + detail + " successful.";
    }
}
