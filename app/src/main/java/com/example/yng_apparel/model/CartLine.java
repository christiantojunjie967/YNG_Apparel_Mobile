package com.example.yng_apparel.model;

import java.util.List;

public final class CartLine {
    private final Product product;
    private final int quantity;

    public CartLine(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public int getSubtotal() { return product.getPrice() * quantity; }

    public static int sum(List<CartLine> lines) {
        int total = 0;
        for (CartLine line : lines) total += line.getSubtotal();
        return total;
    }
}