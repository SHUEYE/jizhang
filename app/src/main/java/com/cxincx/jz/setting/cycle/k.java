package com.cxincx.jz.setting.cycle;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CycleEditActivity f2180b;

    public /* synthetic */ k(CycleEditActivity cycleEditActivity, int i10) {
        this.f2179a = i10;
        this.f2180b = cycleEditActivity;
    }
    public final void onClick(View view) {
        switch (this.f2179a) {
            case 0:
                CycleEditActivity cycleEditActivity = this.f2180b;
                cycleEditActivity.showDeleteDialog(cycleEditActivity.mBinding.ckbDeleteAll.isChecked());
                break;
            default:
                this.f2180b.save();
                break;
        }
    }
}
