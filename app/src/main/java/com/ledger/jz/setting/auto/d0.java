package com.ledger.jz.setting.auto;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements DialogInterface.OnShowListener {
    public final void onShow(DialogInterface dialogInterface) {
        j7.c.a("[auto] show dialog");
        AutoWidget.sShowing = true;
        d3.b.a("auto_widget_show");
    }
}
