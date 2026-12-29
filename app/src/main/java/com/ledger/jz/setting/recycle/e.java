package com.ledger.jz.setting.recycle;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecycleForBookActivity f2316b;

    public /* synthetic */ e(RecycleForBookActivity recycleForBookActivity, int i10) {
        this.f2315a = i10;
        this.f2316b = recycleForBookActivity;
    }
    public final void onClick(View view) {
        switch (this.f2315a) {
            case 0:
                o1.a.w(this.f2316b, 6, new com.ledger.jz.chart.g(29, this), null, true);
                break;
            default:
                this.f2316b.showDeleteDialog();
                break;
        }
    }
}
