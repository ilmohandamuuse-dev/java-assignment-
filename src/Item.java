import java.util.*;

public class Item {
    private String id;
    private String name;
    private double price;
    private double discount;

    public Item(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public double getDiscount() { return discount; }

    public double calculateDiscountedPrice() {
        double discountAmount = price * (discount / 100);
        return price - discountAmount;
    }

    public double calculateFinalPrice() {
        double discounted = calculateDiscountedPrice();
        double vat = discounted * 0.05;
        return discounted + vat;
    }

    public void displayPriceDetails() {
        System.out.println("Item: " + name);
        System.out.println("ID: " + id);
        System.out.println("Original Price: $" + price);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Price after discount: $" + calculateDiscountedPrice());
        System.out.println("Final price with VAT: $" + calculateFinalPrice());
        System.out.println("------------------------");
    }

    public static void main(String[] args) {
        // Create some sample items
        Item item1 = new Item("ITM001", "Wireless Headphones", 79.99, 15.0);
        Item item2 = new Item("ITM002", "USB-C Cable", 12.50, 5.0);
        Item item3 = new Item("ITM003", "Power Bank", 45.00, 20.0);

        // Display price details for each item
        item1.displayPriceDetails();
        item2.displayPriceDetails();
        item3.displayPriceDetails();

        // Additional calculations
        System.out.println("Total for all items after discounts and VAT:");
        double total = item1.calculateFinalPrice() +
                item2.calculateFinalPrice() +
                item3.calculateFinalPrice();
        System.out.println("Grand Total: $" + Math.round(total * 100.0) / 100.0);
    }
}