package com.cxincx.jz.main.budget;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements View.OnLongClickListener {
    public BudgetFragment _outer() { return this.f1983a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BudgetFragment.ViewHolder f1983a;

    public j(BudgetFragment.ViewHolder viewHolder) {
        this.f1983a = viewHolder;
    }
    public final boolean onLongClick(View view) {
        BudgetFragment.ViewHolder viewHolder = this.f1983a;
        this.f1983a._outer().mBinding.rvList.startDrag(viewHolder);
        return true;
    }
}
