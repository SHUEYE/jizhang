package com.ledger.jz.setting.push.worker;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.detail.DetailCreateActivity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.setting.cycle.m;
import d3.b;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import j7.c;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.reflect.w;
import o1.a;
import o1.h;

/* JADX INFO: loaded from: classes3.dex */
public class CreateWorker extends Worker {
    public static final String ID = "CreateNotify";

    public CreateWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static long calculateDelay(boolean z4) {
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis();
        int i10 = calendar.get(11);
        int iB = AppConfigEntity.b("notify_create_time", 20);
        if (i10 >= iB || z4) {
            calendar.add(5, 1);
        }
        calendar.set(11, iB);
        calendar.set(12, 0);
        calendar.set(13, 0);
        c.a("CreateWorker time: " + h.y(calendar.getTimeInMillis()));
        return calendar.getTimeInMillis() - timeInMillis;
    }

    public static void cancelRequest() {
        c.a("CreateWorker cancelRequest");
        WorkManager.getInstance(BaseApplication.f1092a).cancelAllWorkByTag(ID);
    }

    public static void putRequest() {
        putRequest(false);
    }

    public static void putRequest(boolean z4) {
        cancelRequest();
        if (!(a.f7875i ? AppConfigEntity.a("notify_create", false) : false)) {
            w.K("CreateWorker no open");
        } else {
            c.a("CreateWorker putRequest");
            WorkManager.getInstance(BaseApplication.f1092a).enqueue(new OneTimeWorkRequest.Builder(CreateWorker.class).addTag(ID).setInitialDelay(calculateDelay(z4), TimeUnit.MILLISECONDS).build());
        }
    }
    @NonNull
    public ListenableWorker.Result doWork() {
        c.a("CreateWorker doWork");
        int i10 = Calendar.getInstance().get(11);
        if (Math.abs(i10 - AppConfigEntity.b("notify_create_time", 20)) > 2) {
            b.b("create_worker", "value", "reset");
            putRequest(false);
            return ListenableWorker.Result.success();
        }
        Date date = new Date();
        Date dateO = m.o(date);
        Date dateN = m.n(date);
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL.between(DetailEntity_.time, dateO, dateN);
        queryBuilderL.notEqual(DetailEntity_.from, 3L);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        if (jD == 0) {
            BaseApplication baseApplication = BaseApplication.f1092a;
            new com.ledger.jz.core.util.h(baseApplication, -4, baseApplication.getString(com.ledger.jz.R.string.app_name), com.ledger.jz.R.drawable.ic_action_eco, baseApplication.getString(com.ledger.jz.R.string.setting_notify_create_title), baseApplication.getString(com.ledger.jz.R.string.setting_notify_create_content), false).b(DetailCreateActivity.class, null);
        }
        b.b("create_worker", "value", "success in " + i10);
        putRequest(true);
        return ListenableWorker.Result.success();
    }
}
