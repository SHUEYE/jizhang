package com.cxincx.jz.account;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String[] f1129b;
    public final /* synthetic */ AccountEditActivity c;

    public /* synthetic */ a0(AccountEditActivity accountEditActivity, String[] strArr, int i10) {
        this.f1128a = i10;
        this.c = accountEditActivity;
        this.f1129b = strArr;
    }
    public final void onClick(View view) {
        switch (this.f1128a) {
            case 0:
                com.cxincx.jz.widget.dialog.d.o(this.c.getActivity(), this.f1129b, false, new t(1, this));
                break;
            default:
                com.cxincx.jz.widget.dialog.d.o(this.c.getActivity(), this.f1129b, false, new t(2, this));
                break;
        }
    }
}
