package com.example.commerce;

public class Product {
    private String title;
    private String author;
    private String category;
    private String description;
    private String price;
    private int imageResource;

    public Product(String title, String author, String category, String description, String price, int imageResource) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.description = description;
        this.price = price;
        this.imageResource = imageResource;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getPrice() { return price; }
    public int getImageResource() { return imageResource; }
}