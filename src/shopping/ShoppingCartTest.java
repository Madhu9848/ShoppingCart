package shopping;

public class ShoppingCartTest {
    static int passed = 0, failed = 0;

    public static void main(String[] args) throws Exception {
        System.out.println("Running Shopping Cart Tests...\n");
        testAddProduct();
        testDuplicateProductMerges();
        testRemoveProduct();
        testInvalidRemove();
        testUpdateQuantity();
        testCalculateTotal();
        testEmptyBillThrows();
        testSaveToFile();
        testClearCart();
        System.out.printf("%n── Results: %d passed, %d failed ──%n", passed, failed);
    }

    static void testAddProduct() throws Exception {
        ShoppingCart c = new ShoppingCart("test_bill.txt");
        c.addProduct("Apple", 50, 3, "Fruit");
        assert_(c.getCart().size() == 1, "Add product");
    }

    static void testDuplicateProductMerges() throws Exception {
        ShoppingCart c = new ShoppingCart("test_bill.txt");
        c.addProduct("Apple", 50, 3, "Fruit");
        c.addProduct("Apple", 50, 2, "Fruit");
        assert_(c.getCart().get(0).getQuantity() == 5, "Duplicate product merges quantity");
    }

    static void testRemoveProduct() throws Exception {
        ShoppingCart c = new ShoppingCart("test_bill.txt");
        c.addProduct("Apple", 50, 3, "Fruit");
        int id = c.getCart().get(0).getId();
        c.removeProduct(id);
        assert_(c.isEmpty(), "Remove product");
    }

    static void testInvalidRemove() throws Exception {
        ShoppingCart c = new ShoppingCart("test_bill.txt");
        try {
            c.removeProduct(9999);
            assert_(false, "Invalid remove should throw");
        } catch (CartException e) {
            assert_(true, "Invalid remove throws exception");
        }
    }

    static void testUpdateQuantity() throws Exception {
        ShoppingCart c = new ShoppingCart("test_bill.txt");
        c.addProduct("Apple", 50, 3, "Fruit");
        int id = c.getCart().get(0).getId();
        c.updateQuantity(id, 10);
        assert_(c.getCart().get(0).getQuantity() == 10, "Update quantity");
    }

    static void testCalculateTotal() throws Exception {
        ShoppingCart c = new ShoppingCart("test_bill.txt");
        c.addProduct("Apple", 50, 2, "Fruit");
        c.addProduct("Mango", 80, 3, "Fruit");
        assert_(c.calculateTotal() == 340.0, "Calculate total");
    }

    static void testEmptyBillThrows() throws Exception {
        ShoppingCart c = new ShoppingCart("test_bill.txt");
        try {
            c.generateBill(18, 10);
            assert_(false, "Empty bill should throw");
        } catch (CartException e) {
            assert_(true, "Empty cart bill throws exception");
        }
    }

    static void testSaveToFile() throws Exception {
        ShoppingCart c = new ShoppingCart("test_save.txt");
        c.addProduct("Apple", 50, 2, "Fruit");
        c.generateBill(0, 0);
        java.io.File f = new java.io.File("test_save.txt");
        assert_(f.exists() && f.length() > 0, "Bill saved to file");
        f.delete();
    }

    static void testClearCart() throws Exception {
        ShoppingCart c = new ShoppingCart("test_bill.txt");
        c.addProduct("Apple", 50, 2, "Fruit");
        c.clearCart();
        assert_(c.isEmpty(), "Clear cart");
    }

    static void assert_(boolean condition, String name) {
        if (condition) { System.out.println("  ✔ PASS — " + name); passed++; }
        else           { System.out.println("  ✘ FAIL — " + name); failed++; }
    }
}
