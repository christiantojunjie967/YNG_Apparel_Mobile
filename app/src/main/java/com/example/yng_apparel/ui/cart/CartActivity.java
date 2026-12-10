package com.example.yng_apparel.ui.cart;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.CartRepository;
import com.example.yng_apparel.databinding.ContentCartBinding;
import com.example.yng_apparel.model.CartLine;
import com.example.yng_apparel.ui.checkout.CheckoutActivity;
import com.example.yng_apparel.ui.common.ScreenActivity;
import com.example.yng_apparel.util.PriceFormatter;

import java.util.List;

public class CartActivity extends ScreenActivity {
    private ContentCartBinding binding;
    private CartLineAdapter adapter;

    @Override
    protected int titleRes() {
        return R.string.cart_title;
    }

    @Override
    protected View onCreateContent(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent) {
        binding = ContentCartBinding.inflate(inflater, parent, false);
        return binding.getRoot();
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adapter = new CartLineAdapter(true, (product, newQuantity) -> {
            CartRepository.setQuantity(this, product.getId(), newQuantity);
            refresh();
        });
        binding.cartList.setLayoutManager(new LinearLayoutManager(this));
        binding.cartList.setAdapter(adapter);

        binding.totalBar.actionButton.setText(R.string.cart_checkout);
        binding.totalBar.actionButton.setOnClickListener(v -> CheckoutActivity.open(this, null));
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        List<CartLine> lines = CartRepository.getLines(this);
        adapter.submit(lines);

        boolean empty = lines.isEmpty();
        binding.emptyMessage.setVisibility(empty ? View.VISIBLE : View.GONE);
        binding.totalBar.getRoot().setVisibility(empty ? View.GONE : View.VISIBLE);
        binding.totalBar.totalValue.setText(PriceFormatter.format(CartLine.sum(lines)));
    }
}