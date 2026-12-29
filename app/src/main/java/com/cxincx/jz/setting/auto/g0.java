package com.cxincx.jz.setting.auto;

import android.view.View;
import com.cxincx.jz.setting.auto.vm.SmsViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SmsActivity f2034b;

    public /* synthetic */ g0(SmsActivity smsActivity, int i10) {
        this.f2033a = i10;
        this.f2034b = smsActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f2033a) {
            case 0:
                if (!o1.a.f7875i && AutoSettingActivity.canUse()) {
                    this.f2034b.showAddDialog();
                } else {
                    o1.a.w(this.f2034b, 0, new com.cxincx.jz.chart.g(14, this), null, true);
                }
                break;
            default:
                ((SmsViewModel) this.f2034b.getViewModel()).readAll();
                break;
        }
    }
}
