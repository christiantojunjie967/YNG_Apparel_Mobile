package com.example.yng_apparel.ui.home;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yng_apparel.databinding.ItemCategoryTileBinding;
import com.example.yng_apparel.model.Category;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {
    private final List<Category> categories;
    private final int tileWidthPx;

    public CategoryAdapter(List<Category> categories, int tileWidthPx) {
        this.categories = categories;
        this.tileWidthPx = tileWidthPx;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCategoryTileBinding binding = ItemCategoryTileBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        ViewGroup.LayoutParams params = binding.getRoot().getLayoutParams();
        params.width = tileWidthPx; // tinggi mengikuti rasio di item_category_tile.xml
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Category category = categories.get(position);
        ItemCategoryTileBinding binding = holder.binding;
        Context context = binding.getRoot().getContext();

        binding.tileContent.setBackgroundColor(ContextCompat.getColor(context, category.getTintRes()));
        binding.tileContent.setContentDescription(category.getLabel());
        binding.tileLabel.setText(category.getLabel());

        boolean hasImage = category.getImageRes() != 0;
        if (hasImage) binding.tileImage.setImageResource(category.getImageRes());
        binding.tileImage.setVisibility(hasImage ? View.VISIBLE : View.GONE);
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemCategoryTileBinding binding;

        ViewHolder(ItemCategoryTileBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
