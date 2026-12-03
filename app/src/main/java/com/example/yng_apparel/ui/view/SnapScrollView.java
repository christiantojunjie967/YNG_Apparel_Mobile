package com.example.yng_apparel.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;

/**
 * ScrollView dengan "snap" antara halaman 1 (hero) dan halaman 2:
 * geser sedikit saja dari hero -> langsung meluncur ke halaman 2 (dan sebaliknya).
 * Di bawah halaman 2 scroll tetap bebas.
 */
public class SnapScrollView extends ScrollView {
    private static final long IDLE_DELAY_MS = 90;

    private int snapOffset = 0;
    private int touchStartY = 0;
    private boolean touching = false;
    private final Runnable settleRunnable = this::settle;

    public SnapScrollView(Context context) {
        super(context);
    }

    public SnapScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public SnapScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /** Posisi scroll (px) tempat halaman 2 berada. */
    public void setSnapOffset(int px) {
        snapOffset = px;
    }

    public void scrollToSecondPage() {
        smoothScrollTo(0, snapOffset);
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        switch (ev.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                touching = true;
                touchStartY = getScrollY();
                removeCallbacks(settleRunnable);
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                touching = false;
                postDelayed(settleRunnable, IDLE_DELAY_MS);
                break;
            default:
                break;
        }
        return super.onTouchEvent(ev);
    }

    @Override
    protected void onScrollChanged(int l, int t, int oldl, int oldt) {
        super.onScrollChanged(l, t, oldl, oldt);
        removeCallbacks(settleRunnable);
        if (!touching) postDelayed(settleRunnable, IDLE_DELAY_MS);
    }

    // Dipanggil saat scroll sudah diam: kalau berhenti di antara dua halaman, pilih salah satu.
    private void settle() {
        int y = getScrollY();
        if (touching || snapOffset <= 0 || y <= 0 || y >= snapOffset) return;

        int target;
        if (y > touchStartY) target = snapOffset;
        else if (y < touchStartY) target = 0;
        else target = y > snapOffset / 2 ? snapOffset : 0;

        smoothScrollTo(0, target);
    }
}
