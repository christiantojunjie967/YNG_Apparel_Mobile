package com.example.yng_apparel.model;

import androidx.annotation.DrawableRes;

public final class Product {
    private final String id;
    private final String name;
    private final CategoryId categoryId;
    private final int price; // dalam rupiah
    private final String description;
    @DrawableRes private final int imageRes; // 0 = belum ada gambar

    public Product(String id, String name, CategoryId categoryId, int price,
                   String description, @DrawableRes int imageRes) {
        this.id = id;
        this.name = name;
        this.categoryId = categoryId;
        this.price = price;
        this.description = description;
        this.imageRes = imageRes;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public CategoryId getCategoryId() { return categoryId; }
    public int getPrice() { return price; }
    public String getDescription() { return description; }
    @DrawableRes public int getImageRes() { return imageRes; }
}