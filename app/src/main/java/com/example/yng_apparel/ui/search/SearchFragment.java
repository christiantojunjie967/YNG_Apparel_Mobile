package com.example.yng_apparel.ui.search;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.ProductRepository;
import com.example.yng_apparel.databinding.FragmentSearchBinding;
import com.example.yng_apparel.model.Product;
import com.example.yng_apparel.ui.common.GridSpacingDecoration;
import com.example.yng_apparel.ui.common.TabFragment;
import com.example.yng_apparel.util.ProductSearch;
import com.example.yng_apparel.util.WindowInsetsUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.example.yng_apparel.ui.detail.ProductDetailActivity;

public class SearchFragment extends TabFragment {
    private static final int SPAN_COUNT = 2;

    private FragmentSearchBinding binding;
    private ProductAdapter adapter;
    private List<Product> randomProducts;
    @Nullable private String submittedQuery; // null = belum mencari

    @Override
    protected boolean hasDarkStatusBarIcons() {
        return true; // latar putih -> ikon status bar gelap
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (randomProducts == null) randomProducts = shuffledProducts();

        setupList();
        setupSearchBar();
        WindowInsetsUtil.doOnStatusBarInset(view, this::applyTopInset);
        render();
    }

    private void setupList() {
        int gap = getResources().getDimensionPixelSize(R.dimen.grid_gap);
        int edge = getResources().getDimensionPixelSize(R.dimen.screen_padding);

        adapter = new ProductAdapter(product ->
                ProductDetailActivity.open(requireContext(), product.getId()));
        binding.productList.setLayoutManager(new GridLayoutManager(requireContext(), SPAN_COUNT));
        binding.productList.addItemDecoration(new GridSpacingDecoration(SPAN_COUNT, gap, edge));
        binding.productList.setAdapter(adapter);
    }

    private void setupSearchBar() {
        binding.searchInput.setOnEditorActionListener((textView, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                submit();
                return true;
            }
            return false;
        });
        binding.searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (binding == null) return;
                binding.clearButton.setVisibility(s.length() > 0 ? View.VISIBLE : View.GONE);
            }
        });
        binding.searchButton.setOnClickListener(v -> submit());
        binding.clearButton.setOnClickListener(v -> binding.searchInput.setText(""));
        binding.backButton.setOnClickListener(v -> reset());
    }

    private void submit() {
        String trimmed = binding.searchInput.getText().toString().trim();
        hideKeyboard();
        if (trimmed.isEmpty()) {
            reset();
            return;
        }
        submittedQuery = trimmed;
        render();
    }

    // Kembali ke tampilan awal: kotak kosong, produk diacak ulang.
    private void reset() {
        binding.searchInput.setText("");
        submittedQuery = null;
        randomProducts = shuffledProducts();
        render();
    }

    private void render() {
        boolean hasSearched = submittedQuery != null;
        List<Product> products = hasSearched
                ? ProductSearch.search(requireContext(), submittedQuery)
                : randomProducts;

        adapter.submitList(new ArrayList<>(products));

        binding.listTitle.setText(hasSearched
                ? getString(R.string.search_results_title, products.size())
                : getString(R.string.search_random_title));
        binding.backButton.setVisibility(hasSearched ? View.VISIBLE : View.GONE);

        boolean showEmpty = hasSearched && products.isEmpty();
        binding.emptyMessage.setVisibility(showEmpty ? View.VISIBLE : View.GONE);
        if (showEmpty) binding.emptyMessage.setText(getString(R.string.search_empty, submittedQuery));
    }

    private void applyTopInset(int statusBarHeight) {
        if (binding == null) return;
        binding.searchRow.setPadding(
                binding.searchRow.getPaddingLeft(),
                statusBarHeight + getResources().getDimensionPixelSize(R.dimen.search_row_top_gap),
                binding.searchRow.getPaddingRight(),
                binding.searchRow.getPaddingBottom());
    }

    private List<Product> shuffledProducts() {
        List<Product> copy = new ArrayList<>(
                ProductRepository.getAll(requireContext())
        );

        Collections.shuffle(copy);
        return copy;
    }

    private void hideKeyboard() {
        InputMethodManager imm = requireContext().getSystemService(InputMethodManager.class);
        if (imm != null) imm.hideSoftInputFromWindow(binding.searchInput.getWindowToken(), 0);
        binding.searchInput.clearFocus();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden && binding != null) hideKeyboard();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
