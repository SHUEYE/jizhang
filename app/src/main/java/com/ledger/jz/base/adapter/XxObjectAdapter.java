package com.ledger.jz.base.adapter;

import android.content.Context;
import androidx.annotation.NonNull;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.base.adapter.XxViewHolder;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import com.ledger.jz.core.util.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class XxObjectAdapter<Type, VH extends XxViewHolder> extends BaseObjectRecyclerViewAdapter<Type, VH> {
    public XxObjectAdapter(Context context, List<Type> list, int i10) {
        super(context, list, i10);
    }

    public static void updateItemCard(MaterialCardView materialCardView, int i10, int i11) {
        if (materialCardView == null) {
            return;
        }
        float dimension = materialCardView.getResources().getDimension(com.ledger.jz.R.dimen.card_radius);
        float dimension2 = materialCardView.getResources().getDimension(com.ledger.jz.R.dimen.card_radius_small);
        if (i10 == 1) {
            materialCardView.setRadius(dimension);
            return;
        }
        if (i11 == 0) {
            j.c(materialCardView, dimension, dimension, dimension2, dimension2);
        } else if (i11 == i10 - 1) {
            j.c(materialCardView, dimension2, dimension2, dimension, dimension);
        } else {
            materialCardView.setRadius(dimension2);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
    public void doBindViewHolder(@NonNull VH viewholder, int i10, int i11) {
        updateItemCard(viewholder.bgCard, getItemCount(), i10);
    }
}
