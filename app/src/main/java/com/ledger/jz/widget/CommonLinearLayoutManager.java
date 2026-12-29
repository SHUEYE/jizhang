package com.ledger.jz.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class CommonLinearLayoutManager extends LinearLayoutManager {
    public CommonLinearLayoutManager(Context context) {
        super(context);
    }

    public CommonLinearLayoutManager(Context context, int i10, boolean z4) {
        super(context, i10, z4);
    }

    public CommonLinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
        }
    }
}
