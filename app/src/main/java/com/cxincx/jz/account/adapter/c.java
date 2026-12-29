package com.cxincx.jz.account.adapter;

import android.view.MotionEvent;
import android.view.View;
import com.cxincx.jz.account.m0;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountListAdapter.ItemViewHolder f1134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountListAdapter f1135b;

    public c(AccountListAdapter accountListAdapter, AccountListAdapter.ItemViewHolder itemViewHolder) {
        this.f1135b = accountListAdapter;
        this.f1134a = itemViewHolder;
    }
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        AccountListAdapter accountListAdapter = this.f1135b;
        if (accountListAdapter.mSortTouchListener == null) {
            return false;
        }
        ((m0) accountListAdapter.mSortTouchListener).f1170a.mBinding.rvList.startDrag(this.f1134a);
        return false;
    }
}
