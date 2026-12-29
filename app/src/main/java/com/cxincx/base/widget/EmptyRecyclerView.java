package com.cxincx.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class EmptyRecyclerView extends RecyclerView {
    public int emptyCount;
    public View emptyView;
    public d mListener;
    public final RecyclerView.AdapterDataObserver observer;

    public EmptyRecyclerView(Context context) {
        super(context);
        this.emptyCount = 0;
        this.observer = new RecyclerView.AdapterDataObserver() { // from class: com.cxincx.base.widget.EmptyRecyclerView.1
            public void onChanged() {
                EmptyRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeInserted(int i10, int i11) {
                EmptyRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeRemoved(int i10, int i11) {
                EmptyRecyclerView.this.checkIfEmpty();
            }
        };
    }

    public EmptyRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.emptyCount = 0;
        this.observer = new RecyclerView.AdapterDataObserver() { // from class: com.cxincx.base.widget.EmptyRecyclerView.1
            public void onChanged() {
                EmptyRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeInserted(int i10, int i11) {
                EmptyRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeRemoved(int i10, int i11) {
                EmptyRecyclerView.this.checkIfEmpty();
            }
        };
    }

    public EmptyRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.emptyCount = 0;
        this.observer = new RecyclerView.AdapterDataObserver() { // from class: com.cxincx.base.widget.EmptyRecyclerView.1
            public void onChanged() {
                EmptyRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeInserted(int i11, int i12) {
                EmptyRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeRemoved(int i11, int i12) {
                EmptyRecyclerView.this.checkIfEmpty();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIfEmpty() {
        if (this.emptyView == null || getAdapter() == null) {
            return;
        }
        boolean z4 = getAdapter().getItemCount() == this.emptyCount;
        this.emptyView.setVisibility(z4 ? 0 : 8);
        setVisibility(z4 ? 8 : 0);
        d dVar = this.mListener;
        if (dVar != null) {
            dVar.a(z4);
        }
    }
    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.observer);
        }
        super.setAdapter(adapter);
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.observer);
        }
        checkIfEmpty();
    }

    public void setEmptyListener(d dVar) {
        this.mListener = dVar;
    }

    public void setEmptyView(View view) {
        this.emptyView = view;
        checkIfEmpty();
    }

    public void setEmptyView(View view, int i10) {
        this.emptyView = view;
        this.emptyCount = i10;
        checkIfEmpty();
    }
}
