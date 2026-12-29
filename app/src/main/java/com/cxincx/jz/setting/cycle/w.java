package com.cxincx.jz.setting.cycle;

import com.cxincx.jz.entity.CycleEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements l5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f2221a;

    public w(r rVar) {
        this.f2221a = rVar;
    }
    public final void a(boolean z4, boolean z7) {
        r rVar = this.f2221a;
        CycleEntity cycleEntity = rVar.f2191b;
        InstallmentCreateActivity installmentCreateActivity = rVar.c;
        cycleEntity.handleFee = com.cxincx.jz.core.util.d.C(installmentCreateActivity.mBinding.tvHandlingFee.getText().toString());
        cycleEntity.customList = null;
        installmentCreateActivity.updateTip();
    }
}
