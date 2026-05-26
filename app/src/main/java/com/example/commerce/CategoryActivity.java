package com.example.commerce;




import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;




import androidx.appcompat.app.AppCompatActivity;




public class CategoryActivity extends AppCompatActivity {




    String[] categories = {
            "Historical", "Romance", "Fantasy",
            "Religious", "Thriller", "Classic"
    };




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);




        ListView listView = findViewById(R.id.listCategories);




        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, categories);




        listView.setAdapter(adapter);




        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, CategoryProductsActivity.class);
            intent.putExtra("category", categories[position]);
            startActivity(intent);
        });
    }
}



