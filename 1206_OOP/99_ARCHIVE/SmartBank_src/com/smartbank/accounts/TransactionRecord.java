package com.smartbank.accounts;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * One immutable line of an account's transaction history.
 *
 * The constructor is package-private (default access) on purpose: only classes
 * inside com.smartbank.accounts, i.e. BankAccount, can create records, so no
 * outside class can forge an entry in a customer's statement.
 */
public final class TransactionRecord {

    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String type;            // e.g. DEPOSIT, WITHDRAWAL, TRANSFER OUT
    private final double amount;
    private final double balanceAfter;
    private final String details;         // e.g. "To account 1002"
    private final LocalDateTime timestamp;

    // Default (package-private) constructor.
    TransactionRecord(String type, double amount, double balanceAfter, String details) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.details = details;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s | %-15s | %,10.1f | Balance: %,10.1f | %s",
                timestamp.format(FORMAT), type, amount, balanceAfter, details);
    }
}
