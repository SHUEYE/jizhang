package com.cxincx.jz.setting.cycle;

import android.content.DialogInterface;
import com.cxincx.jz.entity.CycleEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CycleEntity.CustomData f2159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InstallmentDetailActivity f2160b;

    public a0(InstallmentDetailActivity installmentDetailActivity, CycleEntity.CustomData customData) {
        this.f2160b = installmentDetailActivity;
        this.f2159a = customData;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f2160b.save(this.f2159a);
    }
}
