package com.example.commerce;


import android.os.Bundle;
import android.util.Log;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import java.util.ArrayList;
import java.util.List;


public class CategoryProductsActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_product);


        RecyclerView recyclerView = findViewById(R.id.recyclerCategory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        String category = getIntent().getStringExtra("category");


        List<Product> filtered = new ArrayList<>();



        for (Product p : MainActivity.getAllBooks()) {


            Log.d("DEBUG", "Book: " + p.getTitle() + " | Category: " + p.getCategory());
            Log.d("DEBUG", "Selected Category: " + category);


            if (p.getCategory() != null &&
                    p.getCategory().trim().equalsIgnoreCase(category.trim())) {


                filtered.add(p);
            }
        }


        recyclerView.setAdapter(new ProductAdapter(filtered));
    }
}



