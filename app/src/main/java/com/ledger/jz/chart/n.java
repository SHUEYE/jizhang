package com.ledger.jz.chart;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements CompoundButton.OnCheckedChangeListener {
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        com.ledger.jz.account.vm.e.b("hide_tag_none", !z4).e(new k3.g());
    }
}
