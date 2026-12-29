package com.ledger.jz.base.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.ledger.base.adapter.GroupRecyclerAdapter;
import com.ledger.jz.base.adapter.XxViewHolder;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import com.ledger.jz.core.util.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class XxGroupAdapter<G, GVH extends RecyclerView.ViewHolder, CVH extends XxViewHolder> extends GroupRecyclerAdapter<G, GVH, CVH> {
    public XxGroupAdapter(Context context, List<G> list) {
        super(context, list);
    }

    public static void updateGroupCard(MaterialCardView materialCardView, boolean z4) {
        float dimension = materialCardView.getResources().getDimension(com.ledger.jz.R.dimen.card_radius);
        if (z4) {
            j.c(materialCardView, dimension, dimension, 0.0f, 0.0f);
        } else {
            materialCardView.setRadius(dimension);
        }
    }

    public static void updateGroupCardWithLine(MaterialCardView materialCardView, boolean z4) {
        float dimension = materialCardView.getResources().getDimension(com.ledger.jz.R.dimen.card_radius);
        float dimension2 = materialCardView.getResources().getDimension(com.ledger.jz.R.dimen.card_radius_small);
        if (z4) {
            j.c(materialCardView, dimension, dimension, dimension2, dimension2);
        } else {
            materialCardView.setRadius(dimension);
        }
    }

    public static void updateItemCard(MaterialCardView materialCardView, int i10, int i11) {
        if (i11 != i10 - 1) {
            materialCardView.setRadius(0.0f);
        } else {
            float dimension = materialCardView.getResources().getDimension(com.ledger.jz.R.dimen.card_radius);
            j.c(materialCardView, 0.0f, 0.0f, dimension, dimension);
        }
    }

    public static void updateItemCardWithLine(MaterialCardView materialCardView, int i10, int i11) {
        float dimension = materialCardView.getResources().getDimension(com.ledger.jz.R.dimen.card_radius_small);
        if (i11 != i10 - 1) {
            materialCardView.setRadius(dimension);
        } else {
            float dimension2 = materialCardView.getResources().getDimension(com.ledger.jz.R.dimen.card_radius);
            j.c(materialCardView, dimension, dimension, dimension2, dimension2);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: onBindChildViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
    public void onBindChildViewHolder(CVH cvh, int i10, int i11) {
        updateItemCardWithLine(cvh.bgCard, getChildCount(getGroup(i10)), i11);
    }
    public void onBindGroupViewHolder(GVH gvh, int i10) {
        updateGroupCardWithLine((MaterialCardView) gvh.itemView, getChildCount(getGroup(i10)) > 0);
    }
}
