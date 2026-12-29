package com.cxincx.jz.setting.cycle;

import android.content.DialogInterface;
import com.cxincx.jz.entity.CycleEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f2192a;

    public s(r rVar) {
        this.f2192a = rVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        r rVar = this.f2192a;
        CycleEntity cycleEntity = rVar.f2191b;
        cycleEntity.recentType = i10;
        cycleEntity.customList = null;
        InstallmentCreateActivity installmentCreateActivity = rVar.c;
        installmentCreateActivity.updateRecent();
        installmentCreateActivity.updateTip();
    }
}
