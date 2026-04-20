# 🛒 Shopping Cart System — Java Console Application

A fully-featured console-based shopping cart built in Java, demonstrating ArrayList, OOP, File I/O, and Exception Handling.

## 🧠 Concepts Demonstrated

| Concept | Where Used |
|---|---|
| `ArrayList<Product>` | Stores cart items dynamically |
| OOP (Class Design) | `Product`, `ShoppingCart`, `CartException` |
| Exception Handling | Custom `CartException`, try-catch throughout |
| File I/O | `BufferedWriter` appends bills to `purchase_history.txt` |
| Java Streams | Total calculation, search by ID/name |
| Method Design | Add, Remove, Update, Calculate, Generate Bill |

## 📁 Project Structure

```
ShoppingCart/
├── src/
│   └── shopping/
│       ├── Product.java           # Data model (OOP)
│       ├── ShoppingCart.java      # Core logic (ArrayList, File I/O)
│       ├── CartException.java     # Custom exception
│       ├── Main.java              # Console UI
│       └── ShoppingCartTest.java  # Unit tests
└── README.md
```

## ✨ Features

- ✅ Add product to cart (auto-merges duplicates)
- ✅ Remove product by ID
- ✅ Update quantity
- ✅ Calculate total with tax & discount
- ✅ Generate formatted bill
- ✅ Save purchase history to file
- ✅ View purchase history
- ✅ Clear cart

## 🚀 How to Run

```bash
cd ShoppingCart/src
javac shopping/*.java
java shopping.Main
```

### Run Tests
```bash
java shopping.ShoppingCartTest
```

## 💡 Key Design Decisions

1. **`ArrayList` over Array** — Dynamic sizing; no fixed limit on cart items
2. **Stream-based search** — Clean `findById()` and `findByName()` using Optional
3. **Auto-merge duplicates** — Adding same product increases quantity instead of creating duplicate
4. **Append mode file writing** — Bills accumulate in history file across sessions
5. **Custom Exception** — Separates cart-domain errors from generic exceptions
