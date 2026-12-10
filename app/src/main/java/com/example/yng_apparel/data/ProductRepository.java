package com.example.yng_apparel.data;

import com.example.yng_apparel.model.CategoryId;
import com.example.yng_apparel.model.Product;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class ProductRepository {
    private ProductRepository() {}

    private static final List<Product> ALL = Collections.unmodifiableList(Arrays.asList(
            new Product("p01", "Oversize Tee Black", CategoryId.TSHIRT, 189000,
                    "Kaos oversize hitam dengan potongan longgar. Nyaman dipakai sehari-hari.", 0),
            new Product("p02", "Boxy Tee White", CategoryId.TSHIRT, 175000,
                    "Kaos boxy putih dengan bahu turun. Mudah dipadukan dengan outer apa pun.", 0),
            new Product("p03", "Graphic Tee Doodle", CategoryId.TSHIRT, 199000,
                    "Kaos dengan grafis doodle di bagian depan. Bahan lembut dan nyaman.", 0),
            new Product("p04", "Cargo Pants Olive", CategoryId.PANTS, 359000,
                    "Celana cargo hijau olive dengan saku samping yang lega.", 0),
            new Product("p05", "Straight Jeans Washed", CategoryId.PANTS, 389000,
                    "Jeans potongan lurus dengan efek washed yang santai.", 0),
            new Product("p06", "Jogger Pants Black", CategoryId.PANTS, 299000,
                    "Celana jogger hitam dengan karet di pinggang dan ujung kaki.", 0),
            new Product("p07", "Bomber Jacket Black", CategoryId.JACKET, 549000,
                    "Jaket bomber hitam dengan kerah rib dan resleting depan.", 0),
            new Product("p08", "Coach Jacket Navy", CategoryId.JACKET, 479000,
                    "Coach jacket navy berkancing dengan potongan rapi untuk berlapis.", 0),
            new Product("p09", "Eau de Parfum Noir", CategoryId.PERFUMES, 259000,
                    "Parfum beraroma woody dan musk yang hangat. Cocok untuk malam hari.", 0),
            new Product("p10", "Eau de Parfum Ember", CategoryId.PERFUMES, 259000,
                    "Parfum beraroma amber dengan sentuhan rempah manis.", 0),
            new Product("p11", "Bucket Hat Classic", CategoryId.ACCESSORIES, 129000,
                    "Topi bucket klasik yang melindungi dari terik matahari.", 0),
            new Product("p12", "Leather Belt Matte", CategoryId.ACCESSORIES, 149000,
                    "Ikat pinggang kulit finishing matte dengan gesper logam.", 0)
    ));

    public static List<Product> getAll() {
        return ALL;
    }

    /** Mengembalikan null kalau id tidak ditemukan. */
    public static Product getById(String id) {
        for (Product product : ALL) {
            if (product.getId().equals(id)) return product;
        }
        return null;
    }
}