
import java.util.Scanner;

public class AccountManagement_Terminal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // account 1
        System.out.println("Account 1 ");
        System.out.print("Enter Account Number: ");
        String number1 = scanner.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name1 = scanner.nextLine();

        System.out.print("Enter Initial Balance: $");
        double balance1 = scanner.nextDouble();

        BankAccount account1 = new BankAccount(number1, name1, "Female", balance1);

        //  Deposit
        System.out.print("\nEnter amount to deposit: $");
        double depositAmt = scanner.nextDouble();
        account1.deposit(depositAmt);

        //  Withdraw
        System.out.print("Enter amount to withdraw: $");
        double withdrawAmt = scanner.nextDouble();
        account1.withdraw(withdrawAmt);
        scanner.nextLine(); 

        //  account 2
        System.out.println("\nAccount 2");
        System.out.print("Enter Account Number: ");
        String number2 = scanner.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name2 = scanner.nextLine();

        System.out.print("Enter Initial Balance: $");
        double balance2 = scanner.nextDouble();

        BankAccount account2 = new BankAccount(number2, name2, "Male", balance2);

        // 5. Transfer 
        System.out.print("\nEnter amount to transfer (Account 1 -> Account 2): $");
        double transferAmt = scanner.nextDouble();
        account1.transfer(account2, transferAmt);


        System.out.println("\n--- Account 1  ---");
        System.out.println(account1.getDetails());

        System.out.println("\n--- Account 2 ---");
        System.out.println(account2.getDetails());

        scanner.close();
    }
}
