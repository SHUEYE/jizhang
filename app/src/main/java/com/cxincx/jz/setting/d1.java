package com.cxincx.jz.setting;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class d1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String[] f2233b;
    public final /* synthetic */ SettingNotifyActivity c;

    public /* synthetic */ d1(SettingNotifyActivity settingNotifyActivity, String[] strArr, int i10) {
        this.f2232a = i10;
        this.c = settingNotifyActivity;
        this.f2233b = strArr;
    }
    public final void onClick(View view) {
        switch (this.f2232a) {
            case 0:
                com.cxincx.jz.widget.dialog.d.m(this.c.getActivity(), com.cxincx.jz.R.string.setting_notify_create_time_title, this.f2233b, true, new com.cxincx.jz.book.f(20, this));
                break;
            case 1:
                com.cxincx.jz.widget.dialog.d.m(this.c.getActivity(), com.cxincx.jz.R.string.setting_notify_create_time_title, this.f2233b, true, new com.cxincx.jz.book.f(21, this));
                break;
            default:
                com.cxincx.jz.widget.dialog.d.m(this.c.getActivity(), com.cxincx.jz.R.string.setting_notify_create_time_title, this.f2233b, true, new com.cxincx.jz.book.f(22, this));
                break;
        }
    }
}
