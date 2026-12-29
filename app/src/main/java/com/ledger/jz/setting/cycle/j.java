package com.ledger.jz.setting.cycle;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements View.OnLongClickListener {
    public CycleActivity _outer() { return this.f2178a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CycleActivity.ViewHolder f2178a;

    public j(CycleActivity.ViewHolder viewHolder) {
        this.f2178a = viewHolder;
    }
    public final boolean onLongClick(View view) {
        CycleActivity.ViewHolder viewHolder = this.f2178a;
        this.f2178a._outer().mBinding.rvList.startDrag(viewHolder);
        return true;
    }
}
