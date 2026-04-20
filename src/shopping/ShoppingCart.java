package shopping;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Core shopping cart using ArrayList to store products.
 */
public class ShoppingCart {

    private final ArrayList<Product> cart;        // main cart storage
    private final String historyFilePath;
    private int billNumber;

    public ShoppingCart(String historyFilePath) {
        this.cart            = new ArrayList<>();
        this.historyFilePath = historyFilePath;
        this.billNumber      = 1;
    }

    // ─── Add ──────────────────────────────────────────────────────────────────

    public void addProduct(String name, double price, int quantity, String category)
            throws CartException {
        if (price <= 0)    throw new CartException("Price must be greater than 0.");
        if (quantity <= 0) throw new CartException("Quantity must be greater than 0.");

        // If product with same name exists, increase quantity
        Optional<Product> existing = findByName(name);
        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + quantity);
            System.out.println("✔  Quantity updated for: " + name);
        } else {
            cart.add(new Product(name, price, quantity, category));
            System.out.println("✔  Added to cart: " + name);
        }
    }

    // ─── Remove ───────────────────────────────────────────────────────────────

    public void removeProduct(int id) throws CartException {
        Product p = findById(id)
                .orElseThrow(() -> new CartException("No product found with ID: " + id));
        cart.remove(p);
        System.out.println("✔  Removed from cart: " + p.getName());
    }

    // ─── Update ───────────────────────────────────────────────────────────────

    public void updateQuantity(int id, int newQuantity) throws CartException {
        if (newQuantity <= 0) throw new CartException("Quantity must be greater than 0.");
        Product p = findById(id)
                .orElseThrow(() -> new CartException("No product found with ID: " + id));
        p.setQuantity(newQuantity);
        System.out.println("✔  Quantity updated: " + p.getName() + " → " + newQuantity);
    }

    public void updatePrice(int id, double newPrice) throws CartException {
        if (newPrice <= 0) throw new CartException("Price must be greater than 0.");
        Product p = findById(id)
                .orElseThrow(() -> new CartException("No product found with ID: " + id));
        p.setPrice(newPrice);
        System.out.println("✔  Price updated: " + p.getName() + " → Rs." + newPrice);
    }

    // ─── Totals ───────────────────────────────────────────────────────────────

    public double calculateTotal() {
        return cart.stream().mapToDouble(Product::getSubtotal).sum();
    }

    public double calculateTax(double taxPercent) {
        return calculateTotal() * taxPercent / 100;
    }

    public double calculateDiscount(double discountPercent) {
        return calculateTotal() * discountPercent / 100;
    }

    public double calculateFinalAmount(double taxPercent, double discountPercent) {
        return calculateTotal() + calculateTax(taxPercent) - calculateDiscount(discountPercent);
    }

    // ─── Display ──────────────────────────────────────────────────────────────

    public void displayCart() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        🛒  SHOPPING CART                            ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════╝");

        if (cart.isEmpty()) {
            System.out.println("  Cart is empty.\n");
            return;
        }

        System.out.printf("  %-4s | %-22s | %-12s | %-12s | %-8s | %s%n",
                "ID", "Product", "Category", "Price", "Qty", "Subtotal");
        System.out.println("  " + "─".repeat(80));

        for (Product p : cart) {
            System.out.println("  " + p);
        }

        System.out.println("  " + "─".repeat(80));
        System.out.printf("  Total Items  : %d%n", getTotalItems());
        System.out.printf("  Cart Total   : Rs.%.2f%n%n", calculateTotal());
    }

    // ─── Bill ─────────────────────────────────────────────────────────────────

    public void generateBill(double taxPercent, double discountPercent) throws CartException {
        if (cart.isEmpty()) throw new CartException("Cart is empty. Add products before generating bill.");

        double subtotal   = calculateTotal();
        double tax        = calculateTax(taxPercent);
        double discount   = calculateDiscount(discountPercent);
        double finalAmt   = subtotal + tax - discount;
        String timestamp  = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        String bill = buildBillString(subtotal, tax, discount, finalAmt, taxPercent, discountPercent, timestamp);

        System.out.println(bill);
        saveBillToFile(bill, timestamp);
        billNumber++;
    }

    private String buildBillString(double subtotal, double tax, double discount,
            double finalAmt, double taxPct, double discPct, String timestamp) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔══════════════════════════════════════════════╗\n");
        sb.append("║           🧾  PURCHASE BILL                  ║\n");
        sb.append("╚══════════════════════════════════════════════╝\n");
        sb.append(String.format("  Bill No   : #%04d%n", billNumber));
        sb.append(String.format("  Date/Time : %s%n", timestamp));
        sb.append("  " + "─".repeat(52) + "\n");
        sb.append(String.format("  %-22s | %-8s | %-10s%n", "Product", "Qty", "Subtotal"));
        sb.append("  " + "─".repeat(52) + "\n");

        for (Product p : cart) {
            sb.append(String.format("  %-22s | %-8d | Rs.%.2f%n",
                    p.getName(), p.getQuantity(), p.getSubtotal()));
        }

        sb.append("  " + "─".repeat(52) + "\n");
        sb.append(String.format("  Subtotal             : Rs.%.2f%n", subtotal));
        sb.append(String.format("  Tax (%.1f%%)           : Rs.%.2f%n", taxPct, tax));
        sb.append(String.format("  Discount (%.1f%%)      : Rs.%.2f%n", discPct, discount));
        sb.append("  " + "─".repeat(52) + "\n");
        sb.append(String.format("  TOTAL AMOUNT         : Rs.%.2f%n", finalAmt));
        sb.append("  " + "─".repeat(52) + "\n");
        sb.append("  Thank you for shopping! 🛍️\n");
        return sb.toString();
    }

    // ─── File I/O ─────────────────────────────────────────────────────────────

    private void saveBillToFile(String bill, String timestamp) throws CartException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(historyFilePath, true))) {
            writer.write("═".repeat(55));
            writer.newLine();
            writer.write(bill);
            writer.write("═".repeat(55));
            writer.newLine();
            System.out.println("✔  Bill saved to: " + historyFilePath);
        } catch (IOException e) {
            throw new CartException("Failed to save bill: " + e.getMessage());
        }
    }

    public void viewPurchaseHistory() throws CartException {
        File file = new File(historyFilePath);
        if (!file.exists() || file.length() == 0) {
            System.out.println("  No purchase history found.");
            return;
        }
        System.out.println("\n  ── Purchase History ──\n");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) System.out.println(line);
        } catch (IOException e) {
            throw new CartException("Failed to read history: " + e.getMessage());
        }
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────

    public void clearCart() {
        cart.clear();
        System.out.println("✔  Cart cleared.");
    }

    public int getTotalItems() {
        return cart.stream().mapToInt(Product::getQuantity).sum();
    }

    public boolean isEmpty() { return cart.isEmpty(); }

    private Optional<Product> findById(int id) {
        return cart.stream().filter(p -> p.getId() == id).findFirst();
    }

    private Optional<Product> findByName(String name) {
        return cart.stream().filter(p -> p.getName().equalsIgnoreCase(name)).findFirst();
    }

    public List<Product> getCart() { return new ArrayList<>(cart); }
}
