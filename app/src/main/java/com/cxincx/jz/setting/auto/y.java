package com.cxincx.jz.setting.auto;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class y extends BottomSheetBehavior.BottomSheetCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2095b;

    public /* synthetic */ y(int i10, Object obj) {
        this.f2094a = i10;
        this.f2095b = obj;
    }

    @Override
    public void onStateChanged(View bottomSheet, int newState) {
        c(newState, bottomSheet);
    }

    @Override
    public void onSlide(View bottomSheet, float slideOffset) {
    }

    public final void c(int i10, View view) {
        switch (this.f2094a) {
            case 0:
                AutoWidget autoWidget = (AutoWidget) this.f2095b;
                if (i10 == 3) {
                    autoWidget.toggleBgView(true);
                    if (autoWidget.mBinding.tvExpand.getVisibility() == 0) {
                        autoWidget.toggleExpand(true);
                    }
                } else if (i10 == 4) {
                    autoWidget.mBinding.tvDragTip.hide();
                    autoWidget.toggleBgView(false);
                    if (autoWidget.mBinding.tvExpand.getVisibility() != 0) {
                        autoWidget.toggleExpand(false);
                    }
                }
                break;
            case 1:
                if (i10 == 5) {
                    ((BottomSheetDialog) this.f2095b).cancel();
                }
                break;
            default:
                break;
        }
    }
}
