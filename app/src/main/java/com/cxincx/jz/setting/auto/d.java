package com.cxincx.jz.setting.auto;

import android.view.View;
import com.cxincx.jz.setting.HelpActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoConfigActivity f2025b;

    public /* synthetic */ d(AutoConfigActivity autoConfigActivity, int i10) {
        this.f2024a = i10;
        this.f2025b = autoConfigActivity;
    }
    public final void onClick(View view) {
        switch (this.f2024a) {
            case 0:
                HelpActivity.start(this.f2025b.getActivity(), "file:///android_asset/support/auto/1.html");
                break;
            default:
                AutoConfigActivity autoConfigActivity = this.f2025b;
                autoConfigActivity.startActivityForResult(AutoCustomPkgActivity.create(autoConfigActivity.getActivity(), com.cxincx.jz.R.string.auto_config_wx_pkg, autoConfigActivity.mConfig.pkgWx), 1);
                break;
        }
    }
}
