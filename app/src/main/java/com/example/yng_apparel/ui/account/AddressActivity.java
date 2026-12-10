package com.example.yng_apparel.ui.account;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.ProfileRepository;
import com.example.yng_apparel.databinding.ContentAddressBinding;
import com.example.yng_apparel.ui.common.ScreenActivity;

public class AddressActivity extends ScreenActivity {
    private ContentAddressBinding binding;

    @Override
    protected int titleRes() {
        return R.string.address_title;
    }

    @Override
    protected View onCreateContent(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent) {
        binding = ContentAddressBinding.inflate(inflater, parent, false);
        return binding.getRoot();
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding.provinceInput.setText(ProfileRepository.getProvince(this));
        binding.areaInput.setText(ProfileRepository.getArea(this));
        binding.detailInput.setText(ProfileRepository.getAddressDetail(this));

        binding.btnSave.setOnClickListener(v -> {
            ProfileRepository.saveAddress(this,
                    binding.provinceInput.getText().toString().trim(),
                    binding.areaInput.getText().toString().trim(),
                    binding.detailInput.getText().toString().trim());
            showToast(R.string.profile_saved);
            finish();
        });
    }
}