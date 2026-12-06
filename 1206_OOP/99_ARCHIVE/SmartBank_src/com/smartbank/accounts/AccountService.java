package com.smartbank.accounts;

/**
 * Internal banking component.
 *
 * It lives in the SAME package as BankAccount (com.smartbank.accounts), so it can
 * call BankAccount's default (package-private) members verifyInternalAccount() and
 * internalReference(). Classes in other packages, such as AccountManagement,
 * cannot call those members directly; they must go through this public method.
 */
public class AccountService {

    public void performInternalCheck(BankAccount account) {
        if (account == null) {
            System.out.println("[INTERNAL CHECK] No account supplied.");
            return;
        }
        // Default-access calls: legal only because we are in the same package.
        boolean healthy = account.verifyInternalAccount();
        System.out.println("[INTERNAL CHECK] Account " + account.internalReference()
                + " -> " + (healthy ? "PASSED" : "FAILED")
                + " (default-access members used from the same package)");
    }
}
