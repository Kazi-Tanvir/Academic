class VendingItem {
    private String itemName;
    private double price;
    private int quantity;

    VendingItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    void purchase() {
        if (isOutOfStock()) {
            System.out.println(itemName + " is out of stock.");
        } else {
            quantity--;
            System.out.println("Purchased " + itemName + " for $" + price);
        }
    }

    void restock(int count) {
        if (count > 0) {
            quantity += count;
            System.out.println("Restocked " + itemName + " with " + count + " units.");
        } else {
            System.out.println("Restock count must be greater than 0.");
        }
    }

    boolean isOutOfStock() {
        return quantity <= 0;
    }
}
