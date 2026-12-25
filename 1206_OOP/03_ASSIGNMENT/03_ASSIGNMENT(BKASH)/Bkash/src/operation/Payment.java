package operation;

import exception.*;
import model.*;

public class Payment extends Operation {

    public Payment(Account account, TransactionType type, double amount, String detail) {
        super(account, type, amount, detail);
    }

    @Override
    protected void process() throws InvalidAmountException, InsufficientBalanceException {
        account.debit(amount);
    }

    @Override
    protected String message() {
        String label = switch (type) {
            case MOBILE_RECHARGE -> "Mobile number";
            case PAY_BILL -> "Meter number";
            case EDUCATION_FEE -> "EIIN";
            default -> "Merchant number";
        };
        return type + " of " + amount + " Tk successful. " + label + ": " + detail;
    }
}