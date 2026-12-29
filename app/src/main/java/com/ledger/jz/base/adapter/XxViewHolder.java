package com.ledger.jz.base.adapter;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: classes3.dex */
public class XxViewHolder extends RecyclerView.ViewHolder {
    public final MaterialCardView bgCard;

    public XxViewHolder(@NonNull View view) {
        super(view);
        this.bgCard = (MaterialCardView) view.findViewById(com.ledger.jz.R.id.root);
    }
}
