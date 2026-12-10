package com.example.yng_apparel.ui.account;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;

import com.example.yng_apparel.R;
import com.example.yng_apparel.databinding.ContentPaymentMethodBinding;
import com.example.yng_apparel.ui.common.ScreenActivity;

/** Hanya menampilkan QRIS sebagai satu-satunya metode. Tidak ada aksi. */
public class PaymentMethodActivity extends ScreenActivity {

    @Override
    protected int titleRes() {
        return R.string.paymentmethod_title;
    }

    @Override
    protected View onCreateContent(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent) {
        return ContentPaymentMethodBinding.inflate(inflater, parent, false).getRoot();
    }
}