package com.example.commerce;


import android.app.AlertDialog;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import java.util.List;


public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {


    private List<Product> productList;


    public ProductAdapter(List<Product> productList) {
        this.productList = productList;
    }


    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product book = productList.get(position);


        holder.name.setText(book.getTitle());
        holder.author.setText(book.getAuthor());
        holder.price.setText(book.getPrice());
        holder.image.setImageResource(book.getImageResource());


        // 🛒 If in CartActivity → REMOVE behavior
        if (holder.itemView.getContext() instanceof CartActivity) {
            holder.btnBuy.setText("Remove");
            holder.btnBuy.setBackgroundColor(Color.RED);


            holder.btnBuy.setOnClickListener(v -> {
                new AlertDialog.Builder(v.getContext())
                        .setTitle("Remove Item")
                        .setMessage("Remove " + book.getTitle() + " from cart?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            CartManager.removeBook(book);
                            notifyDataSetChanged();


                            ((CartActivity) holder.itemView.getContext()).updateTotal();


                            Toast.makeText(v.getContext(),
                                    "Removed from cart",
                                    Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            });


        } else {
            // 🛍 Normal shop → ADD TO CART
            holder.btnBuy.setText("Buy Now");
            holder.btnBuy.setBackgroundColor(Color.parseColor("#FF9800"));


            holder.btnBuy.setOnClickListener(v -> {
                new AlertDialog.Builder(v.getContext())
                        .setTitle("Add to Cart")
                        .setMessage("Add " + book.getTitle() + " to cart?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            CartManager.addBook(book);


                            Toast.makeText(v.getContext(),
                                    "Added to cart!",
                                    Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("No", null)
                        .show();
            });
        }
    }


    @Override
    public int getItemCount() {
        return productList.size();
    }


    public void filterList(List<Product> filteredList) {
        productList = filteredList;
        notifyDataSetChanged();
    }


    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView name, author, price;
        ImageView image;
        Button btnBuy;


        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);


            name = itemView.findViewById(R.id.txtProductName);
            author = itemView.findViewById(R.id.txtProductAuthor);
            price = itemView.findViewById(R.id.txtProductPrice);
            image = itemView.findViewById(R.id.imgProduct);
            btnBuy = itemView.findViewById(R.id.btnAddToCart);
        }
    }
}

