**OOP Access Modifiers**

# **1\. Scenario: SmartBank Account Management System**

Imagine that we are developing a banking application for SmartBank. The application manages customer accounts and provides services through several components: an account class, an internal account service, specialized account types, and external applications such as mobile banking.

We will use these account holders in our examples: Saeed, Maryam, and Khaled.

Our example package structure is:

com.smartbank.account

    Account.java

    AccountService.java

 

com.smartbank.specialaccounts

    SavingsAccount.java

 

com.smartbank.application

    AccountTest.java

    MobileBankingApp.java

Package membership matters: default access is limited to the same package, while protected access also supports inheritance across packages.

# **2\. Private: Protecting sensitive account information**

Scenario: Each account stores sensitive information such as its account number, account holder's name, balance, and PIN. Other classes should not be able to change these fields directly. The Account class controls access through its own methods.

Account.java

package com.smartbank.account;

 

public class Account {

    private String accountNumber;

    private String accountHolder;

    private double balance;

    private int pin;

 

    public Account(String accountNumber, String accountHolder,

                   double balance, int pin) {

        this.accountNumber \= accountNumber;

        this.accountHolder \= accountHolder;

        this.balance \= balance;

        this.pin \= pin;

    }

 

    public String getAccountHolder() {

        return accountHolder;

    }

 

    public double getBalance(int enteredPin) {

        if (enteredPin \== pin) {

            return balance;

        }

 

        System.out.println("Invalid PIN\!");

        return \-1;

    }

 

    public void changePin(int oldPin, int newPin) {

        if (oldPin \== pin && newPin \>= 1000 && newPin \<= 9999\) {

            pin \= newPin;

            System.out.println("PIN changed successfully.");

        } else {

            System.out.println("Invalid PIN or new PIN.");

        }

    }

}

AccountTest.java (attempted direct access)

package com.smartbank.application;

 

import com.smartbank.account.Account;

 

public class AccountTest {

    public static void main(String\[\] args) {

        Account account \=

            new Account("SB1001", "Saeed", 50000, 1234);

 

        System.out.println(account.getAccountHolder()); // Allowed

        System.out.println(account.balance);            // Compilation error

    }

}

Why does the last line fail? The balance field is private. A class outside Account cannot access it directly, even if it has an Account object. The public getter provides controlled access instead.

Key point: private means accessible only inside the class where the member is declared.

# **3\. Default (package-private): Internal banking operations**

Scenario: SmartBank has an internal verification step. AccountService needs to call this method, but unrelated classes in other packages should not call it directly. We declare the method without an access modifier.

Add this method inside Account.java:

void verifyAccount() {

    System.out.println("Account verification completed.");

}

AccountService.java (same package)

package com.smartbank.account;

 

public class AccountService {

    public void processAccount() {

        Account account \=

            new Account("SB1002", "Maryam", 75000, 2468);

 

        account.verifyAccount(); // Allowed: same package

        System.out.println("Account processing completed.");

    }

}

AccountTest.java (different package)

package com.smartbank.application;

 

import com.smartbank.account.Account;

 

public class AccountTest {

    public static void main(String\[\] args) {

        Account account \=

            new Account("SB1002", "Maryam", 75000, 2468);

 

        account.verifyAccount(); // Compilation error

    }

}

AccountService can call verifyAccount because both classes are in com.smartbank.account. AccountTest cannot call it because it belongs to com.smartbank.application. The word default is not written in the declaration.

Key point: default (package-private) means accessible only within the same package.

# **4\. Protected: Extending banking functionality through inheritance**

Scenario: SmartBank offers several account types. A SavingsAccount extends the general Account class and needs to use a shared interest-calculation method. We want subclasses in other packages to inherit this capability without making the method public to every unrelated class.

Account.java

package com.smartbank.account;

 

public class Account {

    private double balance;

 

    public Account(double balance) {

        this.balance \= balance;

    }

 

    public double getBalance() {

        return balance;

    }

 

    protected double calculateInterest(double rate) {

        return balance \* rate / 100;

    }

}

SavingsAccount.java (different package; subclass of Account)

package com.smartbank.specialaccounts;

 

import com.smartbank.account.Account;

 

public class SavingsAccount extends Account {

 

