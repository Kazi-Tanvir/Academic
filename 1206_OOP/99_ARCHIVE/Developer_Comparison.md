# SmartBank Developer Comparison and Improvement Guide

This guide compares the three stages of the Bangladesh bank account implementation:

1. **Assignment 1** - basic encapsulated `BankAccount`
2. **Assignment 2** - PIN authentication and access-modifier package structure
3. **Refined SmartBank** - production-style validation, modular design, and demonstrations

The goal is not only to identify which version is more complete, but to show the concepts that should be learned before correcting the next implementation.

---

## 1. Versions Compared

| Version | Location | Main purpose |
|---|---|---|
| Assignment 1 | [03_ASSIGNMENT/01_ASSIGNMENT](/d:/02_CODE/05_ACADEMIC/1206_OOP/03_ASSIGNMENT/01_ASSIGNMENT) | Introduces `BankAccount`, private fields, encapsulation, deposits, withdrawals, and transfers |
| Assignment 2 | [03_ASSIGNMENT/02_ASSIGNMENT/SmartBank/src](/d:/02_CODE/05_ACADEMIC/1206_OOP/03_ASSIGNMENT/02_ASSIGNMENT/SmartBank/src) | Introduces PIN checks, package access modifiers, inheritance, and mini statements |
| Refined SmartBank | [99_ARCHIVE/SmartBank_src](/d:/02_CODE/05_ACADEMIC/1206_OOP/99_ARCHIVE/SmartBank_src) | Refines validation, security, access-modifier demonstrations, transaction history, and console input |

---

## 2. Overall Developer Comparison

### Developer 1: Assignment 1

The Developer 1 implementation shows a good understanding of the fundamentals:

- Class and object creation
- Private instance fields
- Constructors
- Basic encapsulation
- Deposit and withdrawal rules
- Object-to-object transfers
- Console input with `Scanner`

The implementation is easy to understand, but it is mostly procedural for its level and does not yet provide strong protection for account state.

### Developer 2: Assignment 2 and Refined SmartBank

Developer 2 demonstrates stronger object-oriented programming ability:

- Uses the correct access modifier in more situations
- Separates classes into packages
- Authenticates sensitive operations
- Uses inheritance for savings accounts
- Demonstrates package-private and protected access
- Avoids exposing PIN and private balance data
- Uses boolean return values to indicate success or failure
- Centralizes repeated validation and input operations

The refined SmartBank version is the clearest and most complete solution. It should be used as the target for the corrections.

---

## 3. Main Differences

| Area | Assignment 1 | Assignment 2 | Refined SmartBank |
|---|---|---|---|
| Package structure | Default package | Organized by `accounts`, `application`, and `savings` | Fully organized packages |
| Account fields | Private fields | Private fields plus PIN and interest rate | Private/protected/final fields |
| Validation | Basic amount and opening-deposit checks | Constructor and operation checks | Strong constructor and operation validation |
| PIN policy | Not present | PIN-based operations | Centralized authentication and PIN format rules |
| Transfer | Debits and credits directly | Sender authentication plus basic validation | Atomic, fully validated debit and credit |
| Statement | No mini statement | Fixed array of 50 records | `ArrayList` with timestamps and details |
| Savings account | Not present | Inherits `BankAccount` | Uses protected fields/methods and PIN protection |
| Console input | Mixed `next...()` calls | Mixed `next...()` calls | Centralized, retrying input helpers |
| Access modifiers | Basic private/default usage | Package and inheritance demonstrations | Every modifier demonstrated with explanations |
| Invalid-object handling | Prints warnings and uses defaults | Sometimes defaults invalid data | Rejects invalid constructor values |

---

## 4. Project Structure and Separation of Concerns

### Assignment 1 and Assignment 2 issue

The earlier implementations place or mix application behavior and domain behavior in one class more than necessary.

For example, the application should coordinate accounts and user input, but it should not directly manipulate private fields or bypass account methods.

### Refined convention

The refined project separates responsibilities:

- [BankAccount.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/99_ARCHIVE/SmartBank_src/com/smartbank/accounts/BankAccount.java) - account state and banking rules
- [TransactionRecord.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/99_ARCHIVE/SmartBank_src/com/smartbank/accounts/TransactionRecord.java) - one immutable statement entry
- [AccountService.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/99_ARCHIVE/SmartBank_src/com/smartbank/accounts/AccountService.java) - package-private access demonstration
- [SavingsAccount.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/99_ARCHIVE/SmartBank_src/com/smartbank/savings/SavingsAccount.java) - inherited savings behavior
- [AccountManagement.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/99_ARCHIVE/SmartBank_src/com/smartbank/application/AccountManagement.java) - console coordination
- [AccessModifierTest.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/99_ARCHIVE/SmartBank_src/com/smartbank/application/AccessModifierTest.java) - access-modifier demonstration

