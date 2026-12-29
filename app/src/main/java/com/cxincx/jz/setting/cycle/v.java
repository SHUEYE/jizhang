package com.cxincx.jz.setting.cycle;

import android.app.Dialog;
import com.cxincx.jz.entity.CycleEntity;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements com.cxincx.jz.widget.dialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f2196a;

    public v(r rVar) {
        this.f2196a = rVar;
    }
    public final void f(Dialog dialog, String str) {
        int iD = com.cxincx.jz.core.util.d.D(str);
        if (iD <= 0) {
            Toaster.show(com.cxincx.jz.R.string.cycle_installment_count_tip);
            return;
        }
        r rVar = this.f2196a;
        CycleEntity cycleEntity = rVar.f2191b;
        cycleEntity.executeCount = iD;
        cycleEntity.customList = null;
        InstallmentCreateActivity installmentCreateActivity = rVar.c;
        installmentCreateActivity.updateCount();
        installmentCreateActivity.updateTip();
        dialog.dismiss();
    }
}
