package com.ledger.jz.setting.auto;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoConfigActivity f2027b;

    public /* synthetic */ e(AutoConfigActivity autoConfigActivity, int i10) {
        this.f2026a = i10;
        this.f2027b = autoConfigActivity;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2026a) {
            case 0:
                Intent intent = new Intent((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.CLOSE"));
                AutoConfigActivity autoConfigActivity = this.f2027b;
                autoConfigActivity.sendBroadcast(intent);
                kotlin.collections.c0.h(autoConfigActivity.getActivity());
                autoConfigActivity.finish();
                break;
            default:
                this.f2027b.finish();
                break;
        }
    }
}
