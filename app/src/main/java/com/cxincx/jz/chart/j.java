package com.cxincx.jz.chart;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1281b;

    public /* synthetic */ j(int i10, Object obj) {
        this.f1280a = i10;
        this.f1281b = obj;
    }
    public final void onClick(View view) {
        Object obj = this.f1281b;
        switch (this.f1280a) {
            case 0:
                ((ChartListActivity) obj).lambda$initView$0(view);
                break;
            default:
                break;
        }
    }
}
