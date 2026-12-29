package com.ledger.jz.setting;

import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.setting.push.worker.CreateWorker;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ledger.jz.main.budget.g f2239b;

    public /* synthetic */ e1(com.ledger.jz.main.budget.g gVar, int i10) {
        this.f2238a = i10;
        this.f2239b = gVar;
    }
    public final void run() {
        com.ledger.jz.main.budget.g gVar = this.f2239b;
        switch (this.f2238a) {
            case 0:
                AppConfigEntity.d(Boolean.TRUE, "notify_create");
                CreateWorker.putRequest();
                SettingNotifyActivity settingNotifyActivity = (SettingNotifyActivity) gVar.c;
                com.ledger.jz.widget.dialog.d.s(settingNotifyActivity.getActivity(), settingNotifyActivity.getString(com.ledger.jz.R.string.setting_notify_create_tip, ((String[]) gVar.f1980b)[AppConfigEntity.b("notify_create_time", 20)]));
                break;
            default:
                ((SettingNotifyActivity) gVar.c).mBinding.layoutNotifyCreate.getSwitch().setChecked(false);
                break;
        }
    }
}
