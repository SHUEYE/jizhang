package com.cxincx.jz.chart;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements CompoundButton.OnCheckedChangeListener {
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        com.cxincx.jz.account.vm.e.b("hide_shop_none", !z4).e(new k3.g());
    }
}
