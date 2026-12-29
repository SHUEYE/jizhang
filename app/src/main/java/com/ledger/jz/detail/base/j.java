package com.ledger.jz.detail.base;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f1329a;

    public j(l lVar) {
        this.f1329a = lVar;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        l lVar = this.f1329a;
        if (z4) {
            lVar.c.selectAll();
        } else {
            lVar.c.selectNone();
        }
        lVar.d.h(true);
    }
}
