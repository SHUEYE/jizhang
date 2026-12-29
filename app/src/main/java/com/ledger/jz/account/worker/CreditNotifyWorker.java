package com.ledger.jz.account.worker;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import b3.a;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.account.AccountDetailActivity;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.utils.b;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public class CreditNotifyWorker extends Worker {
    public static final String ID = "id";
    public static final String TYPE = "type";

    public CreditNotifyWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }
    @NonNull
    public ListenableWorker.Result doWork() {
        AccountEntity accountEntity;
        String string = null;
        Data inputData = getInputData();
        int i10 = inputData.getInt("type", -1);
        long j3 = inputData.getLong("id", -1L);
        if (j3 != -1 && (accountEntity = (AccountEntity) h.n(AccountEntity.class).d(j3)) != null && !accountEntity.isDelete) {
            Calendar calendar = Calendar.getInstance();
            if (accountEntity.h(calendar, false).c) {
                accountEntity.j();
                double d = accountEntity.sumRepayCurrency;
                if (d > 0.0d) {
                    String str = accountEntity.name;
                    if (AppConfigEntity.a("notify_credit", true)) {
                        BaseApplication baseApplication = BaseApplication.f1092a;
                        String string2 = baseApplication.getString(com.ledger.jz.R.string.notify_credit_content, b.e(d));
                        if (i10 == 1) {
                            string = baseApplication.getString(com.ledger.jz.R.string.notify_credit_title, str);
                        } else if (i10 == 2) {
                            string = baseApplication.getString(com.ledger.jz.R.string.notify_credit_title3, str);
                        } else if (i10 == 3) {
                            string = baseApplication.getString(com.ledger.jz.R.string.notify_credit_title7, str);
                        }
                        com.ledger.jz.core.util.h hVar = new com.ledger.jz.core.util.h(baseApplication, (int) ((j3 % 2147477647) + 5000), baseApplication.getString(com.ledger.jz.R.string.notify_channel_credit), com.ledger.jz.R.drawable.ic_action_eco, string, string2, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("init", j3);
                        hVar.b(AccountDetailActivity.class, bundle);
                    }
                }
            }
            if (i10 == 1) {
                calendar.add(5, 2);
                a.d(accountEntity.id, accountEntity.notifyType, (Calendar) accountEntity.h(calendar, false).f1029b);
            }
        }
        return ListenableWorker.Result.success();
    }
}
