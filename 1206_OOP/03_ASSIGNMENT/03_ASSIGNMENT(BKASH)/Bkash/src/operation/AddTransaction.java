package operation;

import exception.*;
import model.*;

public class AddTransaction extends Operation {

    public AddTransaction(Account account, TransactionType type, double amount, String detail) {
        super(account, type, amount, detail);
    }

    @Override
    protected void process() throws InvalidAmountException {
        account.credit(amount);
    }

    @Override
    protected String message() {
        return type + " of " + amount + " Tk from " + detail + " successful.";
    }
}