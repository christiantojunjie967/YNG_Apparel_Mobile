package com.example.yng_apparel.ui.account;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.widget.ImageViewCompat;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.AssetResources;
import com.example.yng_apparel.data.ProfileRepository;
import com.example.yng_apparel.databinding.FragmentAccountBinding;
import com.example.yng_apparel.ui.common.TabFragment;
import com.example.yng_apparel.util.WindowInsetsUtil;

public class AccountFragment extends TabFragment {
    private FragmentAccountBinding binding;

    @Override
    protected boolean hasDarkStatusBarIcons() {
        return true; // latar status bar putih, ikon gelap
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentAccountBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupAvatar();
        bindTopBar(binding.topBar, () -> showMessage(R.string.account_sidebar_soon));
        setupAccountMenu();
        WindowInsetsUtil.doOnStatusBarInset(view, statusBarHeight -> {
            if (binding != null) padTopBar(binding.topBar, statusBarHeight);
        });
    }

    private void setupAvatar() {
        if (AssetResources.AVATAR_IMAGE == 0) return;
        binding.avatarImage.setImageResource(AssetResources.AVATAR_IMAGE);
        ImageViewCompat.setImageTintList(binding.avatarImage, null);
        binding.avatarImage.setPadding(0, 0, 0, 0);
        binding.avatarImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    private void setupAccountMenu() {
        binding.menuPersonalInfo.setOnClickListener(v -> openScreen(PersonalInfoActivity.class));
        binding.menuAddresses.setOnClickListener(v -> openScreen(AddressActivity.class));
        binding.menuPayment.setOnClickListener(v -> openScreen(PaymentMethodActivity.class));
        binding.menuHelp.setOnClickListener(v -> openScreen(HelpActivity.class));
        binding.btnLogout.setOnClickListener(v -> showMessage(R.string.account_logout_soon));
    }

    private void openScreen(Class<?> screen) {
        startActivity(new Intent(requireContext(), screen));
    }

    private void showMessage(@StringRes int messageRes) {
        Toast.makeText(requireContext(), messageRes, Toast.LENGTH_SHORT).show();
    }

    // Nama diambil dari halaman Personal Information. Kosong = pakai nama bawaan.
    private void refreshProfile() {
        if (binding == null) return;
        String name = ProfileRepository.getName(requireContext());
        binding.accountName.setText(name.isEmpty() ? getString(R.string.account_name) : name);
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshProfile();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden) refreshProfile();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}