package com.example.yng_apparel.ui.search;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yng_apparel.data.CategoryRepository;
import com.example.yng_apparel.databinding.ItemProductBinding;
import com.example.yng_apparel.model.Product;
import com.example.yng_apparel.ui.common.ProductThumb;
import com.example.yng_apparel.util.PriceFormatter;

public class ProductAdapter extends ListAdapter<Product, ProductAdapter.ViewHolder> {

    public interface OnProductClick {
        void onClick(Product product);
    }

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

    private final OnProductClick listener;

    public ProductAdapter(OnProductClick listener) {
        super(DIFF);
        this.listener = listener;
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
        ItemProductBinding binding = holder.binding;

        ProductThumb.bind(product, binding.thumb, binding.thumbImage, binding.thumbPlaceholder);
        binding.name.setText(product.getName());
        binding.category.setText(
                CategoryRepository.getById(
                        binding.getRoot().getContext(),
                        product.getCategoryId()
                ).getLabel()
        );
        binding.price.setText(PriceFormatter.format(product.getPrice()));
        binding.getRoot().setOnClickListener(v -> listener.onClick(product));
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemProductBinding binding;

        ViewHolder(ItemProductBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}