    public SavingsAccount(double balance) {

        super(balance);

    }

 

    public void displayInterest() {

        double interest \= calculateInterest(5); // Allowed through inheritance

 

        System.out.println("Account Balance: " \+ getBalance());

        System.out.println("Annual Interest: " \+ interest);

    }

}

AccountTest.java

package com.smartbank.application;

 

import com.smartbank.specialaccounts.SavingsAccount;

 

public class AccountTest {

    public static void main(String\[\] args) {

        SavingsAccount savings \= new SavingsAccount(100000);

        savings.displayInterest();

    }

}

Expected output:

Account Balance: 100000.0

Annual Interest: 5000.0

An unrelated class in another package cannot directly call the protected method:

Account account \= new Account(100000);

account.calculateInterest(5); // Compilation error in this context

Important Java detail: in a different package, protected access is available to a subclass through inheritance. It is not a general permission for every external class to call the method on any Account object.

Key point: protected means accessible within the same package and to subclasses in other packages, subject to Java's inheritance access rules.

# **5\. Public: Exposing approved banking services**

Scenario: Mobile banking, internet banking, ATM, and customer-service applications need to perform approved operations. We expose these operations as public methods while keeping the account's internal balance private.

Account.java

package com.smartbank.account;

 

public class Account {

    private double balance;

 

    public Account(double balance) {

        this.balance \= balance;

    }

 

    public void deposit(double amount) {

        if (amount \> 0\) {

            balance \+= amount;

        }

    }

 

    public double getBalance() {

        return balance;

    }

}

MobileBankingApp.java (different package)

package com.smartbank.application;

 

import com.smartbank.account.Account;

 

public class MobileBankingApp {

    public static void main(String\[\] args) {

        Account account \= new Account(50000);

 

        account.deposit(10000);

        System.out.println(account.getBalance());

    }

}

Expected output:

60000.0

The mobile application can call deposit and getBalance because they are public. It still cannot access balance directly because balance remains private.

Key point: public means accessible from any class, subject to the class itself being accessible.

# **6\. Comparison of all four access levels**

| Access level | Same class | Same package | Subclass in another package | Unrelated class in another package |
| :---- | :---- | :---- | :---- | :---- |
| **private** | Yes | No | No | No |
| **default** | Yes | Yes | No | No |
| **protected** | Yes | Yes | Yes\* | No |
| **public** | Yes | Yes | Yes | Yes |

\* For protected members in a different package, access is through the subclass inheritance rules; it is not unrestricted access through an arbitrary superclass object.

# **7\. A simple way to remember**

* **private —** Only inside my own class.  
* **default —** Within my package.  
* **protected —** Within my package and through inheritance.  
* **public —** Accessible from anywhere.

# **8\. Classroom exercise: SmartBank access-control challenge**

Assume the following class is in com.smartbank.account:
```
package com.smartbank.account;

 

public class Account {

    private double balance;

    String branchCode;

    protected double interestRate;

    public String bankName;

 

    private void validatePIN() {

        System.out.println("PIN validated");

    }

 

    void updateBranchInformation() {

        System.out.println("Branch updated");

    }

 

    protected void calculateInterest() {

        System.out.println("Interest calculated");

    }

 

    public void deposit(double amount) {

        if (amount \> 0\) {

            balance \+= amount;

        }

    }

}
```
Answer these questions. Assume the classes are correctly imported and the stated inheritance relationship exists.

1. Can AccountService, in the same package, directly access balance?  ```nope private e thakle nije bade kew e pay na ```
2. Can AccountService access branchCode?  ```parbe cause they are inside the same package```
3. Can SavingsAccount, which extends Account but belongs to a different package, access interestRate?  ``` parbe  : protected shudhu nijer package e access kora jay but inherit o kora lage```
4. Can MobileBankingApp access bankName?  ```yep public je parbe ```
5. Can MobileBankingApp directly call validatePIN()?  ```parbe an karon private and private shudhu nijer class e ```
6. Can AccountTest call calculateInterest() if it does not extend Account and is in a different package?  ```nope this shit is protected ```
7. Can SavingsAccount call deposit()? ```yes ``` 
8. Can AccountService call updateBranchInformation()? ```yes default type nijer package e call kora jay ```

