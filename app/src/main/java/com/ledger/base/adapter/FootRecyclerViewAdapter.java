package com.ledger.base.adapter;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.adapter.FootRecyclerViewAdapter.FootViewHolder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FootRecyclerViewAdapter<Type, VH extends FootRecyclerViewAdapter.FootViewHolder> extends BaseObjectRecyclerViewAdapter<Type, VH> {
    public static final int FOOT_VIEW = 1;
    public static final int NORMAL_VIEW = 0;

    public static class FootViewHolder extends RecyclerView.ViewHolder {
        public FootViewHolder(@NonNull View view, int i10) {
            super(view);
        }
    }

    public FootRecyclerViewAdapter(Context context, List<Type> list, int i10) {
        super(context, list, i10);
    }
    public int getItemCount() {
        return super.getItemCount() + 1;
    }
    public int getItemViewType(int i10) {
        return i10 == getItemCount() - 1 ? 1 : 0;
    }
}
