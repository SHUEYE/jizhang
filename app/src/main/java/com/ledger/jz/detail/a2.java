package com.ledger.jz.detail;

import android.view.View;
import com.ledger.jz.entity.TemplateEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class a2 implements View.OnClickListener {
    public DetailTemplateFragment _outer() { return this.f1294a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailTemplateFragment.ViewHolder f1294a;

    public a2(DetailTemplateFragment.ViewHolder viewHolder) {
        this.f1294a = viewHolder;
    }
    public final void onClick(View view) {
        DetailTemplateFragment.ViewHolder viewHolder = this.f1294a;
        TemplateEntity item = this.f1294a._outer().mAdapter.getItem(viewHolder.getAdapterPosition());
        DetailTemplateCreateActivity.start(this.f1294a._outer().getActivity(), item.bookId, item.id);
    }
}
