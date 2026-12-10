package com.example.yng_apparel.ui.common;

import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/** Jarak antar kartu di grid: tepi layar = edge, antar kolom = gap, antar baris = gap. */
public class GridSpacingDecoration extends RecyclerView.ItemDecoration {
    private final int spanCount;
    private final int gap;
    private final int edge;

    public GridSpacingDecoration(int spanCount, int gap, int edge) {
        this.spanCount = spanCount;
        this.gap = gap;
        this.edge = edge;
    }

    @Override
    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view,
                               @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
        int position = parent.getChildAdapterPosition(view);
        if (position == RecyclerView.NO_POSITION) return;

        int column = position % spanCount;
        outRect.left = column == 0 ? edge : gap / 2;
        outRect.right = column == spanCount - 1 ? edge : gap / 2;
        outRect.bottom = gap;
    }
}
