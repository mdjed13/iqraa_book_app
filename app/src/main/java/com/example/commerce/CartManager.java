package com.example.commerce;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    public static List<Product> cartItems = new ArrayList<>();

    public static void addBook(Product book) {
        cartItems.add(book);
    }

    public static void removeBook(Product book) {
        cartItems.remove(book);
    }

    public static List<Product> getCartItems() {
        return cartItems;
    }

    public static int getTotalPrice() {
        int total = 0;
        for (Product book : cartItems) {
            String numericPrice = book.getPrice().replaceAll("[^0-9]", "");
            if (!numericPrice.isEmpty()) {
                total += Integer.parseInt(numericPrice);
            }
        }
        return total;
    }

    // Add this method
    public static void clearCart() {
        cartItems.clear();
    }
}