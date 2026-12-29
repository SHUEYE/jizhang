package com.cxincx.jz.setting;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String[] f2231b;
    public final /* synthetic */ DetailCreateSettingActivity c;

    public /* synthetic */ d0(DetailCreateSettingActivity detailCreateSettingActivity, String[] strArr, int i10) {
        this.f2230a = i10;
        this.c = detailCreateSettingActivity;
        this.f2231b = strArr;
    }
    public final void onClick(View view) {
        switch (this.f2230a) {
            case 0:
                com.cxincx.jz.widget.dialog.d.q(view, this.f2231b, 5, new com.cxincx.jz.book.f(11, this));
                break;
            case 1:
                com.cxincx.jz.widget.dialog.d.l(this.c.getActivity(), this.f2231b, new com.cxincx.jz.book.f(12, this));
                break;
            default:
                com.cxincx.jz.widget.dialog.d.l(this.c.getActivity(), this.f2231b, new com.cxincx.jz.book.f(14, this));
                break;
        }
    }
}
