package com.ledger.jz.widget;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CommonTextTipView f2486b;

    public /* synthetic */ e(CommonTextTipView commonTextTipView, int i10) {
        this.f2485a = i10;
        this.f2486b = commonTextTipView;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.widget.CommonTextTipView.a(com.ledger.jz.widget.CommonTextTipView):void */
    public final void onClick(View view) {
        switch (this.f2485a) {
            case 0:
                this.f2486b.hide();
                break;
            default:
                this.f2486b.showTipDialog();
                break;
        }
    }
}
