package com.cxincx.jz.widget;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.materialswitch.MaterialSwitch;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2448b;

    public /* synthetic */ d(ViewGroup viewGroup, int i10) {
        this.f2447a = i10;
        this.f2448b = viewGroup;
    }
    public final void onClick(View view) {
        ViewGroup viewGroup = this.f2448b;
        switch (this.f2447a) {
            case 0:
                int i10 = CommonErrorTipView.f2417b;
                CommonErrorTipView commonErrorTipView = (CommonErrorTipView) viewGroup;
                commonErrorTipView.getClass();
                com.cxincx.jz.core.state.d.A(Boolean.TRUE, null);
                commonErrorTipView.setVisibility(8);
                break;
            default:
                MaterialSwitch materialSwitch = ((CommonSettingSwitch) viewGroup).c;
                materialSwitch.setChecked(!materialSwitch.isChecked());
                break;
        }
    }
}
