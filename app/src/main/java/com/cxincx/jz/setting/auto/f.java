package com.cxincx.jz.setting.auto;

import android.view.View;
import com.cxincx.jz.setting.HelpActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoCustomPkgActivity f2029b;

    public /* synthetic */ f(AutoCustomPkgActivity autoCustomPkgActivity, int i10) {
        this.f2028a = i10;
        this.f2029b = autoCustomPkgActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.auto.AutoCustomPkgActivity.h(com.cxincx.jz.setting.auto.AutoCustomPkgActivity):void */
    public final void onClick(View view) {
        switch (this.f2028a) {
            case 0:
                HelpActivity.start(this.f2029b.getActivity(), "file:///android_asset/support/auto/18.html");
                break;
            default:
                this.f2029b.save();
                break;
        }
    }
}
