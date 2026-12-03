
package com.example.yng_apparel.fragments;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.yng_apparel.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProductsFragment extends Fragment {

    private TextView categoryTitle;
    private LinearLayout productList;

    private final List<Product> products = Arrays.asList(
            new Product("Oversized T-Shirt", "T-Shirt", 150000),
            new Product("Basic T-Shirt", "T-Shirt", 100000),
            new Product("Classic Hoodie", "Hoodie", 250000),
            new Product("Oversized Hoodie", "Hoodie", 300000),
            new Product("Cargo Pants", "Pants", 200000),
            new Product("Jogger Pants", "Pants", 180000)
    );

    public ProductsFragment() {
        super(R.layout.fragment_products);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState
    ) {
        super.onViewCreated(view, savedInstanceState);

        categoryTitle = view.findViewById(R.id.txt_category_title);
        productList = view.findViewById(R.id.product_list);

        filterProducts("All");
    }

    private void filterProducts(String category) {

        productList.removeAllViews();

        categoryTitle.setText(
                category.equals("All") ? "All Products" : category
        );

        for (Product product : products) {

            if (category.equals("All") ||
                    product.category.equals(category)) {

                TextView item = new TextView(requireContext());

                item.setText(
                        product.name + " - Rp" + product.price
                );

                item.setTextSize(16);
                item.setTextColor(Color.BLACK);
                item.setPadding(16, 20, 16, 20);

                productList.addView(item);
            }
        }
    }

    private void showCategoryPopup(View anchor) {

        View popupView = LayoutInflater.from(requireContext())
                .inflate(R.layout.layout_category_popup, null);

        PopupWindow popupWindow = new PopupWindow(
                popupView,
                dpToPx(200),
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
        );

        popupWindow.setBackgroundDrawable(
                new ColorDrawable(Color.WHITE)
        );

        popupWindow.setOutsideTouchable(true);

        popupView.findViewById(R.id.category_all)
                .setOnClickListener(v -> {
                    filterProducts("All");
                    popupWindow.dismiss();
                });

        popupView.findViewById(R.id.category_tshirt)
                .setOnClickListener(v -> {
                    filterProducts("T-Shirt");
                    popupWindow.dismiss();
                });

        popupView.findViewById(R.id.category_hoodie)
                .setOnClickListener(v -> {
                    filterProducts("Hoodie");
                    popupWindow.dismiss();
                });

        popupView.findViewById(R.id.category_pants)
                .setOnClickListener(v -> {
                    filterProducts("Pants");
                    popupWindow.dismiss();
                });

        popupWindow.showAsDropDown(anchor);
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources()
                .getDisplayMetrics().density);
    }

    public void openCategoryPopup(View anchor) {
        showCategoryPopup(anchor);
    }

    private static class Product {

        String name;
        String category;
        int price;

        Product(String name, String category, int price) {
            this.name = name;
            this.category = category;
            this.price = price;
        }
    }
}
