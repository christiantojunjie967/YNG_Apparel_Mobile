package com.example.yng_apparel.ui.checkout;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.CartRepository;
import com.example.yng_apparel.data.ProductRepository;
import com.example.yng_apparel.databinding.ContentCheckoutBinding;
import com.example.yng_apparel.model.CartLine;
import com.example.yng_apparel.model.Product;
import com.example.yng_apparel.ui.cart.CartLineAdapter;
import com.example.yng_apparel.ui.common.ScreenActivity;
import com.example.yng_apparel.util.PriceFormatter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CheckoutActivity extends ScreenActivity {
    private static final String EXTRA_BUY_NOW_ID = "buy_now_id";

    private ContentCheckoutBinding binding;

    /** buyNowProductId null = checkout seluruh keranjang. */
    public static void open(Context context, @Nullable String buyNowProductId) {
        Intent intent = new Intent(context, CheckoutActivity.class);
        if (buyNowProductId != null) intent.putExtra(EXTRA_BUY_NOW_ID, buyNowProductId);
        context.startActivity(intent);
    }

    @Override
    protected int titleRes() {
        return R.string.checkout_title;
    }

    @Override
    protected View onCreateContent(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent) {
        binding = ContentCheckoutBinding.inflate(inflater, parent, false);
        return binding.getRoot();
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String buyNowId = getIntent().getStringExtra(EXTRA_BUY_NOW_ID);
        List<CartLine> lines = loadLines(buyNowId);
        if (lines.isEmpty()) {
            finish();
            return;
        }

        CartLineAdapter adapter = new CartLineAdapter(false, null);
        binding.orderList.setLayoutManager(new LinearLayoutManager(this));
        binding.orderList.setAdapter(adapter);
        adapter.submit(lines);

        int total = CartLine.sum(lines);
        binding.totalBar.totalValue.setText(PriceFormatter.format(total));
        binding.totalBar.actionButton.setText(R.string.checkout_pay);
        binding.totalBar.actionButton.setOnClickListener(v ->
                PaymentActivity.open(this, total, buyNowId != null));
    }

    private List<CartLine> loadLines(@Nullable String buyNowId) {
        if (buyNowId == null) return CartRepository.getLines(this);
        Product product = ProductRepository.getById(this, buyNowId);
        if (product == null) return new ArrayList<>();
        return Collections.singletonList(new CartLine(product, 1));
    }
}