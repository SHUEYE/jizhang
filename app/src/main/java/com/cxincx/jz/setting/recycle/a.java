package com.cxincx.jz.setting.recycle;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecycleForAccountActivity f2310b;

    public /* synthetic */ a(RecycleForAccountActivity recycleForAccountActivity, int i10) {
        this.f2309a = i10;
        this.f2310b = recycleForAccountActivity;
    }
    public final void onClick(View view) {
        switch (this.f2309a) {
            case 0:
                o1.a.w(this.f2310b, 6, new com.cxincx.jz.chart.g(28, this), null, true);
                break;
            default:
                this.f2310b.showDeleteDialog();
                break;
        }
    }
}
