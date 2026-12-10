package com.example.yng_apparel.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.AssetResources;
import com.example.yng_apparel.data.CategoryRepository;
import com.example.yng_apparel.databinding.FragmentHomeBinding;
import com.example.yng_apparel.ui.common.TabFragment;
import com.example.yng_apparel.ui.view.PingPongScroller;
import com.example.yng_apparel.util.WindowInsetsUtil;

public class HomeFragment extends TabFragment {
    private FragmentHomeBinding binding;
    private PingPongScroller categoryScroller;
    private int lastPageHeight = -1;

    @Override
    protected boolean hasDarkStatusBarIcons() {
        return false; // top bar hitam -> ikon status bar terang
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupImages();
        setupCategoryRow();
        setupCollectionButton();
        setupSnapScroll();
        setupTopBarAndSidebar();
        WindowInsetsUtil.doOnStatusBarInset(view, this::applyTopInset);
    }

    private void setupImages() {
        if (AssetResources.HERO_IMAGE != 0) {
            binding.heroImage.setImageResource(AssetResources.HERO_IMAGE);
            binding.heroImage.setVisibility(View.VISIBLE);
        }
        if (AssetResources.COLLECTION_IMAGE != 0) {
            binding.collectionBanner.collectionImage.setImageResource(AssetResources.COLLECTION_IMAGE);
            binding.collectionBanner.collectionImage.setVisibility(View.VISIBLE);
        }
    }

    private void setupCategoryRow() {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int tileWidth = (int) getResources().getFraction(R.fraction.tile_width_ratio, screenWidth, screenWidth);

        binding.categoryRow.setLayoutManager(
                new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.categoryRow.setAdapter(new CategoryAdapter(CategoryRepository.getAll(), tileWidth));

        categoryScroller = new PingPongScroller(binding.categoryRow,
                getResources().getDimensionPixelSize(R.dimen.shop_scroll_step));
    }

    private void setupCollectionButton() {
        binding.collectionBanner.collectionButton.setOnClickListener(v -> openTab(R.id.nav_search));
    }

    private void setupSnapScroll() {
        // Tinggi satu "layar" = tinggi area scroll (di atas navbar). Hero dibuat setinggi itu.
        binding.scrollView.addOnLayoutChangeListener((v, left, top, right, bottom,
                                                      oldLeft, oldTop, oldRight, oldBottom) -> {
            int pageHeight = bottom - top;
            if (pageHeight <= 0 || pageHeight == lastPageHeight) return;
            lastPageHeight = pageHeight;
            applyPageHeight(pageHeight);
        });
        binding.scrollHint.setOnClickListener(v -> binding.scrollView.scrollToSecondPage());
    }

    private void applyPageHeight(int pageHeight) {
        ViewGroup.LayoutParams heroParams = binding.hero.getLayoutParams();
        heroParams.height = pageHeight;
        binding.hero.setLayoutParams(heroParams);

        // Saat snap, top bar sudah tergulung keluar tetapi section baru mulai setelah top bar.
        // Karena itu tinggi section = tinggi halaman - tinggi top bar, supaya banner pas sampai bawah.
        int topBarHeight = binding.topBar.getRoot().getHeight();
        ViewGroup.LayoutParams sectionParams = binding.section.getLayoutParams();
        sectionParams.height = Math.max(pageHeight - topBarHeight, 0);
        binding.section.setLayoutParams(sectionParams);

        binding.scrollView.setSnapOffset(pageHeight);
    }

    private void applyTopInset(int statusBarHeight) {
        if (binding == null) return;
        padTopBar(binding.topBar, statusBarHeight);
        // Tinggi top bar berubah setelah padding, jadi hitung ulang tinggi section.
        binding.topBar.getRoot().post(() -> {
            if (binding != null && lastPageHeight > 0) applyPageHeight(lastPageHeight);
        });
    }

    private void setupTopBarAndSidebar() {
        View sidebar = binding.sidebar.getRoot();
        sidebar.setVisibility(View.GONE);
        bindTopBar(binding.topBar, () -> sidebar.setVisibility(View.VISIBLE));

        View[] sidebarItems = {
                binding.sidebar.categoryAll,
                binding.sidebar.categoryTshirt,
                binding.sidebar.categoryHoodie,
                binding.sidebar.categoryPants
        };
        for (View item : sidebarItems) {
            item.setOnClickListener(v -> sidebar.setVisibility(View.GONE));
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (!isHidden() && categoryScroller != null) categoryScroller.start();
    }

    @Override
    public void onPause() {
        super.onPause();
        if (categoryScroller != null) categoryScroller.stop();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (categoryScroller == null) return;
        if (hidden) categoryScroller.stop();
        else categoryScroller.start();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (categoryScroller != null) categoryScroller.stop();
        categoryScroller = null;
        binding = null;
        lastPageHeight = -1;
    }
}