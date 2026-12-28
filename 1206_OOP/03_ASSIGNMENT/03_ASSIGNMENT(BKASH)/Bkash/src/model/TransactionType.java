package model;

public enum TransactionType {
    SEND_MONEY("Send Money", "Receiver number"),
    CASH_OUT("Cash Out", "Agent number"),
    BKASH_TO_BANK("bKash to Bank", "Bank account number"),
    ADD_MONEY("Add Money", "Bank account number"),
    CASH_IN("Cash In", "Agent number"),
    MOBILE_RECHARGE("Mobile Recharge", "Mobile number"),
    MERCHANT_PAYMENT("Merchant Payment", "Merchant number"),
    PAY_BILL("Pay Bill", "Meter number"),
    EDUCATION_FEE("Education Fee", "EIIN number");

    private final String name;
    private final String prompt;

    TransactionType(String name, String prompt) {
        this.name = name;
        this.prompt = prompt;
    }

    public String getPrompt() {
        return prompt;
    }

    @Override
    public String toString() {
        return name;
    }
}