public class Product {
    // Data fields (private for encapsulation)
    private final String id;
    private final String name;
    private final double price;
    private final double discount;

    // Constructor
    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    // Getter methods
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }

    // Calculate price after discount
    public double priceAfterDiscount() {
        return price - (price * discount / 100);
    }

    // Calculate final price with 5% VAT
    public double finalPrice() {
        double discountedPrice = priceAfterDiscount();
        return discountedPrice + (discountedPrice * 0.05);
    }

    // Main method for testing
    public static void main(String[] args) {
        // Create two products
        Product p1 = new Product("P001", "Laptop", 1000.0, 10.0);
        Product p2 = new Product("P002", "Mouse", 50.0, 5.0);

        // Print details for product 1
        System.out.println("Product: " + p1.getName());
        System.out.println("Original Price: $" + p1.getPrice());
        System.out.println("Price after " + p1.getDiscount() + "% discount: $" + p1.priceAfterDiscount());
        System.out.println("Final price with 5% VAT: $" + p1.finalPrice());
        System.out.println();

        // Print details for product 2
        System.out.println("Product: " + p2.getName());
        System.out.println("Original Price: $" + p2.getPrice());
        System.out.println("Price after " + p2.getDiscount() + "% discount: $" + p2.priceAfterDiscount());
        System.out.println("Final price with 5% VAT: $" + p2.finalPrice());
    }
}