
package com.example.yng_apparel.ui.account;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.ImageViewCompat;

import com.example.yng_apparel.data.AssetResources;
import com.example.yng_apparel.databinding.FragmentAccountBinding;
import com.example.yng_apparel.ui.common.TabFragment;
import com.example.yng_apparel.util.WindowInsetsUtil;

public class AccountFragment extends TabFragment {

    private FragmentAccountBinding binding;

    @Override
    protected boolean hasDarkStatusBarIcons() {
        return true; // White status bar background, dark icons
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        binding = FragmentAccountBinding.inflate(
                inflater, container, false
        );

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        setupAvatar();
        setupTopBar();
        setupAccountMenu();

        // Apply status bar inset ONLY to the top bar.
        WindowInsetsUtil.doOnStatusBarInset(
                view,
                this::applyTopInset
        );
    }

    private void setupAvatar() {

        if (AssetResources.AVATAR_IMAGE != 0) {

            binding.avatarImage.setImageResource(
                    AssetResources.AVATAR_IMAGE
            );

            ImageViewCompat.setImageTintList(
                    binding.avatarImage, null
            );

            binding.avatarImage.setPadding(0, 0, 0, 0);

            binding.avatarImage.setScaleType(
                    ImageView.ScaleType.CENTER_CROP
            );
        }
    }

    private void setupTopBar() {

        // Hamburger menu
        binding.topBar.btnTopSidebar.setOnClickListener(v ->
                Toast.makeText(
                        requireContext(),
                        "Sidebar clicked",
                        Toast.LENGTH_SHORT
                ).show()
        );

        // Wishlist
        binding.topBar.btnTopWishlist.setOnClickListener(v ->
                Toast.makeText(
                        requireContext(),
                        "Wishlist clicked",
                        Toast.LENGTH_SHORT
                ).show()
        );

        // Shopping cart
        binding.topBar.btnTopCart.setOnClickListener(v ->
                Toast.makeText(
                        requireContext(),
                        "Cart clicked",
                        Toast.LENGTH_SHORT
                ).show()
        );
    }

    private void setupAccountMenu() {

        binding.menuPersonalInfo.setOnClickListener(v ->
                showMessage("Personal Information")
        );

        binding.menuAddresses.setOnClickListener(v ->
                showMessage("My Addresses")
        );

        binding.menuWishlist.setOnClickListener(v ->
                showMessage("My Wishlist")
        );

        binding.menuPayment.setOnClickListener(v ->
                showMessage("Payment Methods")
        );

        binding.menuHelp.setOnClickListener(v ->
                showMessage("Help Center")
        );

        binding.btnLogout.setOnClickListener(v ->
                showMessage("Logout clicked")
        );
    }

    private void showMessage(String message) {

        Toast.makeText(
                requireContext(),
                message,
                Toast.LENGTH_SHORT
        ).show();
    }

    private void applyTopInset(int statusBarHeight) {

        if (binding == null) return;

        View topBar = binding.topBar.getRoot();

        topBar.setPadding(
                topBar.getPaddingLeft(),
                statusBarHeight,
                topBar.getPaddingRight(),
                topBar.getPaddingBottom()
        );
    }

    @Override
    public void onDestroyView() {

        super.onDestroyView();

        binding = null;
    }
}
