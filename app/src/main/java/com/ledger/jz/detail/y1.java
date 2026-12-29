package com.ledger.jz.detail;

import androidx.recyclerview.widget.RecyclerView;
import com.ledger.jz.entity.TemplateEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class y1 implements com.yanzhenjie.recyclerview.touch.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailTemplateFragment f1683a;

    public y1(DetailTemplateFragment detailTemplateFragment) {
        this.f1683a = detailTemplateFragment;
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        if (i10 == 0) {
            com.ledger.jz.core.db.h.n(TemplateEntity.class).k(this.f1683a.mAdapter.getData());
        }
    }
}
