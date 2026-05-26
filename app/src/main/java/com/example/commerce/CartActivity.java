package com.example.commerce;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class CartActivity extends AppCompatActivity {

    private TextView txtTotal;
    private Button btnCheckout;
    private RecyclerView recyclerView;
    // Use a specific CartAdapter if you have one, otherwise keep ProductAdapter for now
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        // 1. Initialize Views
        txtTotal = findViewById(R.id.txtTotalAmount);
        btnCheckout = findViewById(R.id.btnCheckout);
        Button btnBackHome = findViewById(R.id.btnBackHome);
        recyclerView = findViewById(R.id.recyclerViewCart);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 2. Setup List
        adapter = new ProductAdapter(CartManager.getCartItems());
        recyclerView.setAdapter(adapter);

        updateTotal();


        btnCheckout.setOnClickListener(v -> {
            if (CartManager.getCartItems().isEmpty()) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
            } else {
                // Using your separate DialogHelper class!
                DialogHelper.showConfirmDialog(
                        this,
                        "Confirm Purchase",
                        "Total Amount: " + CartManager.getTotalPrice() + " DA\nDo you want to complete your order?",
                        () -> {
                            // This runs if they click "Confirm"
                            Toast.makeText(this, "Purchase successful! Thank you for shopping at Iqraa.", Toast.LENGTH_LONG).show();
                            CartManager.clearCart();
                            updateTotal();
                            finish(); // Go back to MainActivity
                        }
                );
            }
        });

        // BACK BUTTON
        btnBackHome.setOnClickListener(v -> finish());
    }

    public void updateTotal() {
        int total = CartManager.getTotalPrice();
        txtTotal.setText(total + " DA");
    }
}