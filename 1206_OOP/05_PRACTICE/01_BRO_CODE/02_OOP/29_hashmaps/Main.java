import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, Double> prices = new HashMap<>();

        prices.put("Apple", 0.50);
        prices.put("Orange", 0.75);
        prices.put("Banana", 0.25);
        prices.put("Coconut", 1.00);

        prices.remove("Apple");

        System.out.println("Orange price: $" + prices.get("Orange"));
        System.out.println("Has Banana? " + prices.containsKey("Banana"));
        System.out.println("Total items: " + prices.size());

        for (String item : prices.keySet()) {
            System.out.println(item + " : $" + prices.get(item));
        }
    }
}
