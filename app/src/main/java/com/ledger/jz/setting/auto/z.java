package com.ledger.jz.setting.auto;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoWidget f2097b;

    public /* synthetic */ z(AutoWidget autoWidget, int i10) {
        this.f2096a = i10;
        this.f2097b = autoWidget;
    }
    public final void onClick(View view) {
        switch (this.f2096a) {
            case 0:
                AutoWidget autoWidget = this.f2097b;
                if (autoWidget.mBottomSheetBehavior.getState() == 4) {
                    autoWidget.mBottomSheetBehavior.setState(3);
                    autoWidget.toggleExpand(true);
                    autoWidget.toggleBgView(true);
                } else if (autoWidget.mBottomSheetBehavior.getState() == 3) {
                    autoWidget.mBottomSheetBehavior.setState(4);
                    autoWidget.toggleExpand(false);
                    autoWidget.toggleBgView(false);
                }
                break;
            default:
                this.f2097b.showBookList();
                break;
        }
    }
}
