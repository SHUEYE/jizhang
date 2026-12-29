package com.ledger.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class NonClickableRecyclerView extends RecyclerView {
    public NonClickableRecyclerView(Context context) {
        super(context);
        init();
    }

    public NonClickableRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public NonClickableRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init();
    }

    public void init() {
        setClickable(false);
        setFocusable(false);
        setEnabled(false);
    }
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
