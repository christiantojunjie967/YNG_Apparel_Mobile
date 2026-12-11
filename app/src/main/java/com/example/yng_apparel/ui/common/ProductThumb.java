package com.example.yng_apparel.ui.common;

import android.view.View;
import android.widget.ImageView;

import androidx.core.content.ContextCompat;

import com.example.yng_apparel.data.CategoryRepository;
import com.example.yng_apparel.model.Category;
import com.example.yng_apparel.model.Product;

public final class ProductThumb {
    private ProductThumb() {}

    public static void bind(Product product, View box, ImageView image, View placeholder) {

        Category category = CategoryRepository.getById(
                box.getContext(),
                product.getCategoryId()
        );

        box.setBackgroundColor(
                ContextCompat.getColor(box.getContext(), category.getTintRes())
        );

        boolean hasImage = product.getImageRes() != 0;

        if (hasImage) {
            image.setImageResource(product.getImageRes());
        }

        image.setVisibility(hasImage ? View.VISIBLE : View.GONE);
        placeholder.setVisibility(hasImage ? View.GONE : View.VISIBLE);
    }
}