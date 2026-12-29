package com.ledger.jz.setting.auto;

import android.content.Context;
import android.view.View;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoAccountSettingActivity f2013b;

    public /* synthetic */ a(AutoAccountSettingActivity autoAccountSettingActivity, int i10) {
        this.f2012a = i10;
        this.f2013b = autoAccountSettingActivity;
    }
    public final void onClick(View view) {
        switch (this.f2012a) {
            case 0:
                AutoAccountSettingActivity autoAccountSettingActivity = this.f2013b;
                ((SelectDialogWrapActivity) autoAccountSettingActivity).mSelectDialog = AccountSelectDialog.showDialog((Context) autoAccountSettingActivity.getActivity(), false, com.ledger.jz.core.state.d.c(), (com.ledger.jz.detail.selector.base.b) new com.ledger.jz.main.home.f(6, this));
                break;
            default:
                ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
                configEntityS.defaultAccount.setTarget(null);
                com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
                this.f2013b.updateAccount();
                break;
        }
    }
}
