package com.ledger.jz.setting.recycle;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecycleForDetailActivity f2325b;

    public /* synthetic */ k(RecycleForDetailActivity recycleForDetailActivity, int i10) {
        this.f2324a = i10;
        this.f2325b = recycleForDetailActivity;
    }
    public final void onClick(View view) {
        switch (this.f2324a) {
            case 0:
                o1.a.w(this.f2325b, 6, new j(0, this), null, true);
                break;
            default:
                this.f2325b.showDeleteDialog();
                break;
        }
    }
}
