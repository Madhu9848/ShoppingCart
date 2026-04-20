package shopping;

/**
 * Represents a product in the shopping cart.
 */
public class Product {
    private static int idCounter = 1000;

    private final int id;
    private String name;
    private double price;
    private int quantity;
    private final String category;

    public Product(String name, double price, int quantity, String category) {
        if (name == null || name.isBlank())   throw new IllegalArgumentException("Product name cannot be empty.");
        if (price <= 0)                        throw new IllegalArgumentException("Price must be greater than 0.");
        if (quantity <= 0)                     throw new IllegalArgumentException("Quantity must be greater than 0.");
        this.id       = ++idCounter;
        this.name     = name.trim();
        this.price    = price;
        this.quantity = quantity;
        this.category = (category == null || category.isBlank()) ? "General" : category.trim();
    }

    public int    getId()       { return id; }
    public String getName()     { return name; }
    public double getPrice()    { return price; }
    public int    getQuantity() { return quantity; }
    public String getCategory() { return category; }
    public double getSubtotal() { return price * quantity; }

    public void setName(String name)         { this.name = name.trim(); }
    public void setPrice(double price)       { this.price = price; }
    public void setQuantity(int quantity)    { this.quantity = quantity; }

    @Override
    public String toString() {
        return String.format("#%-4d | %-22s | %-12s | Rs.%-8.2f | Qty: %-4d | Subtotal: Rs.%.2f",
                id, name, category, price, quantity, getSubtotal());
    }
}
