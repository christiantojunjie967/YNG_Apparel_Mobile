package com.example.yng_apparel.ui.common;

import android.content.Intent;
import android.view.View;

import androidx.annotation.IdRes;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;

import com.example.yng_apparel.databinding.LayoutTopBarBinding;
import com.example.yng_apparel.ui.cart.CartActivity;
import com.example.yng_apparel.ui.wishlist.WishlistActivity;
import com.example.yng_apparel.util.StatusBarUtil;

/**
 * Dasar untuk tiap tab. Karena tab disembunyikan (hide/show) dan tidak dibuat ulang,
 * warna ikon status bar dan inset harus diterapkan lagi tiap tab ditampilkan.
 */
public abstract class TabFragment extends Fragment {

    /** true kalau latar atas tab ini terang (ikon status bar jadi gelap). */
    protected abstract boolean hasDarkStatusBarIcons();

    @Override
    public void onResume() {
        super.onResume();
        applyStatusBarStyle();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) return;
        applyStatusBarStyle();
        View view = getView();
        if (view != null) ViewCompat.requestApplyInsets(view);
    }

    /** Menghubungkan tombol di top bar. Menu (hamburger) beda per tab, jadi dikirim dari luar. */
    protected void bindTopBar(LayoutTopBarBinding bar, Runnable onMenuClick) {
        bar.btnTopSidebar.setOnClickListener(v -> onMenuClick.run());
        bar.btnTopWishlist.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), WishlistActivity.class)));
        bar.btnTopCart.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), CartActivity.class)));
    }

    /** Menambah jarak atas setinggi status bar supaya top bar tidak tertimpa. */
    protected void padTopBar(LayoutTopBarBinding bar, int statusBarHeight) {
        View root = bar.getRoot();
        root.setPadding(root.getPaddingLeft(), statusBarHeight,
                root.getPaddingRight(), root.getPaddingBottom());
    }

    protected void openTab(@IdRes int menuItemId) {
        ((TabNavigator) requireActivity()).openTab(menuItemId);
    }

    private void applyStatusBarStyle() {
        if (isHidden() || getActivity() == null) return;
        StatusBarUtil.setDarkIcons(getActivity(), hasDarkStatusBarIcons());
    }
}