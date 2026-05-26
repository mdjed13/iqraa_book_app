package com.example.commerce;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {


    private RecyclerView recyclerView;
    private Button btnMenu, btnViewCart, btnLogout;
    private SearchView searchBar; // Corrected to SearchView
    private ProductAdapter adapter;


    private List<Product> books;
    // Static list initialized immediately to prevent NullPointerException
    public static List<Product> allBooksStatic = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        // 1. Initialize Views
        recyclerView = findViewById(R.id.recyclerViewProducts);
        btnMenu = findViewById(R.id.btnMenu);
        searchBar = findViewById(R.id.searchBar);
        btnViewCart = findViewById(R.id.btnViewCart);
        btnLogout = findViewById(R.id.btnLogout);


        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        // 2. Initialize Data
        books = new ArrayList<>();
        loadBooks(); // Separate method to keep it clean
        allBooksStatic = books;


        // 3. Setup Adapter
        adapter = new ProductAdapter(books);
        recyclerView.setAdapter(adapter);


        // 4. Search Bar Logic
        searchBar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }


            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return true;
            }
        });


        // 5. Navigation Buttons
        btnViewCart.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));


        btnLogout.setOnClickListener(v -> {
            // Calling the helper method from your separate file
            DialogHelper.showConfirmDialog(
                    this,
                    "Logout",
                    "Are you sure you want to exit the store?",
                    () -> {
                        // This code runs only if the user clicks "Confirm"
                        startActivity(new Intent(MainActivity.this, LoginActivity.class));
                        finish();
                    }
            );
        });


        //  Menu
        btnMenu.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(MainActivity.this, btnMenu);
            popup.getMenu().add("Categories");
            popup.getMenu().add("About App");


            popup.setOnMenuItemClickListener(item -> {
                if (item.getTitle().equals("Categories")) {
                    startActivity(new Intent(this, CategoryActivity.class));
                } else {
                    Toast.makeText(this, "Iqraa Store v1.0", Toast.LENGTH_SHORT).show();
                }
                return true;
            });
            popup.show();
        });
    }


    private void loadBooks() {
        books.add(new Product("Nedjma", "Kateb Yacine", "Historical", "A fragmented story symbolizing Algeria...", "1800 DA", R.drawable.nedjma));
        books.add(new Product("Memory in the Flesh", "Ahlam Mosteghanemi", "Romantic", "A passionate love story...", "1500 DA", R.drawable.dakirat));
        books.add(new Product("Fatetni Salat", "Islam Gamal", "Religious", "Importance of prayer...", "900 DA", R.drawable.fatetni));
        books.add(new Product("Chaos of the Senses", "Ahlam Mosteghanemi", "Psychological", "Exploring identity...", "1600 DA", R.drawable.chaos));
        books.add(new Product("La Colline oubliée", "Mouloud Mammeri", "Cultural", "Traditions in a Kabyle village...", "1300 DA", R.drawable.coline));
        books.add(new Product("Timimoun", "Rachid Boudjedra", "Psychological", " A man retreats into isolation, reflecting on power, exile, and inner conflict", "1000 DA", R.drawable.timimoun));
        books.add(new Product("Nos richesses", "Kaouther Adimi", " Literary fiction", " he story of a historic Algiers bookstore and the people connected to it", "1000 DA", R.drawable.richesse));
        books.add(new Product("Conditions de la renaissance ", "Malek Bennabi", "Philosophy", " Explains why societies decline and how they can rebuild intellectually and morally", "1000 DA", R.drawable.renaissance));
        books.add(new Product(" Le Phénomène coranique", "Malek Bennabi", "Psychological", " A thoughtful analysis of the Qur’an’s message and its impact on civilization", "1000 DA", R.drawable.phenomene));
        books.add(new Product("Le Quai aux fleurs ne répond plus", "Malek Haddad ", "Existential", "  A man struggles with identity, exile, and writing in a foreign language", "1000 DA", R.drawable.le_quai));
        books.add(new Product("L’Incendie", "Mohammed Dib ", "Historical", " Rising tensions and awareness among Algerians as resistance begins to form", "1000 DA", R.drawable.incendie));
        books.add(new Product("Le Fils du pauvre", "Mouloud Feraoun ", " Autobiographical", " A boy from a poor village struggles for education and dignity under difficult conditions", "1000 DA", R.drawable.le_fils));
        books.add(new Product("Le Fleuve détourné", " Rachid Mimouni", "Political", "  A man returns to a corrupt society that no longer reflects the ideals of independence", "1000 DA", R.drawable.fleuve));
        books.add(new Product("Femmes d’Alger dans leur appartement ", "Assia Djebar ", "Historical", " Stories of Algerian women navigating tradition, war, and freedom", "1000 DA", R.drawable.femme16));
        books.add(new Product("Fatetni Salat - فاتتني صلاة", "Islam Djamel ", "Religious", " The book emphasizes the importance of prayer in a Muslim’s life", "600 DA", R.drawable.fatetni));
        books.add(new Product("Les Contes de Si Djeha", ". ", "Humour", "  Clever and humorous tales teaching life lessons through the character Djeha", "500 DA", R.drawable.djeha));
        books.add(new Product("Le Dîwân d’Esbarṭa", "Abdelouahab Aissaoui ", " Historical fiction", "  Multiple voices narrate different eras of Algerian history across centuries", "2000 DA", R.drawable.diwan));
        books.add(new Product("Le Quai aux fleurs ne répond plus", "Malek Haddad ", "Existential", "  A man struggles with identity, exile, and writing in a foreign language", "1000 DA", R.drawable.le_quai));
        books.add(new Product("Harry Potter et la Chambre des Secrets", "J.K. Rowling", "Fantasy", "The second year at Hogwarts brings new adventures and dangers.", "2500 DA", R.drawable.potter1));
        books.add(new Product("Harry Potter et le Prisonnier d'Azkaban", "J.K. Rowling", "Fantasy", "Harry discovers secrets about his past and faces the escaped prisoner Sirius Black.", "2600 DA", R.drawable.potter2));
        books.add(new Product("Harry Potter et la Coupe de Feu", "J.K. Rowling", "Fantasy", "Harry competes in the Triwizard Tournament while dark forces rise.", "2800 DA", R.drawable.potter3));
        books.add(new Product("King of Pride", "Ana Huang", "Romance", "A steamy romance full of twists and emotional tension.", "2200 DA", R.drawable.pride));
        books.add(new Product("Chasing Jade", "Tuan Zi Lai Xi- 团子来袭", "Romance", "A story about love, secrets, and chasing your dreams.", "2000 DA", R.drawable.jade));
        books.add(new Product("The Fellowship of the Ring", "J.R.R. Tolkien", "Fantasy", "The first part of the epic Lord of the Rings trilogy, following Frodo's journey.", "3000 DA", R.drawable.rings1));
        books.add(new Product("Pride and Prejudice", "Jane Austen", "Classic", "A story of love, manners, and social standing in 19th century England.", "2200 DA", R.drawable.pp));
        books.add(new Product("The Handmaid's Tale", "Margaret Atwood", "Dystopian", "A chilling tale of a totalitarian society where women have lost all rights.", "2500 DA", R.drawable.maid));
        books.add(new Product("Gone Girl", "Gillian Flynn", "Thriller", "A gripping psychological thriller about a marriage gone terribly wrong.", "2300 DA", R.drawable.gone));
        books.add(new Product("Les ailes brisées (الأجنحة المتكسرة)", "جبران خليل جبران", "Drama", "A poignant story about dreams, struggles, and resilience.", "2000 DA", R.drawable.gi));
    }


    private void filter(String text) {
        List<Product> filtered = new ArrayList<>();
        for (Product p : books) {
            if (p.getTitle().toLowerCase().contains(text.toLowerCase())) {
                filtered.add(p);
            }
        }
        adapter.filterList(filtered);
    }


    public static List<Product> getAllBooks() {
        return allBooksStatic;
    }
}

