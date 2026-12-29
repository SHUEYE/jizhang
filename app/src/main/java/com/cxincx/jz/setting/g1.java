package com.cxincx.jz.setting;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String[] f2281b;
    public final /* synthetic */ SettingThemeActivity c;

    public /* synthetic */ g1(SettingThemeActivity settingThemeActivity, String[] strArr, int i10) {
        this.f2280a = i10;
        this.c = settingThemeActivity;
        this.f2281b = strArr;
    }
    public final void onClick(View view) {
        switch (this.f2280a) {
            case 0:
                com.cxincx.jz.widget.dialog.d.m(this.c.getActivity(), com.cxincx.jz.R.string.setting_feature_bar_style, this.f2281b, false, new com.cxincx.jz.book.f(23, this));
                break;
            default:
                com.cxincx.jz.widget.dialog.d.k(this.c.getActivity(), com.cxincx.jz.R.array.setting_theme_dark, new com.cxincx.jz.book.f(26, this));
                break;
        }
    }
}
