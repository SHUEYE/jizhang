package com.cxincx.jz.setting.auto;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements com.yanzhenjie.recyclerview.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SmsActivity f2041a;

    public i0(SmsActivity smsActivity) {
        this.f2041a = smsActivity;
    }
    public final void b(int i10, View view) {
        com.cxincx.jz.widget.dialog.d.g(this.f2041a, com.cxincx.jz.R.string.action_delete, com.cxincx.jz.R.string.sms_delete, com.cxincx.jz.R.string.action_confirm, new h0(this, i10));
    }
}
