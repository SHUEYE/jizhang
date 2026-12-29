package com.ledger.jz.setting.cycle;

import android.app.Dialog;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements com.ledger.jz.widget.dialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f2225b;

    public y(z zVar, int i10) {
        this.f2225b = zVar;
        this.f2224a = i10;
    }
    public final void f(Dialog dialog, String str) {
        z zVar = this.f2225b;
        zVar.f2227b.mAdapter.notifyItemChanged(this.f2224a);
        zVar.f2227b.mHeaderBinding.tvTitle.setText(zVar.f2226a.getTitle());
    }
}
