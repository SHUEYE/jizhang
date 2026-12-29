package com.ledger.jz.detail;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class b2 implements View.OnLongClickListener {
    public DetailTemplateFragment _outer() { return this.f1311a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailTemplateFragment.ViewHolder f1311a;

    public b2(DetailTemplateFragment.ViewHolder viewHolder) {
        this.f1311a = viewHolder;
    }
    public final boolean onLongClick(View view) {
        DetailTemplateFragment.ViewHolder viewHolder = this.f1311a;
        this.f1311a._outer().mBinding.rvList.startDrag(viewHolder);
        return true;
    }
}
