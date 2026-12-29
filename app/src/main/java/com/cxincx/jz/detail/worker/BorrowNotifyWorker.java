package com.cxincx.jz.detail.worker;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.cxincx.jz.core.db.h;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.account.AccountDetailActivity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.utils.b;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class BorrowNotifyWorker extends Worker {
    public static final String ID = "id";

    public BorrowNotifyWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }
    @NonNull
    public ListenableWorker.Result doWork() {
        DetailEntity detailEntity;
        Date date;
        long j3;
        String string;
        String string2;
        long j4 = getInputData().getLong("id", -1L);
        if (j4 != -1 && (detailEntity = (DetailEntity) h.n(DetailEntity.class).d(j4)) != null && !detailEntity.isDelete && detailEntity.detailType == 3 && detailEntity.itemType.getTarget() != null && !detailEntity.itemType.getTarget().g() && (date = detailEntity.borrowDate) != null && date.getTime() > 0 && detailEntity.account.getTarget() != null && detailEntity.account2.getTarget() != null) {
            if ("借入".equals(detailEntity.itemType.getTarget().name)) {
                j3 = detailEntity.account.getTarget().id;
                string = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.notify_borrow_out_title, detailEntity.account.getTarget().name);
                string2 = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.notify_borrow_out_msg, b.e(detailEntity.amount));
            } else {
                j3 = detailEntity.account2.getTarget().id;
                string = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.notify_borrow_in_title, detailEntity.account2.getTarget().name);
                string2 = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.notify_borrow_in_msg, b.e(detailEntity.amount));
            }
            String str = string2;
            String str2 = string;
            long j9 = detailEntity.id;
            if (AppConfigEntity.a("notify_borrow", true)) {
                BaseApplication baseApplication = BaseApplication.f1092a;
                com.cxincx.jz.core.util.h hVar = new com.cxincx.jz.core.util.h(baseApplication, (int) (j9 + 1000000), baseApplication.getString(com.cxincx.jz.R.string.notify_channel_borrow), com.cxincx.jz.R.drawable.ic_action_eco, str2, str, false);
                Bundle bundle = new Bundle();
                bundle.putLong("init", j3);
                hVar.b(AccountDetailActivity.class, bundle);
            }
        }
        return ListenableWorker.Result.success();
    }
}
