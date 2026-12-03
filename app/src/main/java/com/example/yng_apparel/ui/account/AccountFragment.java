package com.example.yng_apparel.ui.account;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.ImageViewCompat;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.AssetResources;
import com.example.yng_apparel.databinding.FragmentAccountBinding;
import com.example.yng_apparel.ui.common.TabFragment;
import com.example.yng_apparel.util.WindowInsetsUtil;

public class AccountFragment extends TabFragment {
    private FragmentAccountBinding binding;

    @Override
    protected boolean hasDarkStatusBarIcons() {
        return true; // latar putih -> ikon status bar gelap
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

        if (AssetResources.AVATAR_IMAGE != 0) {
            binding.avatarImage.setImageResource(AssetResources.AVATAR_IMAGE);
            ImageViewCompat.setImageTintList(binding.avatarImage, null); // foto asli tidak diberi warna
            binding.avatarImage.setPadding(0, 0, 0, 0);
            binding.avatarImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }

        WindowInsetsUtil.doOnStatusBarInset(view, statusBarHeight -> {
            if (binding == null) return;
            int top = statusBarHeight + getResources().getDimensionPixelSize(R.dimen.account_top_offset);
            binding.getRoot().setPadding(0, top, 0, 0);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
