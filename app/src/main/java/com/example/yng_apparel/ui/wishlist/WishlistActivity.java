package com.example.yng_apparel.ui.wishlist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.WishlistRepository;
import com.example.yng_apparel.databinding.ContentWishlistBinding;
import com.example.yng_apparel.model.Product;
import com.example.yng_apparel.ui.common.GridSpacingDecoration;
import com.example.yng_apparel.ui.common.ScreenActivity;
import com.example.yng_apparel.ui.detail.ProductDetailActivity;
import com.example.yng_apparel.ui.search.ProductAdapter;

import java.util.ArrayList;
import java.util.List;

public class WishlistActivity extends ScreenActivity {
    private static final int SPAN_COUNT = 2;

    private ContentWishlistBinding binding;
    private ProductAdapter adapter;

    @Override
    protected int titleRes() {
        return R.string.wishlist_title;
    }

    @Override
    protected View onCreateContent(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent) {
        binding = ContentWishlistBinding.inflate(inflater, parent, false);
        return binding.getRoot();
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int gap = getResources().getDimensionPixelSize(R.dimen.grid_gap);
        int edge = getResources().getDimensionPixelSize(R.dimen.screen_padding);

        adapter = new ProductAdapter(product -> ProductDetailActivity.open(this, product.getId()));
        binding.wishlistList.setLayoutManager(new GridLayoutManager(this, SPAN_COUNT));
        binding.wishlistList.addItemDecoration(new GridSpacingDecoration(SPAN_COUNT, gap, edge));
        binding.wishlistList.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Dimuat ulang tiap kembali ke layar ini, supaya perubahan dari halaman detail ikut tampil.
        List<Product> products = WishlistRepository.getProducts(this);
        adapter.submitList(new ArrayList<>(products));
        binding.emptyMessage.setVisibility(products.isEmpty() ? View.VISIBLE : View.GONE);
    }
}