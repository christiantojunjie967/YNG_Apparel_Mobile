package com.example.yng_apparel.ui.checkout;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.yng_apparel.MainActivity;
import com.example.yng_apparel.R;
import com.example.yng_apparel.data.AssetResources;
import com.example.yng_apparel.data.CartRepository;
import com.example.yng_apparel.databinding.ContentPaymentBinding;
import com.example.yng_apparel.ui.common.ScreenActivity;
import com.example.yng_apparel.util.PriceFormatter;

public class PaymentActivity extends ScreenActivity {
    private static final String EXTRA_TOTAL = "total";
    private static final String EXTRA_BUY_NOW = "buy_now";

    private ContentPaymentBinding binding;

    public static void open(Context context, int total, boolean buyNow) {
        context.startActivity(new Intent(context, PaymentActivity.class)
                .putExtra(EXTRA_TOTAL, total)
                .putExtra(EXTRA_BUY_NOW, buyNow));
    }

    @Override
    protected int titleRes() {
        return R.string.payment_title;
    }

    @Override
    protected View onCreateContent(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent) {
        binding = ContentPaymentBinding.inflate(inflater, parent, false);
        return binding.getRoot();
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int total = getIntent().getIntExtra(EXTRA_TOTAL, 0);
        boolean buyNow = getIntent().getBooleanExtra(EXTRA_BUY_NOW, false);

        if (AssetResources.QRIS_IMAGE != 0) {
            binding.qrisImage.setImageResource(AssetResources.QRIS_IMAGE);
            binding.qrisImage.setVisibility(View.VISIBLE);
            binding.qrisPlaceholder.setVisibility(View.GONE);
        }

        binding.totalBar.totalValue.setText(PriceFormatter.format(total));
        binding.totalBar.actionButton.setText(R.string.payment_done);
        binding.totalBar.actionButton.setOnClickListener(v -> finishOrder(buyNow));
    }

    private void finishOrder(boolean buyNow) {
        if (!buyNow) CartRepository.clear(this); // beli langsung tidak menyentuh keranjang
        showToast(R.string.payment_done_toast);

        // Kembali ke MainActivity yang sudah ada dan tutup semua layar di atasnya.
        startActivity(new Intent(this, MainActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP));
        finish();
    }
}