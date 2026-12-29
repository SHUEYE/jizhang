package com.ledger.jz.setting.cycle;

import android.content.DialogInterface;
import com.ledger.jz.entity.CycleEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f2189a;

    public q(r rVar) {
        this.f2189a = rVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        r rVar = this.f2189a;
        CycleEntity cycleEntity = rVar.f2191b;
        cycleEntity.handleFeeType = i10;
        cycleEntity.customList = null;
        InstallmentCreateActivity installmentCreateActivity = rVar.c;
        installmentCreateActivity.updateHandleFeeType();
        installmentCreateActivity.updateTip();
    }
}
