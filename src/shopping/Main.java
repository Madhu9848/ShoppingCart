package shopping;

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final ShoppingCart cart = new ShoppingCart("purchase_history.txt");

    public static void main(String[] args) {
        printBanner();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> addProduct();
                case "2" -> removeProduct();
                case "3" -> updateQuantity();
                case "4" -> cart.displayCart();
                case "5" -> generateBill();
                case "6" -> viewHistory();
                case "7" -> cart.clearCart();
                case "8" -> { running = false; System.out.println("\nThank you! Goodbye! 👋\n"); }
                default  -> System.out.println("  ⚠  Invalid option.\n");
            }
        }
        sc.close();
    }

    static void printBanner() {
        System.out.println();
        System.out.println("  ███████╗██╗  ██╗ ██████╗ ██████╗ ");
        System.out.println("  ██╔════╝██║  ██║██╔═══██╗██╔══██╗");
        System.out.println("  ███████╗███████║██║   ██║██████╔╝");
        System.out.println("  ╚════██║██╔══██║██║   ██║██╔═══╝ ");
        System.out.println("  ███████║██║  ██║╚██████╔╝██║     ");
        System.out.println("  ╚══════╝╚═╝  ╚═╝ ╚═════╝ ╚═╝     ");
        System.out.println("      SHOPPING CART SYSTEM  v1.0");
        System.out.println("  ──────────────────────────────────");
    }

    static void printMenu() {
        System.out.println("  ┌────────────────────────────────┐");
        System.out.println("  │          MAIN MENU             │");
        System.out.println("  ├────────────────────────────────┤");
        System.out.println("  │  1. Add Product to Cart        │");
        System.out.println("  │  2. Remove Product             │");
        System.out.println("  │  3. Update Quantity            │");
        System.out.println("  │  4. View Cart                  │");
        System.out.println("  │  5. Generate Bill              │");
        System.out.println("  │  6. View Purchase History      │");
        System.out.println("  │  7. Clear Cart                 │");
        System.out.println("  │  8. Exit                       │");
        System.out.println("  └────────────────────────────────┘");
    }

    static void addProduct() {
        System.out.println("\n  ── Add Product ──");
        try {
            String name     = prompt("  Product Name");
            double price    = Double.parseDouble(prompt("  Price (Rs.)"));
            int    qty      = Integer.parseInt(prompt("  Quantity"));
            String category = prompt("  Category (e.g. Electronics, Food)");
            cart.addProduct(name, price, qty, category);
        } catch (CartException e) {
            System.out.println("  ✘ " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("  ✘ Invalid number entered.");
        }
        System.out.println();
    }

    static void removeProduct() {
        System.out.println("\n  ── Remove Product ──");
        cart.displayCart();
        try {
            int id = Integer.parseInt(prompt("  Enter Product ID to remove"));
            cart.removeProduct(id);
        } catch (CartException e) {
            System.out.println("  ✘ " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("  ✘ Invalid ID.");
        }
        System.out.println();
    }

    static void updateQuantity() {
        System.out.println("\n  ── Update Quantity ──");
        cart.displayCart();
        try {
            int id  = Integer.parseInt(prompt("  Enter Product ID"));
            int qty = Integer.parseInt(prompt("  New Quantity"));
            cart.updateQuantity(id, qty);
        } catch (CartException e) {
            System.out.println("  ✘ " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("  ✘ Invalid input.");
        }
        System.out.println();
    }

    static void generateBill() {
        System.out.println("\n  ── Generate Bill ──");
        try {
            double tax      = Double.parseDouble(prompt("  Tax percentage (e.g. 18 for 18%)"));
            double discount = Double.parseDouble(prompt("  Discount percentage (0 for none)"));
            cart.generateBill(tax, discount);
        } catch (CartException e) {
            System.out.println("  ✘ " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("  ✘ Invalid input.");
        }
        System.out.println();
    }

    static void viewHistory() {
        try { cart.viewPurchaseHistory(); }
        catch (CartException e) { System.out.println("  ✘ " + e.getMessage()); }
    }

    static String prompt(String msg) {
        System.out.print(msg + ": ");
        return sc.nextLine();
    }
}
