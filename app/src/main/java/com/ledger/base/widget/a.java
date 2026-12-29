package com.ledger.base.widget;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetRecyclerView f1113a;

    public a(BottomSheetRecyclerView bottomSheetRecyclerView) {
        this.f1113a = bottomSheetRecyclerView;
    }
    @Override
    public final void onSlide(View view, float slideOffset) {
    }
    @Override
    public final void onStateChanged(View view, int i10) {
        BottomSheetRecyclerView bottomSheetRecyclerView = this.f1113a;
        if (i10 == 3) {
            bottomSheetRecyclerView.needIntercept = true;
        } else if (i10 == 4) {
            bottomSheetRecyclerView.needIntercept = false;
        }
    }
}
