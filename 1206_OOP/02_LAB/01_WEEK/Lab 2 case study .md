## **Class Modeling Scenarios**

Present these scenarios to your students. Ask them to pick out the **Nouns** (which usually map to *Classes* and *Attributes*) and the **Verbs** (which usually map to *Methods*).

### **Case 1: Digital Student ID Card**

**Scenario:** A university issues digital ID cards for library access. Each card stores the student's name, unique student ID number, and current account balance for printing. A card can be tapped to enter the library, topped up with funds, or charged a fee when printing documents.

* **Class:**   
* **Attributes (State):**  
  * `String studentName`  
  * `String studentId`  
  * `double printBalance`  
* **Methods (Behaviors):**  
  * `topUpBalance(double amount)`  
  * `deductPrintFee(double cost)`  
  * `displayCardDetails()`

### **Case 2: Simple Vending Machine Item**

**Scenario:** A vending machine keeps track of individual snack slots. Each slot holds an item name, unit price, and the quantity remaining in stock. When a customer purchases an item, the stock decreases by one. The machine can also be restocked with new units, or display whether the item is out of stock.

* **Class:** `VendingItem`  
* **Attributes (State):**  
  * `String itemName`  
  * `double price`  
  * `int quantity`  
* **Methods (Behaviors):**  
  * `purchase()`  
  * `restock(int count)`  
  * `isOutOfStock()`

### **Case 3: Bank Account (Classic)**

**Scenario:** A bank manages customer savings accounts. Every account has an account holder's name, an account number, and a current balance. Account holders can deposit money, withdraw money (provided there are sufficient funds), and view their current balance statement.

* **Class:** `BankAccount`  
* **Attributes (State):**  
  * `String accountHolder`  
  * `String accountNumber`  
  * `double balance`  
* **Methods (Behaviors):**  
  * `deposit(double amount)`  
  * `withdraw(double amount)`  
  * `displayBalance()`

## **Part 4: First Executable Java Example**

Here is a simple, single-file Java implementation based on **(BankAccount)** that students can copy, run, and modify in any standard IDE (Eclipse, IntelliJ, NetBeans) or terminal.

// Save this file as BankAccount.java

class BankAccount {  
    // Attributes (Instance Variables)  
    private String accountHolder;  
    private double balance;

    // Constructor: Initializes a new account object  
    BankAccount(String name, double initialBalance) {  
        this.accountHolder \= name;  
        this.balance \= initialBalance;  
    }

    // Method to deposit money  
    void deposit(double amount) {  
        balance \+= amount;  
        System.out.println(accountHolder \+ " deposited \$" \+ amount);  
    }

    // Method to display balance details  
    void displayDetails() {  
        System.out.println("Account Holder: " \+ accountHolder);  
        System.out.println("Current Balance: \$" \+ balance);  
        System.out.println("---------------------------");  
    }  
}

// Save this file as AccountManagement.java

public class AccountManagement{  
    public static void main(String\[\] args) {  
        // Creating the first object  
        BankAccount account1 \= new BankAccount("Saeed", 100.0);  
          
        // Creating a second object  
        BankAccount account2 \= new BankAccount("Khaled", 250.0);

        // Interacting with the objects  
        account1.displayDetails();  
        account2.displayDetails();

        // Performing operations  
        account1.deposit(50.0);  
          
        // Display updated status  
        account1.displayDetails();  
    }  
}