### What to learn

- Create packages according to responsibility, not just by feature.
- Keep private account data inside the account class.
- Let application code call public domain operations.
- Keep package-private operations genuinely internal.
- Use one class for one clear purpose.

---

## 5. Encapsulation

### Developer 1 convention

[Assignment 1 BankAccount.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/03_ASSIGNMENT/01_ASSIGNMENT/BankAccount.java) correctly makes account fields private and provides methods for operations.

This is the correct starting point for encapsulation.

### Developer 2 improvement

[Assignment 2 BankAccount.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/03_ASSIGNMENT/02_ASSIGNMENT/SmartBank/src/com/smartbank/accounts/BankAccount.java) also hides PIN and account data. The refined version goes further:

- It returns a sentinel value instead of exposing the balance after failed authentication.
- It returns PIN failures as authentication failures, never as PIN values.
- It exposes only the account number through a controlled lookup helper.
- It does not provide public getters for the PIN or mutable balance.

### What to learn

Do not expose private fields through public getters unless the application actually needs the value.

Prefer controlled operations:

```java
public boolean deposit(double amount, int enteredPin)
public boolean withdraw(double amount, int enteredPin)
public boolean transfer(BankAccount receiver, double amount, int enteredPin)
```

instead of allowing outside code to write balance or PIN fields directly.

---

## 6. Constructor Validation

### Mistakes or weaknesses in earlier versions

Earlier constructors may:

- Allow blank account numbers or names
- Allow invalid PIN values
- Allow invalid starting deposits
- Default invalid values instead of rejecting the account
- Allow an invalid gender to leave the transaction limit undefined

### Refined convention

The refined constructor rejects invalid:

- Account numbers
- Account holder names
- PINs
- Interest rates

It converts blank gender values into `"Not specified"` instead of leaving the account in an undefined state.

```java
if (!isValidPinFormat(pin)) {
    throw new IllegalArgumentException(
        "PIN must be a four-digit number (1000-9999)."
    );
}
```

### What to learn

- Validate before assigning state.
- Throw an exception for impossible constructor arguments.
- Trim or normalize valid text values.
- Never silently create an account in an undefined state.

---

## 7. Authentication

### Assignment 1 weakness

Assignment 1 has no PIN concept, so every operation can be called without proving that the caller owns or is authorized to use the account.

### Assignment 2 and refined convention

Sensitive operations receive the entered PIN and authenticate before changing or displaying data.

Refined examples include:

- Balance inquiry
- Account summary
- Deposit
- Withdrawal
- Transfer
- PIN change
- Mini statement
- Savings interest display

### What to learn

Authentication must remain inside the `BankAccount` methods. A PIN check in the menu is not enough, because other Java classes can call the methods directly.

Use a private authentication helper to avoid repeating authentication code:

```java
private boolean authenticate(int enteredPin, String operation)
```

---

## 8. Transfer Atomicity

### Earlier weakness

A transfer may debit and credit accounts without enough validation. It may also perform a partial update if validation occurs after one balance changes.

### Refined convention

The refined transfer method:

1. Authenticates the sender PIN.
2. Rejects a null receiver.
3. Rejects the sender as the receiver.
4. Rejects invalid amounts.
5. Rejects amounts above the transaction limit.
6. Rejects insufficient funds.
7. Only then debits the sender and credits the receiver.

```java
this.balance -= amount;
receiver.balance += amount;
```

Both balance changes execute only after every rule has passed.

### What to learn

Validate the entire operation before changing either object.

An operation should either succeed completely or fail completely.

---

## 9. Transaction History

### Assignment 1 and Assignment 2 differences

Assignment 1 has no statement history.

Assignment 2 stores entries in a fixed array of 50:

- `TransactionRecord[] history`
- `recordCount`

This works but has limited capacity and no timestamps.

### Refined convention

The refined implementation uses:

- `ArrayList<TransactionRecord>`
- A formatted timestamp
- Transaction type
- Amount
- Balance after the operation
- Additional details
- The latest 10 records for the mini statement

