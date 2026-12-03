package com.example.yng_apparel.ui.common;

import android.view.View;

import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;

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

    private void applyStatusBarStyle() {
        if (isHidden() || getActivity() == null) return;
        StatusBarUtil.setDarkIcons(getActivity(), hasDarkStatusBarIcons());
    }
}
