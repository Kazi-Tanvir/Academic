public class Main {
    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        stringBox.setItem("Apple");
        System.out.println("Box item: " + stringBox.getItem());

        Box<Integer> intBox = new Box<>();
        intBox.setItem(42);
        System.out.println("Box number: " + intBox.getItem());

        Product<String, Double> product1 = new Product<>("Laptop", 999.99);
        Product<String, Integer> product2 = new Product<>("Ticket", 15);

        System.out.println(product1.getItem() + " -> $" + product1.getPrice());
        System.out.println(product2.getItem() + " -> $" + product2.getPrice());
    }
}
