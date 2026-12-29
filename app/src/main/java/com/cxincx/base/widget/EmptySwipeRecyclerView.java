package com.cxincx.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class EmptySwipeRecyclerView extends SwipeRecyclerView {
    public int emptyCount;
    public View emptyView;
    public e mHandler;
    public e mListener;
    public final RecyclerView.AdapterDataObserver observer;

    public EmptySwipeRecyclerView(Context context) {
        super(context);
        this.emptyCount = -1;
        this.observer = new RecyclerView.AdapterDataObserver() { // from class: com.cxincx.base.widget.EmptySwipeRecyclerView.1
            public void onChanged() {
                EmptySwipeRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeInserted(int i10, int i11) {
                EmptySwipeRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeRemoved(int i10, int i11) {
                EmptySwipeRecyclerView.this.checkIfEmpty();
            }
        };
    }

    public EmptySwipeRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.emptyCount = -1;
        this.observer = new RecyclerView.AdapterDataObserver() { // from class: com.cxincx.base.widget.EmptySwipeRecyclerView.1
            public void onChanged() {
                EmptySwipeRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeInserted(int i10, int i11) {
                EmptySwipeRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeRemoved(int i10, int i11) {
                EmptySwipeRecyclerView.this.checkIfEmpty();
            }
        };
    }

    public EmptySwipeRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.emptyCount = -1;
        this.observer = new RecyclerView.AdapterDataObserver() { // from class: com.cxincx.base.widget.EmptySwipeRecyclerView.1
            public void onChanged() {
                EmptySwipeRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeInserted(int i11, int i12) {
                EmptySwipeRecyclerView.this.checkIfEmpty();
            }
            public void onItemRangeRemoved(int i11, int i12) {
                EmptySwipeRecyclerView.this.checkIfEmpty();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public void checkIfEmpty() {
        if (this.emptyView == null || getAdapter() == null) {
            return;
        }
        boolean z4 = true;
        if (this.emptyCount == -1) {
            if (getAdapter().getItemCount() != getFooterCount() + getHeaderCount()) {
                z4 = false;
            }
        } else if (getAdapter().getItemCount() != this.emptyCount) {
            z4 = false;
        }
        e eVar = this.mHandler;
        if (eVar != null) {
            eVar.a(z4);
            return;
        }
        this.emptyView.setVisibility(z4 ? 0 : 8);
        setVisibility(z4 ? 8 : 0);
        e eVar2 = this.mListener;
        if (eVar2 != null) {
            eVar2.a(z4);
        }
    }
    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = getAdapter();
        if (adapter2 != null) {
            try {
                adapter2.unregisterAdapterDataObserver(this.observer);
            } catch (IllegalStateException unused) {
            }
        }
        super.setAdapter(adapter);
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.observer);
        }
        checkIfEmpty();
    }

    public void setEmptyListener(e eVar) {
        this.mListener = eVar;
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

    public void setEmptyView(View view, e eVar) {
        this.emptyView = view;
        this.mHandler = eVar;
        checkIfEmpty();
    }
}
