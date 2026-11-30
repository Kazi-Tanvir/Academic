public class AccountManagement {
    public static void main(String[] args) {
        System.out.println("--- Digital Student ID Card ---");
        StudentIDCard card = new StudentIDCard("Saeed", "S001", 10.0);
        card.displayCardDetails();
        card.topUpBalance(5.0);
        card.deductPrintFee(2.0);
        card.displayCardDetails();

        System.out.println("\n--- Vending Machine Item ---");
        VendingItem item = new VendingItem("Chips", 1.5, 2);
        item.purchase();
        item.restock(3);
        System.out.println("Out of stock: " + item.isOutOfStock());

        System.out.println("\n--- Bank Account ---");
        BankAccount account = new BankAccount("Khaled", "A001", 250.0);
        account.deposit(50.0);
        account.withdraw(25.0);
        account.displayBalance();
    }
}
