package com.cxincx.jz.setting.backup.backend;

import android.content.Intent;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.detail.DetailCalendarActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f6304b;

    public /* synthetic */ h(XXBaseActivity xXBaseActivity, int i10) {
        this.f6303a = i10;
        this.f6304b = xXBaseActivity;
    }
    public final void run() {
        switch (this.f6303a) {
            case 0:
                this.f6304b.updateLoadingDialog(com.cxincx.jz.R.string.setting_backup_importing);
                break;
            default:
                XXBaseActivity xXBaseActivity = this.f6304b;
                xXBaseActivity.startActivity(new Intent(xXBaseActivity, (Class<?>) DetailCalendarActivity.class));
                break;
        }
    }
}
