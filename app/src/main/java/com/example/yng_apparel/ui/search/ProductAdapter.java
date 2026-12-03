package com.example.yng_apparel.ui.search;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yng_apparel.data.CategoryRepository;
import com.example.yng_apparel.databinding.ItemProductBinding;
import com.example.yng_apparel.model.Category;
import com.example.yng_apparel.model.Product;
import com.example.yng_apparel.util.PriceFormatter;

public class ProductAdapter extends ListAdapter<Product, ProductAdapter.ViewHolder> {

    private static final DiffUtil.ItemCallback<Product> DIFF = new DiffUtil.ItemCallback<Product>() {
        @Override
        public boolean areItemsTheSame(@NonNull Product oldItem, @NonNull Product newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull Product oldItem, @NonNull Product newItem) {
            return oldItem.getId().equals(newItem.getId()); // data produk tidak berubah
        }
    };

    public ProductAdapter() {
        super(DIFF);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(ItemProductBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = getItem(position);
        Category category = CategoryRepository.getById(product.getCategoryId());
        ItemProductBinding binding = holder.binding;
        Context context = binding.getRoot().getContext();

        binding.thumb.setBackgroundColor(ContextCompat.getColor(context, category.getTintRes()));
        binding.name.setText(product.getName());
        binding.category.setText(category.getLabel());
        binding.price.setText(PriceFormatter.format(product.getPrice()));

        boolean hasImage = product.getImageRes() != 0;
        if (hasImage) binding.thumbImage.setImageResource(product.getImageRes());
        binding.thumbImage.setVisibility(hasImage ? View.VISIBLE : View.GONE);
        binding.thumbPlaceholder.setVisibility(hasImage ? View.GONE : View.VISIBLE);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemProductBinding binding;

        ViewHolder(ItemProductBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
