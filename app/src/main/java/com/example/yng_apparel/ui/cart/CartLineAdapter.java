package com.example.yng_apparel.ui.cart;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yng_apparel.R;
import com.example.yng_apparel.databinding.ItemCartLineBinding;
import com.example.yng_apparel.model.CartLine;
import com.example.yng_apparel.model.Product;
import com.example.yng_apparel.ui.common.ProductThumb;
import com.example.yng_apparel.util.PriceFormatter;

import java.util.ArrayList;
import java.util.List;

public class CartLineAdapter extends RecyclerView.Adapter<CartLineAdapter.ViewHolder> {

    public interface Listener {
        void onQuantityChange(Product product, int newQuantity);
    }

    private final boolean editable;
    @Nullable private final Listener listener;
    private List<CartLine> lines = new ArrayList<>();

    public CartLineAdapter(boolean editable, @Nullable Listener listener) {
        this.editable = editable;
        this.listener = listener;
    }

    public void submit(List<CartLine> newLines) {
        lines = new ArrayList<>(newLines);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(ItemCartLineBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CartLine line = lines.get(position);
        Product product = line.getProduct();
        ItemCartLineBinding b = holder.binding;
        Context context = b.getRoot().getContext();

        ProductThumb.bind(product, b.thumb, b.thumbImage, b.thumbPlaceholder);
        b.name.setText(product.getName());
        b.price.setText(PriceFormatter.format(product.getPrice()));
        b.subtotal.setText(PriceFormatter.format(line.getSubtotal()));
        b.qty.setText(String.valueOf(line.getQuantity()));
        b.qtyLabel.setText(context.getString(R.string.cart_qty_label, line.getQuantity()));

        b.qtyControls.setVisibility(editable ? View.VISIBLE : View.GONE);
        b.btnRemove.setVisibility(editable ? View.VISIBLE : View.GONE);
        b.qtyLabel.setVisibility(editable ? View.GONE : View.VISIBLE);

        if (editable && listener != null) {
            b.btnMinus.setOnClickListener(v -> listener.onQuantityChange(product, line.getQuantity() - 1));
            b.btnPlus.setOnClickListener(v -> listener.onQuantityChange(product, line.getQuantity() + 1));
            b.btnRemove.setOnClickListener(v -> listener.onQuantityChange(product, 0));
        }
    }

    @Override
    public int getItemCount() {
        return lines.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemCartLineBinding binding;

        ViewHolder(ItemCartLineBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}