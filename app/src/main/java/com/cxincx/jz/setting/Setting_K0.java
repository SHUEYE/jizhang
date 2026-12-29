package com.cxincx.jz.setting;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class Setting_K0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String[] f2295b;
    public final /* synthetic */ HomeDataSettingActivity c;

    public Setting_K0(HomeDataSettingActivity homeDataSettingActivity, String[] strArr, int i10) {
        this.f2294a = i10;
        this.c = homeDataSettingActivity;
        this.f2295b = strArr;
    }
    public final void onClick(View view) {
        switch (this.f2294a) {
            case 0:
                com.cxincx.jz.widget.dialog.d.l(this.c.getActivity(), this.f2295b, new com.cxincx.jz.book.f(15, this));
                break;
            default:
                com.cxincx.jz.widget.dialog.d.q(view, this.f2295b, 5, new com.cxincx.jz.book.f(16, this));
                break;
        }
    }
}
