package com.ledger.jz.setting.auto;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.View;
import com.ledger.jz.entity.SmsEntity;
import com.ledger.jz.setting.auto.vm.SmsViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements com.ledger.jz.widget.dialog.b, com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SmsActivity f2030a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.setting.auto.SmsActivity.initView(com.ledger.jz.setting.auto.vm.SmsViewModel):void, com.ledger.jz.setting.auto.SmsActivity.showAddDialog():void] */
    public /* synthetic */ f0(SmsActivity smsActivity) {
        this.f2030a = smsActivity;
    }
    public void e(int i10, View view) {
        if (o1.a.f7875i || !AutoSettingActivity.canUse()) {
            o1.a.w(this.f2030a, 0, new com.ledger.jz.main.budget.b(i10, 2, this), null, true);
        } else {
            this.f2030a.clickItem(i10);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void f(Dialog dialog, String str) {
        if (TextUtils.isEmpty(str)) {
            Toaster.show(com.ledger.jz.R.string.sms_add_msg);
            return;
        }
        SmsEntity smsEntity = new SmsEntity();
        smsEntity.read = true;
        smsEntity.content = str;
        smsEntity.time = System.currentTimeMillis();
        com.ledger.jz.core.db.h.n(SmsEntity.class).j(smsEntity);
        SmsActivity smsActivity = this.f2030a;
        ((SmsViewModel) smsActivity.getViewModel()).loadData();
        SmsActivity.parse(smsActivity.getActivity(), smsEntity, 1, ((SmsViewModel) smsActivity.getViewModel()).getSmsDetailParser());
        dialog.dismiss();
    }
}
