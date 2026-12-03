package com.example.yng_apparel.data;

import com.example.yng_apparel.model.CategoryId;
import com.example.yng_apparel.model.Product;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class ProductRepository {
    private ProductRepository() {}

    private static final List<Product> ALL = Collections.unmodifiableList(Arrays.asList(
            new Product("p01", "Oversize Tee Black", CategoryId.TSHIRT, 189000, 0),
            new Product("p02", "Boxy Tee White", CategoryId.TSHIRT, 175000, 0),
            new Product("p03", "Graphic Tee Doodle", CategoryId.TSHIRT, 199000, 0),
            new Product("p04", "Cargo Pants Olive", CategoryId.PANTS, 359000, 0),
            new Product("p05", "Straight Jeans Washed", CategoryId.PANTS, 389000, 0),
            new Product("p06", "Jogger Pants Black", CategoryId.PANTS, 299000, 0),
            new Product("p07", "Bomber Jacket Black", CategoryId.JACKET, 549000, 0),
            new Product("p08", "Coach Jacket Navy", CategoryId.JACKET, 479000, 0),
            new Product("p09", "Eau de Parfum Noir", CategoryId.PERFUMES, 259000, 0),
            new Product("p10", "Eau de Parfum Ember", CategoryId.PERFUMES, 259000, 0),
            new Product("p11", "Bucket Hat Classic", CategoryId.ACCESSORIES, 129000, 0),
            new Product("p12", "Leather Belt Matte", CategoryId.ACCESSORIES, 149000, 0)
    ));

    public static List<Product> getAll() {
        return ALL;
    }
}
