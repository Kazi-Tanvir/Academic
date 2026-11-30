**SE 1206L Object Oriented Concepts Lab** 

**Time Allowed:** 60 Minutes OOP Lab Exam 1 **Total Marks:** 20 

| Class Roll: Name: |
| :---- |

**Problem Scenario & System Requirements**   
Suppose Bangladesh Heritage Bank is digitizing its branch operations and needs you to build a prototype of  their Bank Account Management System. Your task is to design a BankAccount blueprint class that protects all  customer data from direct external modification, and an AccountManagement driver class containing  the main method to simulate real customer transactions via the console. 

Every account opened at the bank must record five essential pieces of information: a unique account  number, the account holder’s full name, the holder's gender (e.g., "Male" or "Female"), the current balance, and  a single transaction limit. You have to write constructor for the account and set all of those variables from the  constructor; 

When a new customer opens an account, the system must initialize their account number, name, gender, and  starting deposit. To prevent invalid accounts, the bank enforces a strict opening policy: if the starting deposit is  less than \$100.0, the system must reject that amount, set the starting balance to \$0.0, and display an appropriate  warning message. Additionally, to promote financial inclusion, the bank automatically sets the limit to **5000** 

**Taka** for "Female" account holders (case-insensitive) and **4500 Taka** for all other account holders. Once an account is created, customers must be able to perform the following operations: 

1\. **Depositing Money:** A customer can add funds to their account, provided the deposit amount is greater  than \$0 and does not exceed \$20,000.0 in a single transaction. If valid, the balance increases and a  confirmation message is printed; otherwise, an error message is displayed. 

2\. **Withdrawing Money:** A customer can take money out of their account only if the requested amount is  positive, does not exceed their assigned limit, and is less than or equal to their current balance. If the  withdrawal exceeds the limit, the system must specifically inform them that the limit was exceeded. If  they do not have enough money, it must inform them of insufficient funds. Any zero or negative amount  should trigger an invalid amount error. 

3\. **Transferring Funds:** A customer can transfer money directly from their own account  to **another BankAccount object** (passed as a parameter to the method, alongside the transfer  amount). A transfer is only allowed if the amount is greater than \$0, within the sender's limit, and covered  by the sender's current balance. When successful, the amount is deducted from the sender's account  and added to the receiver's account, followed by a confirmation message. If any rule is violated, the  transfer is declined with a clear reason. 

4\. **Checking Balance:** The system must provide a way for other classes to retrieve just the current  numerical balance of an account without altering it. 

5\. **Viewing Account Summary:** The system must be able to generate and return a clean, readable text  summary containing the account number, holder name, gender, current balance, and limit. 

**Console Simulation Requirements (AccountManagement)**   
In your main method, use Scanner to create **two separate bank accounts** by reading their details from the user: • For **Account 1**, which is a Female user’s account and make a deposit, followed by a withdrawal. • Create another **Account 2**, which is a Male user’s account; 

• Next, prompt the user for a transfer amount and transfer that money from **Account 1 to Account 2**. • Finally, print the complete account summary and current balance for **both** accounts, then close  the Scanner.