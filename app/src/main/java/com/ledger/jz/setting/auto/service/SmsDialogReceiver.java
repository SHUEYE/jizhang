package com.ledger.jz.setting.auto.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.ledger.jz.core.db.h;
import com.ledger.jz.entity.SmsEntity;
import com.ledger.jz.setting.auto.SmsActivity;
import com.ledger.jz.utils.a;
import da.e;
import f1.b;

/* JADX INFO: loaded from: classes3.dex */
public class SmsDialogReceiver extends BroadcastReceiver {
    public final void onReceive(Context context, Intent intent) {
        SmsEntity smsEntity;
        long longExtra = intent.getLongExtra("init", -1L);
        if (longExtra <= 0 || ((Build.VERSION.SDK_INT == 30 && !b.q()) || (smsEntity = (SmsEntity) h.n(SmsEntity.class).d(longExtra)) == null)) {
            Intent intent2 = new Intent(context, (Class<?>) SmsActivity.class);
            intent2.setFlags(268435456);
            intent2.addFlags(8388608);
            context.startActivity(intent2);
            return;
        }
        if (!smsEntity.read) {
            smsEntity.read = true;
            h.n(SmsEntity.class).j(smsEntity);
            e.b().e(new z3.b());
        }
        SmsActivity.parse(a.g(context), smsEntity, 2);
    }
}
