package com.example.yng_apparel.ui.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.CartRepository;
import com.example.yng_apparel.data.CategoryRepository;
import com.example.yng_apparel.data.ProductRepository;
import com.example.yng_apparel.data.WishlistRepository;
import com.example.yng_apparel.databinding.ContentProductDetailBinding;
import com.example.yng_apparel.model.Product;
import com.example.yng_apparel.ui.checkout.CheckoutActivity;
import com.example.yng_apparel.ui.common.ProductThumb;
import com.example.yng_apparel.ui.common.ScreenActivity;
import com.example.yng_apparel.util.PriceFormatter;

public class ProductDetailActivity extends ScreenActivity {
    private static final String EXTRA_PRODUCT_ID = "product_id";

    private ContentProductDetailBinding binding;
    private Product product;

    public static void open(Context context, String productId) {
        context.startActivity(new Intent(context, ProductDetailActivity.class)
                .putExtra(EXTRA_PRODUCT_ID, productId));
    }

    @Override
    protected int titleRes() {
        return R.string.detail_title;
    }

    @Override
    protected View onCreateContent(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent) {
        binding = ContentProductDetailBinding.inflate(inflater, parent, false);
        return binding.getRoot();
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        product = ProductRepository.getById(
                this,
                getIntent().getStringExtra(EXTRA_PRODUCT_ID)
        );
        if (product == null) {
            finish();
            return;
        }
        showProduct();
        setupActions();
        refreshWishlistIcon();
    }

    private void showProduct() {
        ProductThumb.bind(product, binding.thumb, binding.thumbImage, binding.thumbPlaceholder);
        binding.name.setText(product.getName());
        binding.category.setText(
                CategoryRepository.getById(this, product.getCategoryId()).getLabel()
        );
        binding.price.setText(PriceFormatter.format(product.getPrice()));
        binding.description.setText(product.getDescription());
    }

    private void setupActions() {
        binding.btnWishlist.setOnClickListener(v -> {
            boolean added = WishlistRepository.toggle(this, product.getId());
            refreshWishlistIcon();
            showToast(added ? R.string.detail_added_wishlist : R.string.detail_removed_wishlist);
        });
        binding.btnAddCart.setOnClickListener(v -> {
            CartRepository.add(this, product.getId());
            showToast(R.string.detail_added_cart);
        });
        binding.btnBuy.setOnClickListener(v -> CheckoutActivity.open(this, product.getId()));
    }

    private void refreshWishlistIcon() {
        boolean saved = WishlistRepository.contains(this, product.getId());
        binding.btnWishlist.setImageResource(
                saved ? R.drawable.ic_favorite_filled : R.drawable.ic_favorite_border);
    }
}