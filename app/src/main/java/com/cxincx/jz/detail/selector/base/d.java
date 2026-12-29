package com.cxincx.jz.detail.selector.base;

import android.content.DialogInterface;
import com.cxincx.jz.entity.AppConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f1483b;

    public /* synthetic */ d(Runnable runnable, int i10) {
        this.f1482a = i10;
        this.f1483b = runnable;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1482a) {
            case 0:
                com.cxincx.jz.core.state.d.A(Boolean.TRUE, "ignore_auto_dialog_tip");
                this.f1483b.run();
                break;
            case 1:
                this.f1483b.run();
                break;
            default:
                AppConfigEntity.d(Boolean.TRUE, "not_show_relink_dialog");
                this.f1483b.run();
                break;
        }
    }
}
