package com.example.yng_apparel.ui.view;

import android.os.Handler;
import android.os.Looper;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public final class PingPongScroller implements Runnable {
    private static final long FRAME_MS = 16;
    private static final long END_PAUSE_MS = 900;

    private final RecyclerView list;
    private final int stepPx;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private int direction = 1; // 1 = ke kanan, -1 = ke kiri
    private boolean running;
    private boolean userScrolling;

    public PingPongScroller(RecyclerView list, int stepPx) {
        this.list = list;
        this.stepPx = Math.max(stepPx, 1);
        list.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                userScrolling = newState != RecyclerView.SCROLL_STATE_IDLE;
            }
        });
    }

    public void start() {
        if (running) return;
        running = true;
        handler.postDelayed(this, FRAME_MS);
    }

    public void stop() {
        running = false;
        handler.removeCallbacks(this);
    }

    @Override
    public void run() {
        if (!running) return;
        long delay = FRAME_MS;
        boolean scrollable = list.canScrollHorizontally(1) || list.canScrollHorizontally(-1);
        if (scrollable && !userScrolling) {
            list.scrollBy(direction * stepPx, 0);
            if (!list.canScrollHorizontally(direction)) {
                direction = -direction;
                delay = END_PAUSE_MS; // jeda sebentar di ujung
            }
        }
        handler.postDelayed(this, delay);
    }
}