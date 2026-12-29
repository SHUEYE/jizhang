package com.ledger.jz.base;

import androidx.core.graphics.Insets;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.core.util.j;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements v2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ XxSettingActivity f1243a;

    public d(XxSettingActivity xxSettingActivity) {
        this.f1243a = xxSettingActivity;
    }
    public final void i(Object obj) {
        Insets insets = (Insets) obj;
        XxSettingActivity xxSettingActivity = this.f1243a;
        j.l(insets.bottom, xxSettingActivity.mRootBinding.bottomBar);
        if (!xxSettingActivity.useBottomBar()) {
            j.l(insets.bottom, xxSettingActivity.mRootBinding.scrollView);
        } else {
            j.l(f1.b.j(BaseApplication.f1092a, 80.0f) + insets.bottom, xxSettingActivity.mRootBinding.scrollView);
        }
    }
}