### What to learn

- Prefer `ArrayList` when the collection size is unknown.
- Make transaction records immutable.
- Limit external constructor access.
- Use `toString()` for predictable statement formatting.

---

## 10. Access Modifiers

### Public

Public members are available to classes in every package.

Examples:

- Constructor
- Deposit
- Withdrawal
- Transfer
- Account summary
- Account lookup helper

Use `public` only when a class is intentionally part of the application API.

### Private

Private members are available only inside the declaring class.

Examples:

- Balance
- PIN
- Authentication helper
- Decline helper
- Transaction history

Direct access from another class must fail to compile.

### Package-private or default

Members with no modifier are available only inside the same package.

The refined implementation uses package-private:

- `verifyInternalAccount()`
- `internalReference()`
- The `TransactionRecord` constructor

### Protected

Protected members are available to:

- Classes in the same package
- Subclasses, even in another package

The refined [SavingsAccount.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/99_ARCHIVE/SmartBank_src/com/smartbank/savings/SavingsAccount.java) uses inherited protected members:

- `annualInterestRate`
- `readHolderName()`
- `readBalance()`
- `isPinCorrect()`

### What to learn

Use the most restrictive modifier that still allows the operation to work.

The typical priority is:

```text
private -> package-private -> protected -> public
```

Add more visibility only when there is a clear reason.

---

## 11. Savings Account and Inheritance

### Assignment 2 convention

[Assignment 2 SavingsAccount.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/03_ASSIGNMENT/02_ASSIGNMENT/SmartBank/src/com/smartbank/savings/SavingsAccount.java) inherits `BankAccount` and demonstrates protected data access.

### Refined convention

The refined savings account:

- Calls `super(...)`
- Uses protected inherited members
- Keeps calculation logic inside the savings class
- Formats monetary output consistently
- Adds a PIN-authenticated overload
- Does not expose private balance or PIN fields

### What to learn

Inheritance means an `is-a` relationship.

A savings account is a type of bank account, so inheritance is appropriate.

Do not place every subclass-specific method in `BankAccount`.

---

## 12. Console Input

### Earlier weakness

Mixed `Scanner` calls can leave newline characters or invalid input in the stream.

Examples:

```java
scanner.nextInt();
scanner.nextLine();
scanner.nextDouble();
```

A malformed input can also terminate or destabilize the program.

### Refined convention

The refined application uses line-based input and helper methods:

- `readInt()`
- `readDouble()`
- `readPin()`
- `readNonBlank()`
- `askAccount()`

Invalid input is rejected and the user is prompted again.

### What to learn

- Prefer `nextLine()` for predictable line-based console input.
- Parse with `Integer.parseInt()` or `Double.parseDouble()`.
- Catch `NumberFormatException`.
- Keep input validation separate from domain validation.
- Centralize repeated input behavior in private helpers.

---

## 13. Return Values and Constants

### Earlier weakness

The `void` operations print results but do not tell the caller whether the transaction succeeded.

Repeated numeric literals also make the rules harder to maintain.

### Refined convention

Operations return `boolean` values:

- `true` for success
- `false` for failure or denial

The class provides named constants such as:

- `MIN_OPENING_DEPOSIT`
- `MAX_DEPOSIT`
- `BALANCE_UNAVAILABLE`

Private constants include:

- Female and default transaction limits
- Maximum statement rows

### What to learn

- Report success explicitly.
- Use constants for meaningful business values.
- Make no-method-change operations clear.
- Avoid magic numbers repeated across the class.

---

## 14. AccessModifierTest

### Assignment 2 version

[Assignment 2 AccessModifierTest.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/03_ASSIGNMENT/02_ASSIGNMENT/SmartBank/src/com/smartbank/application/AccessModifierTest.java) demonstrates public and package behavior but does not show every access attempt equally clearly.

### Refined convention

[Refined AccessModifierTest.java](/d:/02_CODE/05_ACADEMIC/1206_OOP/99_ARCHIVE/SmartBank_src/com/smartbank/application/AccessModifierTest.java) includes:

- Legal public access
- Package access through `AccountService`
- Protected access through `SavingsAccount`
- Private field and method failures
- Protected field failures
- Default method failures

Forbidden lines remain commented so the project continues to compile.

### What to learn

Test access modifiers from the correct package and class context.

When compiling forbidden access demonstrations, uncomment one line at a time and record the exact compiler error.
