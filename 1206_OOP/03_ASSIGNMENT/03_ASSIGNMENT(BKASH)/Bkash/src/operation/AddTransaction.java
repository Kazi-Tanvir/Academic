package operation;

import exception.*;
import model.*;
import util.IdGenerator;

public class AddTransaction extends Operation {
    private final Account agent;

    public AddTransaction(Account account, TransactionType type, double amount,
                          String detail, Account agent) {
        super(account, type, amount, detail);
        this.agent = agent;
    }

    @Override
    protected void process() throws InvalidAmountException,
            InsufficientBalanceException, UserNotFoundException {
        if (type == TransactionType.CASH_IN) {
            if (agent == account || !(agent instanceof AgentAccount)) {
                throw new UserNotFoundException("Invalid agent number.");
            }
            agent.debit(amount);
            agent.addTransactions(new Transaction(IdGenerator.nextId(), type, amount, 0,
                    agent.getAccountNumber(), account.getAccountNumber()));
        }
        account.credit(amount);
    }

    @Override
    protected String message() {
        return type + " of " + amount + " Tk from " + detail + " successful.";
    }
}