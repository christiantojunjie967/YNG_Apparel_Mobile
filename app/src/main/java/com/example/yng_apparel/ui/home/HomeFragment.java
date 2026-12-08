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
import com.example.yng_apparel.util.WindowInsetsUtil;

public class HomeFragment extends TabFragment {
    private FragmentHomeBinding binding;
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
        setupSnapScroll();
        setupSidebar();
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
        ViewGroup.LayoutParams params = binding.hero.getLayoutParams();
        params.height = pageHeight;
        binding.hero.setLayoutParams(params);
        binding.section.setMinimumHeight(pageHeight);
        binding.scrollView.setSnapOffset(pageHeight);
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

    private void setupSidebar() {

        binding.sidebar.getRoot().setVisibility(View.GONE);

        binding.topBar.btnTopSidebar.setOnClickListener(v -> {

            binding.sidebar.getRoot().setVisibility(View.VISIBLE);

        });

        binding.sidebar.categoryAll.setOnClickListener(v -> {
            binding.sidebar.getRoot().setVisibility(View.GONE);
        });

        binding.sidebar.categoryTshirt.setOnClickListener(v -> {
            binding.sidebar.getRoot().setVisibility(View.GONE);
        });

        binding.sidebar.categoryHoodie.setOnClickListener(v -> {
            binding.sidebar.getRoot().setVisibility(View.GONE);
        });

        binding.sidebar.categoryPants.setOnClickListener(v -> {
            binding.sidebar.getRoot().setVisibility(View.GONE);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
        lastPageHeight = -1;
    }
}
